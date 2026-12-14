package com.compressx.algorithm;
import com.compressx.model.HuffmanNode;
import java.util.*;
public final class HuffmanTree {
    private HuffmanTree() {}
    public static HuffmanNode build(long[] frequencies) {
        var queue = new PriorityQueue<HuffmanNode>(Comparator.comparingLong(HuffmanNode::frequency).thenComparingInt(HuffmanNode::minSymbol));
        for (int i=0;i<256;i++) if (frequencies[i]>0) queue.add(new HuffmanNode(i,frequencies[i],i,null,null));
        while(queue.size()>1) {
            var a=queue.remove(); var b=queue.remove();
            queue.add(new HuffmanNode(-1,Math.addExact(a.frequency(),b.frequency()),Math.min(a.minSymbol(),b.minSymbol()),a,b));
        }
        return queue.poll();
    }
    public static String[] codes(HuffmanNode root) {
        String[] codes=new String[256]; if(root!=null) traverse(root,"",codes); return codes;
    }
    private static void traverse(HuffmanNode n,String prefix,String[] codes) {
        if(n.isLeaf()) { codes[n.symbol()]=prefix.isEmpty()?"0":prefix; return; }
        traverse(n.left(),prefix+"0",codes); traverse(n.right(),prefix+"1",codes);
    }
}
