package com.compressx.model;
public record HuffmanNode(int symbol, long frequency, int minSymbol, HuffmanNode left, HuffmanNode right) {
    public boolean isLeaf() { return left == null && right == null; }
}
