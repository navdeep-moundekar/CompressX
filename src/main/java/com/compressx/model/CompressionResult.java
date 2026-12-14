package com.compressx.model;
public record CompressionResult(long inputBytes,long outputBytes,long elapsedNanos,boolean compressing) {
    public long originalBytes(){return compressing?inputBytes:outputBytes;}
    public long compressedBytes(){return compressing?outputBytes:inputBytes;}
}
