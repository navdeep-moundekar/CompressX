package com.compressx;

import com.compressx.algorithm.FrequencyCounter;
import com.compressx.algorithm.HuffmanTree;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;

public final class HuffmanCodingTest {
    public static void main(String[] args) throws Exception { run(); }
    static void run() throws Exception {
        var path = Files.createTempFile("banana-", ".txt");
        try {
            Files.write(path, "BANANA".getBytes(StandardCharsets.US_ASCII));
            var scan = FrequencyCounter.scan(path);
            long[] f = scan.frequencies();
            if (scan.size() != 6 || f['A'] != 3 || f['B'] != 1 || f['N'] != 2)
                throw new AssertionError("BANANA frequencies");
            System.out.println("PASS BANANA frequency counting");
            var codes = HuffmanTree.codes(HuffmanTree.build(f));
            if (!"0".equals(codes['A']) || !"10".equals(codes['B']) || !"11".equals(codes['N']))
                throw new AssertionError("Deterministic BANANA codes");
            System.out.println("PASS BANANA deterministic tree and codes");
            StringBuilder bits = new StringBuilder();
            for (byte b : "BANANA".getBytes(StandardCharsets.US_ASCII)) bits.append(codes[b & 255]);
            if (!"100110110".contentEquals(bits)) throw new AssertionError("BANANA payload");
            System.out.println("PASS BANANA encoded payload");
        } finally { Files.deleteIfExists(path); }
    }
}
