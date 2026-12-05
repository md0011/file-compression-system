# File Compression System

A console-based File Compression System developed using Java that uses the **Huffman Coding Algorithm** to compress and decompress text files without losing any information.

## Features

- **Lossless Compression:** Compress text files while preserving their original content.
- **Huffman Coding:** Uses the Huffman Coding Algorithm to generate variable-length binary codes.
- **File Decompression:** Restores compressed files to their original text.
- **Compression Statistics:** Displays original size, compressed size, space saved, compression ratio, and space-saving percentage.
- **Edge Case Handling:** Supports empty files, single-character files, and files containing unique characters.
- **Console Interface:** Simple interactive menu for compression and decompression.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Huffman Coding Algorithm
- HashMap
- PriorityQueue
- File Handling (Java I/O)

## Project Structure

```text
file-compression-system/
│
├── src/
│   ├── Main.java
│   ├── FileCompressor.java
│   ├── FileDecompressor.java
│   ├── HuffmanEncoder.java
│   ├── HuffmanNode.java
│   └── HuffmanTree.java
│
├── input/
│   └── sample.txt
│
├── output/
│   └── sample.huff
│
├── restore/
│   └── restored.txt
│
├── bin/
│
└── README.md
```

## How It Works

The application uses the Huffman Coding Algorithm, a lossless data compression technique.

1. **Frequency Analysis:** Calculates how frequently each character appears in the input file.
2. **Huffman Tree Construction:** Builds a binary tree based on character frequencies.
3. **Code Generation:** Generates unique binary codes for each character.
4. **Encoding:** Converts the original text into binary data using the generated Huffman codes.
5. **Compression:** Stores the encoded data and required metadata in a compressed `.huff` file.
6. **Decompression:** Reconstructs the original text using the stored metadata and Huffman decoding.

## Getting Started

### Prerequisites

- Java Development Kit (JDK)
- Command Prompt or Terminal

### Installation

**1. Clone the repository**

```bash
git clone https://github.com/md0011/file-compression-system
```

**2. Navigate to the project directory**

```bash
cd file-compression-system
```

**3. Compile the Java files**

```bash
javac -d bin src/*.java
```

**4. Run the application**

```bash
java -cp bin Main
```

## Usage

After running the application, the following menu appears:

```text
================================
      FILE COMPRESSION SYSTEM
================================
1. Compress File
2. Decompress File
3. Exit

Enter your choice:
```

### Compress a File

1. Select option `1`.
2. Enter the input text file path.
3. Enter the output compressed file path.
4. View the compression statistics.

Example:

```text
Enter your choice: 1
Enter input file path: input/sample.txt
Enter output file path: output/sample.huff
```

### Decompress a File

1. Select option `2`.
2. Enter the compressed file path.
3. Enter the destination file path.
4. The original content will be restored.

Example:

```text
Enter your choice: 2
Enter compressed file path: output/sample.huff
Enter output file path: restore/restored.txt
```

## Performance Results

Tested with a large text file:

| Metric | Result |
|---|---:|
| Original File Size | 119,208 bytes |
| Compressed File Size | 62,535 bytes |
| Space Saved | 56,673 bytes |
| Compression Ratio | 1.91:1 |
| Space Saved | 47.54% |

The decompressed file was verified against the original file using byte-by-byte comparison, confirming successful lossless restoration.

**Note:** Small files may become larger after compression due to the additional metadata stored in the compressed file.

## Testing

The application was tested with:

- Normal text files
- Empty files
- Single-character files
- Files containing unique characters
- Large text files
- Invalid input file paths
- Invalid compressed file paths
