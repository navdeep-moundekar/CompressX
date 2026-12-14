package com.compressx;

import com.compressx.io.BitInputStream;
import com.compressx.io.BitOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;

public final class BitStreamTest {
    public static void main(String[] args) throws Exception { run(); }
    static void run() throws Exception {
        var buffer = new ByteArrayOutputStream();
        var out = new BitOutputStream(buffer);
        out.writeCode("100110110");
        out.finish();
        if (!Arrays.equals(buffer.toByteArray(), new byte[]{(byte)0x9b, 0}))
            throw new AssertionError("Packed bytes");
        System.out.println("PASS bit packing and zero padding");
        var in = new BitInputStream(new ByteArrayInputStream(buffer.toByteArray()));
        for (char c : "100110110".toCharArray())
            if (in.readBit() != c - '0') throw new AssertionError("Bit unpacking");
        in.verifyEnd();
        System.out.println("PASS bit unpacking");
        var bad = new BitInputStream(new ByteArrayInputStream(new byte[]{(byte)0x9b, 1}));
        for (int i = 0; i < 9; i++) bad.readBit();
        try { bad.verifyEnd(); } catch (IOException expected) {
            System.out.println("PASS nonzero padding rejection"); return;
        }
        throw new AssertionError("Expected invalid padding to be rejected");
    }
}
