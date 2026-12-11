package Models;

import java.util.LinkedHashMap;
import java.util.Map;

public class Inventory {

    private final Map<Product, Integer> stock = new LinkedHashMap<>();


    public void addStock(Product product, int quantity) {

    }

    public int stockOf(Product product) {
        return 0;
    }

    public void reserve(Product product, int quantity) {

    }

    @Override
    public String toString() {
        return "";
    }

}
