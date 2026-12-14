package com.compressx;
/** Dependency-free test runner. */
public final class SelfTest {
    public static void main(String[] args) throws Exception {
        HuffmanCodingTest.run();
        BitStreamTest.run();
        CompressionServiceTest.run();
        RunLengthEncodingTest.run();
        System.out.println("ALL 18 TEST CASES PASSED");
    }
}
