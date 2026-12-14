# CPX1 binary file format

All multibyte fields use big-endian byte order. The header is 20 + 9*k bytes, where k is the number of distinct bytes.

| Field | Bytes | Meaning |
|---|---:|---|
| Magic | 4 | ASCII CPX1 |
| Version | 1 | 1 |
| Algorithm | 1 | 1 = Huffman |
| Original length | 8 | Nonnegative signed long |
| CRC32 | 4 | Unsigned CRC32 of original bytes |
| Symbol count | 2 | Unsigned integer 0–256 |
| Frequency entries | 9 each | Unsigned byte symbol, positive signed long frequency |
| Payload | variable | Huffman bits, most significant bit first, zero padding at end |

Entries are written in ascending symbol order. Frequency sum must equal original length. Rebuild the Huffman tree with the deterministic comparator described in architecture.md. Expected encoded length is computed from frequencies and code lengths. Decompression verifies length, padding, frequencies and checksum. No filename is stored; the user chooses the restored path. The format is educational and is not a standard ZIP format.

## Worked example

The six ASCII bytes `BANANA` have frequencies A=3, B=1, N=2. CPX1's deterministic tree gives A=0, B=10, N=11. The meaningful payload is `100110110`, packed into `9B 00` with seven trailing zero bits. Header size is 47 bytes; archive size is 49 bytes. The standalone RLE exercise is not a CPX1 algorithm.
