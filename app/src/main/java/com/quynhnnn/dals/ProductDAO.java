package com.quynhnnn.dals;

import com.quynhnnn.models.DataWarehouse;
import com.quynhnnn.models.Product;

import java.util.ArrayList;

public class ProductDAO {

    public static ArrayList<Product> getProductsByCategoryId(String categoryId) {
        ArrayList<Product> result = new ArrayList<>();
        ArrayList<Product> allProducts = DataWarehouse.getProducts();
        for (Product p : allProducts) {
            if (p.getCateId() != null && p.getCateId().equals(categoryId)) {
                result.add(p);
            }
        }
        return result;
    }
}
