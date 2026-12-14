package com.compressx.model;
public record FileHeader(long originalSize, long checksum, long[] frequencies) {}
