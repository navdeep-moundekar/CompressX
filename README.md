# CompressX — Java File Compression & Decompression Engine

A from-scratch, lossless file compression system built with Core Java, object-oriented programming and data structures and algorithms. CompressX implements Huffman coding, packs real binary bits into a custom `.cpx` archive, and reconstructs the original file byte-for-byte. It is a command-line application designed for learning how compression engines work internally, not a wrapper around ZIP or GZIP.

[See the real Windows CSV compression benchmark and screenshots](#121-real-world-compression-and-decompression--windows-csv-test).

## 1. Features

- Compress and decompress individual text or binary files (TXT, CSV, JSON, PDF, PNG, etc.).
- Count all 256 possible byte values and build a deterministic Huffman tree using a min-heap.
- Encode and decode using prefix-free variable-length binary codes.
- Stream file contents with buffered I/O instead of loading entire input files into RAM.
- Store original file size, byte frequencies and CRC32 in a custom versioned archive header.
- Reject malformed headers, truncated payloads, invalid padding and checksum mismatches.
- Protect existing destination files and stage output in temporary files.
- Report original size, archive size, space saved, compression ratio and elapsed time.
- Support interactive CLI and direct commands; include a prebuilt Java 17-compatible JAR.
- Include optional, standalone Run-Length Encoding (RLE) for comparing algorithms and dependency-free tests.

## 2. Requirements and technology stack

| Technology | Use |
| --- | --- |
| Java 17+ | Running the CLI; JDK needed for rebuilding and testing |
| Core Java / OOP | Interfaces, classes, records, encapsulation, composition |
| Java Collections | `PriorityQueue` and `Comparator` |
| Java I/O and NIO | Streams, binary serialization, file paths, safe output publication |
| DSA | Greedy algorithms, min-heap, binary tree, recursion, arrays |
| Bitwise operations | Shifting, masking and packing binary codes |
| CRC32 | Accidental data corruption detection (not encryption) |
| Maven | Optional build and JAR packaging |
| Git / GitHub | Optional version control and portfolio publishing |
| VS Code | Optional editor |

No SQL, database, external Java libraries, AI API, cloud account, virtual environment or paid services are required. After Java is installed, the prebuilt JAR runs offline.

## 3. Quick start on Windows

Extract the ZIP and open the `CompressX` folder in VS Code or Command Prompt. Run:

```powershell
java -version
java -jar dist/compressx-1.0.jar
```

The menu displays `1. Compress`, `2. Decompress`, and `0. Exit`. Enter input and output paths when prompted. Press Ctrl+C to stop, or choose 0 to exit normally.

Direct commands:

```powershell
java -jar dist/compressx-1.0.jar compress input/sample.txt output/sample.cpx
java -jar dist/compressx-1.0.jar decompress output/sample.cpx output/restored.txt
```

The output directory must exist; output files must not already exist. For paths with spaces, use quotes. Keep original files until you verify restored copies. To check file hashes in PowerShell:

```powershell
Get-FileHash input/sample.txt, output/restored.txt -Algorithm SHA256
```

Identical hashes indicate the files match for practical integrity verification. For direct byte comparison in Windows Command Prompt: `fc /b input\sample.txt output\restored.txt`.

## 4. Complete folder and file structure

```text
CompressX/
├── src/
│   ├── main/
│   │   ├── java/com/compressx/
│   │   │   ├── Main.java
│   │   │   ├── controller/
│   │   │   │   └── CompressionController.java
│   │   │   ├── algorithm/
│   │   │   │   ├── CompressionAlgorithm.java
│   │   │   │   ├── HuffmanCoding.java
│   │   │   │   ├── HuffmanTree.java
│   │   │   │   ├── FrequencyCounter.java
│   │   │   │   └── RunLengthEncoding.java
│   │   │   ├── model/
│   │   │   │   ├── HuffmanNode.java
│   │   │   │   ├── CompressionResult.java
│   │   │   │   └── FileHeader.java
│   │   │   ├── service/
│   │   │   │   ├── CompressionService.java
│   │   │   │   └── DecompressionService.java
│   │   │   ├── io/
│   │   │   │   ├── BitInputStream.java
│   │   │   │   ├── BitOutputStream.java
│   │   │   │   └── HeaderIO.java
│   │   │   ├── util/
│   │   │   │   ├── CompressionStats.java
│   │   │   │   └── FileValidator.java
│   │   │   └── exception/
│   │   │       └── CompressionException.java
│   │   └── resources/
│   │       └── .gitkeep
│   └── test/java/com/compressx/
│       ├── HuffmanCodingTest.java
│       ├── BitStreamTest.java
│       ├── CompressionServiceTest.java
│       ├── RunLengthEncodingTest.java
│       └── SelfTest.java
├── input/
│   ├── sample.txt
│   └── banana.txt
├── output/
│   └── .gitkeep
├── docs/
│   ├── architecture.md
│   ├── file-format.md
│   └── images/
│       ├── windows-compression-example.png
│       └── compression-results.png
├── dist/
│   └── compressx-1.0.jar
├── run.bat
├── build.bat
├── test.bat
├── pom.xml
├── README.md
├── LICENSE
└── .gitignore
```

## 5. What each file does

| File | Responsibility |
| --- | --- |
| `Main.java` | Starts the interactive menu or delegates CLI commands. |
| `CompressionController.java` | Parses commands and paths, calls services, prints statistics and errors. |
| `CompressionAlgorithm.java` | Defines the `compress(Path, Path)` and `decompress(Path, Path)` contract. |
| `HuffmanCoding.java` | Implements the complete Huffman encoding and decoding process. |
| `HuffmanTree.java` | Builds the deterministic min-heap tree and generates codes recursively. |
| `FrequencyCounter.java` | Scans input using buffered chunks, counts bytes, and computes length and CRC32. |
| `RunLengthEncoding.java` | Optional standalone byte-array RLE encoder/decoder; not wired into CPX or CLI. |
| `HuffmanNode.java` | Represents a leaf or internal tree node with symbol, weight and child references. |
| `CompressionResult.java` | Records input/output sizes, direction and elapsed nanoseconds. |
| `FileHeader.java` | Holds original length, CRC32 and frequency table. |
| `CompressionService.java` | Validates paths, stages output, invokes the algorithm and publishes safely. |
| `DecompressionService.java` | Reuses the service workflow to restore a compressed file. |
| `BitInputStream.java` | Extracts individual bits from bytes and verifies trailing zero padding. |
| `BitOutputStream.java` | Packs code bits into bytes and zero-pads the last byte. |
| `HeaderIO.java` | Serializes and validates the CPX1 binary header. |
| `CompressionStats.java` | Calculates and formats space saved, ratio and elapsed time. |
| `FileValidator.java` | Rejects missing/unreadable inputs, existing outputs and missing parent directories. |
| `CompressionException.java` | Custom checked IOException for invalid archives and compression failures. |
| `HuffmanCodingTest.java` | Tests BANANA frequencies, tree codes and encoded bit string. |
| `BitStreamTest.java` | Tests packing, unpacking and padding rejection. |
| `CompressionServiceTest.java` | Tests six file round trips, corrupt/truncated archives and overwrite protection. |
| `RunLengthEncodingTest.java` | Tests RLE example, long and empty runs, and malformed data. |
| `SelfTest.java` | Runs all four test groups without third-party dependencies. |
| `input/banana.txt` | Exactly six ASCII bytes, with no newline, for the worked example. |
| `input/sample.txt` | Larger repetitive sample for a meaningful compression test. |
| `resources/` | Reserved for future UI resources; currently contains only a placeholder. |
| `output/` | Destination for generated files; generated content ignored by Git. |
| `docs/architecture.md` | Layered architecture, call flow and design decisions. |
| `docs/file-format.md` | Exact byte-level CPX1 archive specification. |
| `docs/images/` | Real Windows screenshot and CSV compression results graphic. |
| `dist/compressx-1.0.jar` | Runnable JAR, built from the included source. |
| `run.bat` | Runs the prebuilt JAR from the project directory. |
| `build.bat` | Compiles with JDK 17 compatibility and packages the JAR. |
| `test.bat` | Rebuilds and runs the standalone tests. |
| `pom.xml` | Optional Maven build configuration. |
| `LICENSE` | MIT license for project source. |
| `.gitignore` | Excludes generated output, temporary files and build products. |

## 6. System architecture

A layered modular CLI architecture separates presentation, orchestration, algorithm and file I/O responsibilities. There is no client/server or database layer.

```mermaid
flowchart TD
    U[User / terminal] --> M[Main.java]
    M --> C[CompressionController]
    C --> S[CompressionService]
    C --> D[DecompressionService]
    S --> I[CompressionAlgorithm interface]
    D --> I
    I --> H[HuffmanCoding]
    H --> F[FrequencyCounter]
    H --> T[HuffmanTree]
    T --> N[HuffmanNode]
    H --> B[BitInputStream / BitOutputStream]
    H --> HD[HeaderIO / FileHeader]
    F --> FS[Local file system]
    B --> FS
    HD --> FS
    S --> V[FileValidator]
    S --> R[CompressionResult]
    D --> R
    C --> ST[CompressionStats]
```

- **Presentation:** `Main` and `CompressionController` accept user input and report results.
- **Service:** validates files, creates a temporary output, calls the algorithm, then moves the result to its final path without overwriting existing files.
- **Algorithm:** `CompressionAlgorithm` defines the contract; `HuffmanCoding` implements it with `FrequencyCounter` and `HuffmanTree`.
- **Data models:** Java records represent nodes, headers and results.
- **I/O:** binary header and bit stream classes translate metadata and codes into disk bytes.
- **Utilities and exceptions:** validation, statistics and descriptive errors support the other layers.

The optional RLE class is separate from the main architecture. Integrating it into CLI file compression would require an algorithm selector, archive identifier and format/dispatch changes.

### Compression workflow

```mermaid
flowchart LR
    A[Input file] --> B[Scan frequencies and CRC32]
    B --> C[Build min-heap and Huffman tree]
    C --> D[Generate prefix codes]
    D --> E[Write CPX header]
    E --> F[Read file again and pack bits]
    F --> G[Verify second pass]
    G --> H[Publish archive and statistics]
```

### Decompression workflow

```mermaid
flowchart LR
    A[CPX archive] --> B[Validate header and payload length]
    B --> C[Reconstruct deterministic tree]
    C --> D[Read bits and traverse tree]
    D --> E[Write original bytes]
    E --> F[Verify padding, frequencies and CRC32]
    F --> G[Publish restored file]
```

## 7. Techniques, DSA and Java concepts used

| Technique | How it is implemented |
| --- | --- |
| Lossless compression | Reconstructs the exact original bytes, not an approximation. |
| Greedy algorithm | Merges the two lowest-frequency subtrees at each step. |
| Min-heap / priority queue | `PriorityQueue<HuffmanNode>` retrieves minimum-weight nodes efficiently. |
| Deterministic comparator | Orders by frequency and then minimum unsigned byte value in the subtree. |
| Binary tree | Leaves represent byte symbols; internal nodes represent combined weights. |
| Recursion / DFS | Visits left/right branches to produce prefix codes. |
| Arrays / direct indexing | `long[256]` stores frequencies and `String[256]` stores codes. HashMap is unnecessary for this fixed byte alphabet. |
| Prefix-free coding | No leaf code is the prefix of another, allowing unambiguous decoding. |
| Bitwise AND | `b & 0xff` converts a signed Java byte to an unsigned 0–255 index. |
| Bitwise shifts and OR | `(current << 1) \| bit` packs bits; unsigned shift and `& 1` extract bits. |
| Buffered streaming | Reads chunks and processes one symbol at a time without retaining the entire input. |
| Two-pass algorithm | First pass counts frequencies; second pass encodes and verifies the source again. |
| CRC32 checksum | Helps detect accidental corruption or input changes; not cryptographic protection. |
| Interface and polymorphism | Services receive a `CompressionAlgorithm`; Huffman is the active implementation. |
| Encapsulation and composition | Internal stream state and service dependencies are kept private. |
| Inheritance | `CompressionException` extends `IOException`. |
| Java records | Concise data carriers with generated accessors (`FileHeader`, `HuffmanNode`, `CompressionResult`). |
| Dependency injection | Algorithm implementation is passed into service constructors. |
| Exception handling and resource management | Try-with-resources closes streams; `finally` removes temporary files on normal failures. |
| Validation and safe file publication | Invalid archives are rejected before final output is published. |
| Regression testing | Independent test groups verify algorithm, bit streams, file handling and optional RLE. |

## 8. Huffman coding explained with BANANA

The included `input/banana.txt` contains exactly `BANANA` (six ASCII bytes).

### Step 1 — Count frequencies

| Symbol | Frequency | ASCII decimal |
| --- | ---: | ---: |
| A | 3 | 65 |
| B | 1 | 66 |
| N | 2 | 78 |

The original file uses 6 × 8 = **48 bits (6 bytes)**.

### Step 2 — Build the priority queue and tree

Initially the queue contains `B:1`, `N:2`, `A:3`. Remove B and N, combine them into a node of weight 3, then combine that node with A. For ties, the subtree with the lower minimum byte value is removed first. A (65) precedes the combined B/N node (66); the first removed node becomes the left child.

```text
                [6]
              0 / \ 1
               /   \
            A:3    [3]
                 0 / \ 1
                  /   \
                B:1   N:2
```

### Step 3 — Generate binary codes

| Symbol | Huffman code | Bit count per symbol |
| --- | --- | ---: |
| A | `0` | 1 |
| B | `10` | 2 |
| N | `11` | 2 |

These codes match the actual implementation and are asserted in `HuffmanCodingTest.java`. Other valid Huffman implementations may choose different codes when weights tie.

### Step 4 — Encode BANANA

```text
Original:    B   A   N   A   N   A
Codes:       10  0   11  0   11  0
Payload:     100110110
```

The encoded payload has 9 meaningful bits: `(3 × 1) + (1 × 2) + (2 × 2) = 9`.

Payload-only reduction: `(48 - 9) / 48 × 100 = 81.25%`.

The bit stream packs these into two bytes, `10011011 00000000` (hex `9B 00`), with seven padding bits. The CPX header occupies `20 + 9 × 3 = 47` bytes. The actual archive is **49 bytes**, not 9 bits or 2 bytes. For this tiny input the full archive is larger than the 6-byte original. Larger repetitive inputs can amortize the header cost.

### Step 5 — Decode

Starting from the root, read `10` to reach B, `0` to reach A, `11` to reach N, and repeat. Stop after the six original bytes have been produced; verify padding, frequencies and CRC32. Output: `BANANA`.

### Try it yourself

```powershell
java -jar dist/compressx-1.0.jar compress input/banana.txt output/banana.cpx
java -jar dist/compressx-1.0.jar decompress output/banana.cpx output/banana-restored.txt
Get-Content output/banana-restored.txt
```

The restored content is `BANANA`. Expected archive size is 49 bytes; elapsed time varies.

## 9. Optional algorithm: Run-Length Encoding (RLE)

RLE encodes consecutive identical bytes as `(count, value)` pairs. `AAAAABBCC` becomes `(5,A), (2,B), (2,C)`, occupying six bytes in the example encoding instead of nine. Counts are capped at 255, so longer runs are split. It works well for long repeated runs but may expand data without them.

`RunLengthEncoding.java` has working `encode(byte[])` and `decode(byte[])` methods, with separate tests. It is an educational in-memory implementation; it is **not a selectable CLI compression method** and does not read or write `.cpx` files. Use Huffman for actual file compression in this release.

## 10. Custom CPX1 binary file format

The header contains 4-byte magic `CPX1`, 1-byte version, 1-byte algorithm ID, 8-byte original length, 4-byte CRC32, 2-byte symbol count, and a 9-byte frequency entry for each distinct byte. The payload contains actual packed Huffman bits, most significant bit first, with final zero padding. All multibyte fields are big-endian. See [file-format.md](docs/file-format.md) for the complete specification.

The format is not ZIP-compatible and does not store the original filename. Choose the destination path during decompression.

## 11. Time and space complexity

Let `n` be original bytes, `k` distinct byte values (at most 256), and `b` encoded payload bits.

| Operation | Time | Extra memory |
| --- | --- | --- |
| Frequency scan | O(n) | O(256) plus a fixed buffer |
| Huffman tree construction | O(k log k) | O(k) nodes and queue entries |
| Generate code strings | O(k²) worst case | O(k²) worst case for code strings |
| Encoding | O(n + b) | Fixed buffer plus tree/code table |
| Decoding | O(n + b) | Fixed buffer plus tree/code table |

The bound for code strings accounts for the worst-case tree depth. With the byte alphabet fixed at 256 symbols, the main file engine uses bounded auxiliary memory with respect to input file size. The optional RLE implementation uses in-memory byte arrays and does not share this streaming property.

## 12. Compression statistics

- Space saved (%) = `(1 - compressed bytes / original bytes) × 100`.
- Compression ratio = `original bytes / compressed bytes`.
- Elapsed time (ms) = `elapsed nanoseconds / 1,000,000`.

Statistics include the entire archive, including its header. Negative savings mean the archive grew. Empty original files have no meaningful percentage saving; the CLI shows N/A.


### 12.1 Real-world compression and decompression — Windows CSV test

This example records an actual Windows Command Prompt session supplied by the project author on 14 December 2026. The input was `company_dim.csv`; the output was a custom `.cpx` archive, which was then successfully decompressed to a CSV file using CompressX. The CSV data itself is not included in this documentation.

#### Terminal execution (compression and decompression)

```text
C:\Users\hp>cd C:\Users\hp\OneDrive\Desktop\CODING\Projects\CompressX

C:\Users\hp\OneDrive\Desktop\CODING\Projects\CompressX>java -jar dist/compressx-1.0.jar
=== CompressX | Java Huffman File Compression ===

1. Compress  2. Decompress  0. Exit
Choose: 1
Input file path: "C:\Users\hp\company_dim.csv"
Output file path: "D:\Downloads\company_dim.cpx"
Success: D:\Downloads\company_dim.cpx
Original: 22,284,190 bytes
Compressed: 16,587,675 bytes
Space saved: 25.56%
Ratio: 1.34:1
Time: 3351.82 ms

1. Compress  2. Decompress  0. Exit
Choose: 2
Input file path: D:\Downloads\company_dim.cpx
Output file path: D:\Downloads\company_dim.csv
Success: D:\Downloads\company_dim.csv
Original: 22,284,190 bytes
Compressed: 16,587,675 bytes
Space saved: 25.56%
Ratio: 1.34:1
Time: 1903.11 ms

1. Compress  2. Decompress  0. Exit
Choose: 0

C:\Users\hp\OneDrive\Desktop\CODING\Projects\CompressX>
```

#### Windows File Explorer screenshot

![Windows File Explorer showing company_dim.cpx at 15.8 MB and the restored company_dim.csv at 21.2 MB](docs/images/windows-compression-example.png)

*Actual screenshot supplied by the project author. Windows displays the compressed CPX file as 15.8 MB and the restored CSV as 21.2 MB. The screenshot also shows a PDF test with a much smaller size reduction; PDFs often contain already-compressed data.*

#### Actual compression results — visualization

![CompressX CSV compression benchmark: 21.25 MiB to 15.82 MiB, 25.56 percent space saved, 5.43 MiB saved, ratio 1.34 to 1 and 3.35 seconds compression time](docs/images/compression-results.png)

| Metric | Actual result |
| --- | ---: |
| Original CSV size | 22,284,190 bytes (21.25 MiB) |
| Compressed CPX size | 16,587,675 bytes (15.82 MiB) |
| Storage saved | 5,696,515 bytes (5.43 MiB) |
| Space saved | **25.56%** |
| Compression ratio | **1.34:1** |
| Compression time | 3,351.82 ms (3.35 seconds) |
| Decompression time | 1,903.11 ms (1.90 seconds) |
| Restored size | 22,284,190 bytes (21.25 MiB) |
| CLI status | Compression and decompression successful |

These measurements are from one run on the author's device; results and timings vary with file content and hardware. The archive size includes the header and padding.

#### Why Windows shows 15.8 MB instead of 16.59 MB

CompressX displays the exact number of bytes. Windows File Explorer uses binary multiples of 1,024 but labels the displayed size as MB. The technically precise unit for this calculation is MiB (mebibytes).

$$
\frac{16{,}587{,}675}{1024\times1024}=15.81924\ \text{MiB}\approx15.82\ \text{MiB}
$$

| Unit | Definition | Compressed archive |
| --- | ---: | ---: |
| MB (decimal megabytes) | 1,000,000 bytes | 16.59 MB |
| MiB (binary mebibytes) | 1,048,576 bytes | 15.82 MiB |
| Windows File Explorer display | Binary calculation labeled MB | 15.8 MB |

No data is missing from the size display: the units and display precision are different.

The exact space saving is calculated from bytes, not from rounded File Explorer values:

```text
Bytes saved = 22,284,190 - 16,587,675 = 5,696,515 bytes
Space saved = (5,696,515 / 22,284,190) × 100 = 25.56%
Ratio       = 22,284,190 / 16,587,675 = 1.34:1
```

#### Verify lossless restoration

The successful decompression and original-size result are shown in the terminal log. CompressX checks CRC32 as part of decompression. To independently verify that this specific restored CSV is byte-for-byte identical to the input, run this command in Windows Command Prompt:

```cmd
fc /b "C:\Users\hp\company_dim.csv" "D:\Downloads\company_dim.csv"
```

Or compare the SHA-256 hashes in PowerShell:

```powershell
Get-FileHash "C:\Users\hp\company_dim.csv", "D:\Downloads\company_dim.csv" -Algorithm SHA256
```

These additional verification commands are suggested follow-up checks; their results were not supplied with this example.

## 13. Build and testing

The prebuilt JAR requires only a Java runtime (17+). To rebuild or run tests, install a JDK 17+ and add it to PATH. From PowerShell:

```powershell
.\build.bat
.\test.bat
.\run.bat
```

In Command Prompt, omit the ` .\` prefix. Maven is optional: `mvn clean package` creates `target/compressx-1.0.jar`. The standalone tests are not automatically executed by Maven; use `test.bat` or the commands below.

Linux/macOS shell build and tests:

```bash
mkdir -p target/classes target/test-classes dist
find src/main/java -name '*.java' > target/sources.txt
javac --release 17 -d target/classes @target/sources.txt
jar --create --file dist/compressx-1.0.jar --main-class com.compressx.Main -C target/classes .
find src/test/java -name '*.java' > target/test-sources.txt
javac --release 17 -cp target/classes -d target/test-classes @target/test-sources.txt
java -cp target/classes:target/test-classes com.compressx.SelfTest
```

The 18 test cases cover BANANA frequencies, tree/codes and payload; bit packing, reading and invalid padding; six round trips (empty, single-symbol, all 256 bytes, random binary, BANANA, repetitive text); corrupt/truncated archives and overwrite protection; optional RLE encoding, long/empty runs and invalid data. The source and JAR were compiled and tested with OpenJDK 21 targeting Java 17. Windows batch files and the Maven build were not executed in the Linux environment.

## 14. Recommended source reading order

1. `FrequencyCounter.java` — understand byte counting.
2. `HuffmanNode.java` — learn the binary tree representation.
3. `HuffmanTree.java` — understand the heap, greedy merging and recursion.
4. `BitOutputStream.java` and `BitInputStream.java` — understand real binary packing.
5. `FileHeader.java` and `HeaderIO.java` — understand archive metadata.
6. `HuffmanCoding.java` — connect all pieces into the algorithm.
7. `CompressionService.java`, `DecompressionService.java`, and `CompressionController.java` — understand the full architecture.
8. Test classes — verify each component, then study optional RLE.

## 15. Limitations and future scope

This is an educational, single-file CLI engine, not a production-grade archival tool. It does not implement encryption, authentication, folder archives, a GUI, parallel compression or cloud integration. Already-compressed files (many PDFs, images, videos, ZIP archives) may grow, as can very small files. CRC32 detects accidental corruption but cannot prove authenticity. Do not decompress unknown archives without adequate disk space and appropriate safeguards. Abrupt termination may leave temporary files. A future release could integrate RLE, LZ77/LZW, JavaFX, batch compression, performance benchmarks, a raw-data fallback, resource limits and a Spring Boot or AWS deployment.

## 16. Portfolio summary

**CompressX — Java Lossless File Compression Engine:** Designed a modular Core Java CLI application implementing deterministic Huffman coding from scratch, using priority queues, binary trees, recursive traversal, bit manipulation, buffered I/O, a custom binary archive format and CRC32 integrity checks. Included automated regression tests and an optional RLE algorithm for comparison.

License: MIT (see `LICENSE`).
