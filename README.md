# FileMonitor

FileMonitor is a Java-based cybersecurity project designed to monitor files and detect changes between two scans. It helps identify files that have been added, deleted, or modified, making it useful for basic file integrity monitoring.

## How It Works

The program asks the user to provide a folder path and performs an initial scan. For each file, it collects information such as:

- File name
- File path
- File size
- Last modified time

The program then performs a second scan and compares the results with the first scan.

## Technologies & Data Structures

### Java File I/O
The `File` class is used to access the folder and retrieve information about each file, such as its name, path, size, and last modified time.

### HashMap
A `HashMap<String, FileMon>` is used to store information about each file.

The file name is used as the key, while the `FileMon` object stores the file's information.

This makes it easy to find the information of a specific file when comparing the first and second scans.

### HashSet
Two `HashSet<String>` objects are used to store the file names from each scan.

A `HashSet` is useful because it stores unique values and provides operations such as `equals()` and `removeAll()`, which make it easier to compare the two sets of files.

For example, the program can determine:
- Which files were deleted
- Which files were added
- Whether the two scans contain the same files

### FileMon Class
The `FileMon` class represents a file and stores its:

- Name
- Path
- Size
- Last modified time

This keeps the file information organized inside the `HashMap`.

## Detected Changes

The program currently detects:

- **Added files** – files that appear in the second scan but not the first.
- **Deleted files** – files that existed in the first scan but not the second.
- **Modified files** – files that exist in both scans but have a different size or last modified time.

## Future Improvements

A future improvement is to add file hashing, such as SHA-256, to detect changes in file content even when the file size remains the same.

## Technologies

- Java
- Java File I/O
- HashMap
- HashSet
- Object-Oriented Programming
