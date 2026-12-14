package com.compressx.service;
import com.compressx.algorithm.CompressionAlgorithm;
import com.compressx.model.CompressionResult;
import java.io.*;
import java.nio.file.*;
public final class DecompressionService {
    private final CompressionAlgorithm algorithm;
    public DecompressionService(CompressionAlgorithm algorithm) { this.algorithm=algorithm; }
    public CompressionResult decompress(Path in,Path out) throws IOException { return CompressionService.process(algorithm,in,out,false); }
}
