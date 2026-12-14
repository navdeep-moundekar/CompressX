package com.compressx.util;
import com.compressx.model.CompressionResult;
import java.util.Locale;
public final class CompressionStats {
    private CompressionStats() {}
    public static String format(CompressionResult r) {
        long original=r.originalBytes(), compressed=r.compressedBytes();
        String saved=original==0?"N/A":String.format(Locale.ROOT,"%.2f%%",100.0*(1-(double)compressed/original));
        String ratio=compressed==0?"N/A":String.format(Locale.ROOT,"%.2f:1",(double)original/compressed);
        return String.format(Locale.ROOT,"Original: %,d bytes%nCompressed: %,d bytes%nSpace saved: %s%nRatio: %s%nTime: %.2f ms",original,compressed,saved,ratio,r.elapsedNanos()/1e6);
    }
}
