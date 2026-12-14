package com.compressx.algorithm;
import java.io.*;
import java.nio.file.*;
import java.util.zip.CRC32;
public final class FrequencyCounter {
    public record Scan(long[] frequencies, long size, long checksum) {}
    private FrequencyCounter() {}
    public static Scan scan(Path path) throws IOException {
        long[] counts=new long[256]; long size=0; CRC32 crc=new CRC32(); byte[] buffer=new byte[65536];
        try(InputStream in=Files.newInputStream(path)) {
            for(int n;(n=in.read(buffer))!=-1;) { crc.update(buffer,0,n); size=Math.addExact(size,n); for(int i=0;i<n;i++) counts[buffer[i]&255]++; }
        }
        return new Scan(counts,size,crc.getValue());
    }
}
