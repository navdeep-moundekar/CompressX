package com.compressx;

import com.compressx.algorithm.RunLengthEncoding;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public final class RunLengthEncodingTest {
    public static void main(String[] args) { run(); }
    static void run() {
        byte[] data = "AAAAABBCC".getBytes(StandardCharsets.US_ASCII);
        byte[] encoded = RunLengthEncoding.encode(data);
        if (!Arrays.equals(encoded, new byte[]{5, 'A', 2, 'B', 2, 'C'})
                || !Arrays.equals(data, RunLengthEncoding.decode(encoded)))
            throw new AssertionError("RLE round-trip");
        System.out.println("PASS RLE example");
        byte[] longRun = new byte[600]; Arrays.fill(longRun, (byte)255);
        if (!Arrays.equals(longRun, RunLengthEncoding.decode(RunLengthEncoding.encode(longRun)))
                || RunLengthEncoding.decode(RunLengthEncoding.encode(new byte[0])).length != 0)
            throw new AssertionError("RLE long or empty runs");
        System.out.println("PASS RLE long and empty runs");
        for (byte[] bad : new byte[][]{{1}, {0, 42}}) {
            try { RunLengthEncoding.decode(bad); }
            catch (IllegalArgumentException expected) { continue; }
            throw new AssertionError("Invalid RLE accepted");
        }
        System.out.println("PASS malformed RLE rejection");
    }
}
