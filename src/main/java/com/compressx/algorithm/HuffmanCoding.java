package com.compressx.algorithm;
import com.compressx.io.*;
import com.compressx.model.*;
import com.compressx.exception.CompressionException;
import java.io.*;
import java.nio.file.*;
import java.util.Arrays;
import java.util.zip.CRC32;
public final class HuffmanCoding implements CompressionAlgorithm {
    @Override public void compress(Path input, Path output) throws IOException {
        var scan=FrequencyCounter.scan(input); var codes=HuffmanTree.codes(HuffmanTree.build(scan.frequencies()));
        CRC32 crc=new CRC32(); long[] actual=new long[256]; byte[] buffer=new byte[65536];
        try(var out=new DataOutputStream(new BufferedOutputStream(Files.newOutputStream(output))); var in=new BufferedInputStream(Files.newInputStream(input))) {
            HeaderIO.write(out,new FileHeader(scan.size(),scan.checksum(),scan.frequencies())); var bits=new BitOutputStream(out);
            for(int n;(n=in.read(buffer))!=-1;) { crc.update(buffer,0,n); for(int i=0;i<n;i++) { int b=buffer[i]&255; actual[b]++; if(codes[b]==null) throw new CompressionException("Input changed during compression"); bits.writeCode(codes[b]); } }
            bits.finish();
            if(crc.getValue()!=scan.checksum() || !Arrays.equals(actual,scan.frequencies())) throw new CompressionException("Input changed during compression");
        }
    }
    @Override public void decompress(Path input, Path output) throws IOException {
        try(var in=new DataInputStream(new BufferedInputStream(Files.newInputStream(input)))) {
            var header=HeaderIO.read(in); var root=HuffmanTree.build(header.frequencies()); var codes=HuffmanTree.codes(root);
            long bitCount=0;
            try { for(int i=0;i<256;i++) if(codes[i]!=null) bitCount=Math.addExact(bitCount,Math.multiplyExact(header.frequencies()[i],codes[i].length())); }
            catch(ArithmeticException e) { throw new CompressionException("Payload length overflow"); }
            long headerBytes=20; for(long f:header.frequencies()) if(f>0) headerBytes+=9;
            long payloadBytes=bitCount/8+(bitCount%8==0?0:1);
            if(Files.size(input)-headerBytes!=payloadBytes) throw new CompressionException("Invalid compressed length");
            var bits=new BitInputStream(in); CRC32 crc=new CRC32(); long[] actual=new long[256];
            try(var out=new BufferedOutputStream(Files.newOutputStream(output))) {
                for(long i=0;i<header.originalSize();i++) {
                    HuffmanNode node=root;
                    if(node.isLeaf()) { if(bits.readBit()!=0) throw new CompressionException("Invalid single-symbol code"); }
                    else while(!node.isLeaf()) node=bits.readBit()==0?node.left():node.right();
                    int b=node.symbol(); if(++actual[b]>header.frequencies()[b]) throw new CompressionException("Decoded frequency mismatch");
                    out.write(b); crc.update(b);
                }
                bits.verifyEnd();
                if(crc.getValue()!=header.checksum() || !Arrays.equals(actual,header.frequencies())) throw new CompressionException("Checksum or frequency mismatch");
            }
        }
    }
}
