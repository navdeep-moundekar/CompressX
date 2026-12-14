package com.compressx;
import com.compressx.algorithm.HuffmanCoding;
import com.compressx.service.*;
import java.nio.file.*;
import java.io.IOException;
import java.util.*;
public final class CompressionServiceTest {
    public static void main(String[] args) throws Exception { run(); }
    static void run() throws Exception {
        Path dir=Files.createTempDirectory("compressx-test-");
        var c=new CompressionService(new HuffmanCoding()); var d=new DecompressionService(new HuffmanCoding());
        try {
            byte[] random=new byte[100000]; new Random(42).nextBytes(random);
            byte[] single=new byte[8193]; Arrays.fill(single,(byte)255);
            byte[] all=new byte[256]; for(int i=0;i<256;i++) all[i]=(byte)i;
            byte[][] cases={new byte[0],single,all,random,"BANANA".getBytes(java.nio.charset.StandardCharsets.UTF_8),"Java Huffman compression!\n".repeat(10000).getBytes(java.nio.charset.StandardCharsets.UTF_8)};
            for(int i=0;i<cases.length;i++) {
                Path in=dir.resolve("in"+i), archive=dir.resolve("archive"+i), out=dir.resolve("out"+i);
                Files.write(in,cases[i]); c.compress(in,archive); d.decompress(archive,out);
                if(Files.mismatch(in,out)!=-1) throw new AssertionError("Round-trip failed: "+i);
                System.out.println("PASS round-trip "+i+" ("+cases[i].length+" bytes)");
            }
            byte[] encoded=Files.readAllBytes(dir.resolve("archive5")); encoded[encoded.length-1]^=1;
            Path broken=dir.resolve("broken"), failed=dir.resolve("failed"); Files.write(broken,encoded);
            expectFailure(()->d.decompress(broken,failed)); if(Files.exists(failed)) throw new AssertionError("Partial output left behind");
            System.out.println("PASS corruption rejection");
            Files.write(broken,Arrays.copyOf(encoded,encoded.length-2)); expectFailure(()->d.decompress(broken,failed));
            System.out.println("PASS truncated archive rejection");
            expectFailure(()->c.compress(dir.resolve("in0"),dir.resolve("out0")));
            System.out.println("PASS overwrite protection");
            System.out.println("PASS all 9 compression service cases");
        } finally {try(var paths=Files.walk(dir)){for(Path p:paths.sorted(Comparator.reverseOrder()).toList()) Files.deleteIfExists(p);}}
    }
    @FunctionalInterface interface Checked {void run() throws IOException;}
    private static void expectFailure(Checked action) throws IOException {try{action.run();}catch(IOException e){return;}throw new AssertionError("Expected IOException");}
}
