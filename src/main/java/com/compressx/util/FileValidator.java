package com.compressx.util;
import java.io.*;
import java.nio.file.*;
public final class FileValidator {
    private FileValidator() {}
    public static void validate(Path in,Path out) throws IOException {
        if(!Files.isRegularFile(in)||!Files.isReadable(in)) throw new IOException("Input must be a readable regular file: "+in);
        if(Files.exists(out,LinkOption.NOFOLLOW_LINKS)) throw new IOException("Output already exists; choose another filename: "+out);
        Path parent=out.toAbsolutePath().getParent(); if(!Files.isDirectory(parent)) throw new IOException("Output directory does not exist: "+parent);
    }
}
