package Models.exceptions;

import Models.Product;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(String productName) {

    }
}
