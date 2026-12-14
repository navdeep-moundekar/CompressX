package com.compressx;
import com.compressx.controller.CompressionController;
public final class Main {
    public static void main(String[] args) { var controller=new CompressionController(); int status=args.length==0?controller.interactive():controller.execute(args); if(status!=0) System.exit(status); }
}
