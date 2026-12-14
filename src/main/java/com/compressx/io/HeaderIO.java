package com.compressx.io;
import java.io.*;
import com.compressx.model.FileHeader;
import com.compressx.exception.CompressionException;
public final class HeaderIO {
    public static final int MAGIC=0x43505831; // CPX1
    private HeaderIO() {}
    public static void write(DataOutputStream out, FileHeader h) throws IOException {
        out.writeInt(MAGIC); out.writeByte(1); out.writeByte(1); out.writeLong(h.originalSize()); out.writeInt((int)h.checksum());
        int count=0; for(long f:h.frequencies()) if(f>0) count++; out.writeShort(count);
        for(int i=0;i<256;i++) if(h.frequencies()[i]>0) { out.writeByte(i); out.writeLong(h.frequencies()[i]); }
    }
    public static FileHeader read(DataInputStream in) throws IOException {
        if(in.readInt()!=MAGIC || in.readUnsignedByte()!=1 || in.readUnsignedByte()!=1) throw new CompressionException("Unsupported CPX format");
        long size=in.readLong(), crc=Integer.toUnsignedLong(in.readInt()); int count=in.readUnsignedShort();
        if(size<0 || count>256) throw new CompressionException("Invalid header");
        long[] f=new long[256]; long sum=0;
        for(int i=0;i<count;i++) { int symbol=in.readUnsignedByte(); long freq=in.readLong();
            if(freq<=0 || f[symbol]!=0 || freq>size-sum) throw new CompressionException("Invalid frequency table");
            f[symbol]=freq; sum+=freq;
        }
        if(sum!=size) throw new CompressionException("Frequency total mismatch");
        return new FileHeader(size,crc,f);
    }
}
