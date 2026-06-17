package lk.jiat.bcd.stock;

import jakarta.ejb.Stateless;

import java.util.HashMap;
import java.util.Map;

@Stateless
public class StockBean implements StockService {

    private Map<String,Integer> stock = new HashMap<>();

    public StockBean() {
        stock.put("Apple",25);
        stock.put("Banana",10);
        stock.put("Orange",15);
        stock.put("Watermelon",20);
        stock.put("Pineapple",30);
    }

    @Override
    public int getStock(String product) {
        return stock.getOrDefault(product,0);
    }
}
