package com.compressx.algorithm;

import java.io.ByteArrayOutputStream;

/** Optional educational algorithm. Not part of the CPX1 file format or CLI. */
public final class RunLengthEncoding {
    private RunLengthEncoding() {}

    /** Encode consecutive equal bytes as (unsigned count, byte) pairs. */
    public static byte[] encode(byte[] input) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        for (int i = 0; i < input.length;) {
            int count = 1;
            while (count < 255 && count < input.length - i
                    && input[i + count] == input[i]) {
                count++;
            }
            output.write(count);
            output.write(input[i] & 0xff);
            i += count;
        }
        return output.toByteArray();
    }

    /** Decode count/value pairs; reject incomplete pairs and zero counts. */
    public static byte[] decode(byte[] encoded) {
        if (encoded.length % 2 != 0) {
            throw new IllegalArgumentException("Incomplete RLE pair");
        }
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        for (int i = 0; i < encoded.length; i += 2) {
            int count = encoded[i] & 0xff;
            if (count == 0) throw new IllegalArgumentException("Zero RLE count");
            for (int j = 0; j < count; j++) output.write(encoded[i + 1] & 0xff);
        }
        return output.toByteArray();
    }
}
