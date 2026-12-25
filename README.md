# Milestone 4: Safe file parsing with exceptions

## Compile and run
Requires JDK 17 or newer. Open a terminal in this folder:

```bash
javac invalid_quantity_exception.java delivery_reader.java
java DeliveryReader
java DeliveryReader missing.txt
```

Run the commands from this folder so the program can locate `deliveries.txt`.

## What the program does
- Reads the supplied fictional file.
- Shows a friendly message if the file cannot be opened; it does not print a stack trace.
- Skips blank lines and lines beginning with `#`.
- Requires exactly three non-empty comma-separated fields: `id,item,quantity`.
- Catches `NumberFormatException` for quantities that are not whole numbers.
- Throws and catches the custom checked `InvalidQuantityException` for zero or negative quantities.
- Prints the accepted count, total accepted quantity, and one rejection reason with the original file line number.

## Test results
With the supplied `deliveries.txt`, five records are accepted with a total quantity of 99. Four records are rejected: a non-numeric quantity, a missing field, a negative quantity and a zero quantity. See `output-deliveries.txt` and `output-missing-file.txt`.

## Boundary/failure tests
The supplied data exercises the key failure cases: `ten`, a two-field line, `-3`, and `0`. The missing-file run verifies the friendly error path. Blank and comment lines are skipped rather than counted as rejected.

## One implementation decision
I used `split(",", -1)` so Java keeps empty trailing fields. This lets the program detect missing values instead of silently dropping them. I also catch `NumberFormatException` before `IllegalArgumentException` because the former is a subclass of the latter.

## What I learned
A custom checked exception makes the invalid-quantity rule explicit, while the line number in its message makes the problem easy to locate in the original file.
