# How to compile and run

You need a free JDK 17 or newer (check with `javac -version`). Open a terminal in this folder, then:

    javac invalid_quantity_exception.java delivery_reader.java
    java DeliveryReader
    java DeliveryReader missing.txt

Run the commands from this folder so the program can find deliveries.txt.

## What counts as a rejected line
- the quantity is not a whole number, such as ten
- the line does not have exactly three comma-separated parts
- the quantity is zero or negative

Blank lines and lines that start with # are skipped, not rejected. Line numbers count every line in the file, starting at 1, including comments and blank lines.

## Why are the file names lowercase?
Only a public class must match its file name exactly. These classes have no public keyword, so lowercase names compile.

If javac reports "cannot find symbol" for one of the classes, compile both source files in the command, or use javac *.java.

Do not edit deliveries.txt to hide a problem; your code should handle it. Submit .java files, not .class files. Do not put passwords, tokens or API keys in any code you share.
