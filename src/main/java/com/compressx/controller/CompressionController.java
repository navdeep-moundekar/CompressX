package com.compressx.controller;
import com.compressx.algorithm.HuffmanCoding;
import com.compressx.service.*;
import com.compressx.util.CompressionStats;
import java.nio.file.*;
import java.util.Scanner;
public final class CompressionController {
    private final CompressionService compressor=new CompressionService(new HuffmanCoding());
    private final DecompressionService decompressor=new DecompressionService(new HuffmanCoding());
    public int execute(String[] args) {
        if(args.length==1 && (args[0].equals("--help")||args[0].equals("-h"))) { help(); return 0; }
        if(args.length!=3 || !(args[0].equalsIgnoreCase("compress")||args[0].equalsIgnoreCase("decompress"))) { help(); return 2; }
        try {
            Path in=Path.of(args[1]),out=Path.of(args[2]);
            var result=args[0].equalsIgnoreCase("compress")?compressor.compress(in,out):decompressor.decompress(in,out);
            System.out.println("Success: "+out.toAbsolutePath()); System.out.println(CompressionStats.format(result)); return 0;
        } catch(Exception e) { System.err.println("Error: "+e.getMessage()); return 1; }
    }
    public int interactive() {
        System.out.println("=== CompressX | Java Huffman File Compression ===");
        try(Scanner scanner=new Scanner(System.in)) {
            while(true) {
                System.out.print("\n1. Compress  2. Decompress  0. Exit\nChoose: "); if(!scanner.hasNextLine()) return 0; String choice=scanner.nextLine().trim();
                if(choice.equals("0")) return 0; if(!choice.equals("1")&&!choice.equals("2")) {System.out.println("Invalid choice"); continue;}
                System.out.print("Input file path: "); if(!scanner.hasNextLine()) return 0; String input=unquote(scanner.nextLine());
                System.out.print("Output file path: "); if(!scanner.hasNextLine()) return 0; String output=unquote(scanner.nextLine());
                execute(new String[]{choice.equals("1")?"compress":"decompress",input,output});
            }
        }
    }
    private static String unquote(String s) { s=s.trim(); return s.length()>=2&&s.startsWith("\"")&&s.endsWith("\"")?s.substring(1,s.length()-1):s; }
    private static void help() { System.out.println("Usage: java -jar compressx-1.0.jar [compress|decompress] <input> <output>\nNo arguments opens the interactive menu. Output must not already exist."); }
}
