package Exceptions.ProductException;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(String message) {

        super("Product Id : " + message + " is not Available in the DataBase.");

    }
}
