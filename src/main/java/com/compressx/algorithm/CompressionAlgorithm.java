package com.compressx.algorithm;
import java.io.IOException;
import java.nio.file.Path;
public interface CompressionAlgorithm {
    void compress(Path input, Path output) throws IOException;
    void decompress(Path input, Path output) throws IOException;
}
