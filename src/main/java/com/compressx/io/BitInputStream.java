package com.compressx.io;
import java.io.*;
import com.compressx.exception.CompressionException;
public final class BitInputStream {
    private final InputStream in; private int current, remaining;
    public BitInputStream(InputStream in) { this.in=in; }
    public int readBit() throws IOException {
        if(remaining==0) { current=in.read(); if(current<0) throw new EOFException("Truncated compressed payload"); remaining=8; }
        return (current >>> --remaining)&1;
    }
    public void verifyEnd() throws IOException {
        if((current & ((1<<remaining)-1))!=0 || in.read()!=-1) throw new CompressionException("Invalid padding or trailing data");
    }
}
