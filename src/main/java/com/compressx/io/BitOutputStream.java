package com.compressx.io;
import java.io.*;
public final class BitOutputStream {
    private final OutputStream out; private int current, used;
    public BitOutputStream(OutputStream out) { this.out=out; }
    public void writeBit(int bit) throws IOException {
        if(bit!=0 && bit!=1) throw new IllegalArgumentException("Not a bit");
        current=(current<<1)|bit; if(++used==8) { out.write(current); current=used=0; }
    }
    public void writeCode(String code) throws IOException { for(int i=0;i<code.length();i++) writeBit(code.charAt(i)-'0'); }
    public void finish() throws IOException { if(used>0) out.write(current<<(8-used)); current=used=0; }
}
