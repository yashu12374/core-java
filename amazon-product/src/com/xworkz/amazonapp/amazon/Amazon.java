package com.xworkz.amazonapp.amazon;

import com.xworkz.amazonapp.product.Product;

public interface Amazon {

    boolean addProduct(Product product);

    boolean updateProductNameByProductId(int productId,String updateProductName);

    boolean updateBrandByModelName(String updateBrand, String modelName);

    boolean updatePriceByProductId(int productId,double updatePrice);

    String getProductNameByBrand(String brand);

    String getBrandByProductName(String productName);

    String getItemWeightByBrand(String brand);

    double getPriceByProductName(String productName1);

    void getProduct();
}
