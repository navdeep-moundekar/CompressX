# Architecture

```text
Main -> CompressionController -> CompressionService / DecompressionService
                                    |                  |
                                    +-> HuffmanCoding <-+
                                         |-- FrequencyCounter
                                         |-- HuffmanTree -> HuffmanNode
                                         |-- HeaderIO -> FileHeader
                                         |-- BitInputStream / BitOutputStream
                                         +-- Local file system
```

The CLI parses arguments or runs an interactive menu. Services validate inputs, stage output in a temporary file, call a CompressionAlgorithm implementation, publish the result without overwriting existing files, and return CompressionResult statistics. HuffmanCoding scans the byte frequencies and CRC32, builds the tree using a priority queue, generates codes recursively, then performs a second input pass to write packed bits. Decompression validates the header and encoded length, reconstructs the same deterministic tree, decodes bytes, and verifies frequencies and CRC32 before publishing output.

For equal frequencies, the tree uses the smallest symbol contained in each subtree as the second comparison key. The first removed node becomes the left child. Single-symbol inputs use code 0, and empty files use no payload.

With n bytes and k distinct byte values (k <= 256), tree construction costs O(k log k). Streaming scan is O(n), encoding and decoding are proportional to the total number of encoded bits. The input is not stored entirely in memory. Code strings are used internally only; the archive contains packed binary bits.

The CompressionAlgorithm interface provides an extension point. A new format version or algorithm identifier and corresponding dispatch would be necessary before adding other algorithms.

## Optional RLE and test organization

`RunLengthEncoding` is a standalone educational byte-array codec with `(count, byte)` pairs, not a `CompressionAlgorithm` implementation and not dispatched by the controller. `HuffmanCodingTest` checks frequencies, tie-breaking and BANANA codes; `BitStreamTest` checks bit packing and validation; `CompressionServiceTest` checks complete file workflows; `RunLengthEncodingTest` exercises the optional codec. `SelfTest` runs all test groups. See the README for the full tree and worked BANANA example.
