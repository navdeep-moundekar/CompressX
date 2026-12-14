package com.compressx.service;
import com.compressx.algorithm.CompressionAlgorithm;
import com.compressx.model.CompressionResult;
import com.compressx.util.FileValidator;
import java.io.*;
import java.nio.file.*;
public final class CompressionService {
    private final CompressionAlgorithm algorithm;
    public CompressionService(CompressionAlgorithm algorithm) { this.algorithm=algorithm; }
    public CompressionResult compress(Path in,Path out) throws IOException { return process(algorithm,in,out,true); }
    static CompressionResult process(CompressionAlgorithm algorithm,Path in,Path out,boolean compress) throws IOException {
        FileValidator.validate(in,out); long start=System.nanoTime(); long inputSize=Files.size(in);
        Path temp=Files.createTempFile(out.toAbsolutePath().getParent(),".compressx-",".tmp");
        try {
            if(compress) algorithm.compress(in,temp); else algorithm.decompress(in,temp);
            long outputSize=Files.size(temp); Files.move(temp,out); // never replace an existing destination
            return new CompressionResult(inputSize,outputSize,System.nanoTime()-start,compress);
        } finally { Files.deleteIfExists(temp); }
    }
}
