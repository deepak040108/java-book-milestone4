/**
 * Checked exception for a delivery line whose quantity is zero or negative.
 */
class InvalidQuantityException extends Exception {
    InvalidQuantityException(int lineNumber, int quantity) {
        super("quantity must be greater than zero (found " + quantity
                + " on line " + lineNumber + ")");
    }
}
