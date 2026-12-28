# AES Encryption & Decryption

A Java application that demonstrates symmetric encryption and decryption using the Advanced Encryption Standard (AES).

The application features a graphical user interface built with Java Swing, allowing users to encrypt and decrypt text.

## Features

- AES encryption and decryption.
- Supports 128-bit, 192-bit and 256-bit encryption keys.
- Generates a random secret key when the application starts.
- Base64 encoding for displaying encrypted data as text.
- Graphical user interface built with Java Swing.

## How to Run

### Requirements

- Java Development Kit (JDK) installed.
- Java IDE or terminal.

### Run using an IDE

1. Clone the repository.
2. Import the project into your preferred Java IDE.
3. Run `Main.java`.
4. The graphical application will open.

### Run using the terminal

Compile the source files:

```bash
javac -d out src/aes/gui/*.java
```

Run the application:

```bash
java -cp out aes.gui.Main
```


