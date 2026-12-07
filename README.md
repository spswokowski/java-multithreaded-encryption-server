# Multithreaded Java Client–Server Encryption Application

This Java project demonstrates a Swing desktop client communicating with a multithreaded TCP server. The server listens on port 5525 and gives each connected client its own worker thread. Messages are encrypted using a repeating sequence of Caesar shifts (+5, +19, +19, +5, +19) while preserving capitalization, spaces, numbers, and punctuation. Built for an applied computing networking course, the project combines socket programming, multithreading, and connection logging in one application.

## Requirements

- JDK 11 or later (tested with JDK 21).
- A desktop environment capable of displaying a Java Swing window.
- Optional: Apache NetBeans to open the existing Ant project and edit the GUI with the Form Designer.

## Download and run

Download this repository as a ZIP from GitHub (Code → Download ZIP), then extract it. Alternatively, clone the repository using Git. Open a terminal in the extracted project directory.

**1. Compile the Java files:**

```sh
javac -d out src/Server.java src/ServerThread.java src/PolyAlphabet.java src/Client.java
```

**2. Start the server in that terminal:**

```sh
java -cp out Server
```

The server listens on port 5525 until it is stopped (for example with Ctrl+C). Keep this terminal open.

**3. Open a second terminal in the same directory and launch the GUI client:**

```sh
java -cp out Client
```

The client defaults to localhost and 5525. Click Connect, type a message, and click send to see the encrypted response. You can launch additional clients in separate terminals to test concurrent connections. Send quit to receive `Good Bye!` and close the connection, or click Disconnect.

## Notes and limitations

- The messages are transmitted as plaintext to the server, and the cipher is not appropriate for protecting sensitive information.
- The Swing client performs network reads on its UI thread. A slow or unresponsive server may temporarily make the client window unresponsive.
- The default address assumes the client and server run on the same machine. For a two-computer demonstration, change the client host to the server machine's reachable IP and ensure TCP port 5525 is allowed by the firewall.
