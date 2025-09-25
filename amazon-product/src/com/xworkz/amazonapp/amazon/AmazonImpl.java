package com.xworkz.amazonapp.amazon;

import com.xworkz.amazonapp.exception.*;
import com.xworkz.amazonapp.product.Product;

public class AmazonImpl implements Amazon {
    public AmazonImpl(int size){
    products = new Product[size];
    }
    public Product[] products;
    int index;

    @Override
    public boolean addProduct(Product product){
        boolean isProductAdded = false;
        try {
            if (product != null) {
                products[index++] = product;
                isProductAdded = true;
            } else {
                throw new ProductNotAddedException("Invalid product");
            }
        }catch (ProductNotAddedException e){
            e.printStackTrace();
        }
        return isProductAdded;
    }
@Override
    public boolean updateProductNameByProductId(int productId,String updateProductName){
        boolean productNameUpdate = false;
        try {
            for (Product product : this.products) {
                if (product.getProductId() == productId) {
                    product.setProductName(updateProductName);
                    System.out.println("Update product name");
                    productNameUpdate = true;
                } else {
                    throw new ProductNameNotUpdateByProductIdException("Product id is not found");
                }
            }
        }catch (ProductNameNotUpdateByProductIdException e){
            e.printStackTrace();
        }
        return productNameUpdate;
    }
@Override
    public boolean updateBrandByModelName(String updateBrand, String modelName){
        boolean brandUpdate = false;
        try {
            for (Product product : this.products) {
                if (product.getModelName().equals(modelName)) {
                    product.setBrand(updateBrand);
                    System.out.println("Update Brand name");
                    brandUpdate = true;
                } else {
                    throw new ProductBrandNotUpdateByModelNameException("Model name is not found");
                }
            }
        }catch (ProductBrandNotUpdateByModelNameException e){
            e.printStackTrace();
        }
        return brandUpdate;
    }
@Override
    public boolean updatePriceByProductId(int productId,double updatePrice){
        boolean priceUpdate = false;
        try {
            for (Product product : this.products) {
                if (product.getProductId() == productId) {
                    product.setPrice(updatePrice);
                    System.out.println("Update Price");
                    priceUpdate = true;
                } else {
                    throw new ProductPriceNotUpdateByProductIdException("Product id is not found");
                }
            }
        }catch (ProductPriceNotUpdateByProductIdException e){
            e.printStackTrace();
        }
        return priceUpdate;
    }
@Override
    public String getProductNameByBrand(String brand){
        String productName = null;
            try {
                for (Product product : this.products) {
                    if (product.getBrand().equals(brand)) {
                        return product.getProductName();
                    } else {
                        throw new ProductNameNotGetByBrandException("Product name is not found with brand");
                    }
                }
            }catch (ProductNameNotGetByBrandException e){
                e.printStackTrace();
            }
         return productName;
    }
@Override
    public String getBrandByProductName(String productName) {
        String brand = null;
        try {
            for (Product product : this.products) {
                if (product.getProductName().equals(productName)) {
                    return product.getBrand();
                } else {
                    throw new ProductBrandNotGetByProductNameException("Brand not found for product name");
                }
            }
        }catch (ProductBrandNotGetByProductNameException e){
            e.printStackTrace();
        }
        return brand;
    }
@Override
    public String getItemWeightByBrand(String brand){
        String itemWeight = null;
        try {
            for (Product product : this.products) {
                if (product.getBrand().equals(brand)) {
                    return product.getItemWeight();
                } else {
                    throw new ProductItemWeightNotGetByBrandException("Item weight not found brand");
                }
            }
        }catch (ProductItemWeightNotGetByBrandException e){
            e.printStackTrace();
        }
        return itemWeight;
    }
@Override
    public double getPriceByProductName(String productName1){
        double price = 0.0;
        try {
            for (Product product : this.products) {
                if (product.getProductName().equals(productName1)) {
                    return product.getPrice();
                } else {
                    throw new ProductPriceNotGetByProductNameException("Price is not found productName");
                }
            }
        }catch(ProductPriceNotGetByProductNameException e){
            e.printStackTrace();
        }
        return price;
    }
@Override
    public void getProduct(){
        System.out.println("List of Product: "+products.length);
        for (Product product : products){
            System.out.println("Product id: "+product.getProductId());
            System.out.println("Product name: "+product.getProductName());
            System.out.println("Product brand: "+product.getBrand());
            System.out.println("Product model name: "+product.getModelName());
            System.out.println("Product color: "+product.getColor());
            System.out.println("Product price: "+product.getPrice());
            System.out.println("Product item weight: "+product.getItemWeight());
            System.out.println("");
        }
    }

    /*Product product;
    public boolean addProduct(Product product){
        boolean isProductAdded = false;
        boolean isProductInfo = false;

        ProductValidator productValidator = new ProductValidator();
        isProductInfo = productValidator.validateProductInfo(product);

        if (isProductInfo){
            this.product = product;
            isProductAdded = true;
        }
        return isProductAdded;
    }
    public boolean updateProductPrice(double price) {
        boolean isPriceUpdate = false;
        if (price > 0) {
            product.setPrice(price);
            isPriceUpdate = true;
        }
        return isPriceUpdate;
    }
    public void getProductInfo(){
        System.out.println("Product id: "+product.getProductId());
        System.out.println("Product name: "+product.getProductName());
        System.out.println("Product brand: "+product.getBrand());
        System.out.println("Product model name: "+product.getModelName());
        System.out.println("Product color: "+product.getColor());
        System.out.println("Product price: "+product.getPrice());
        System.out.println("Product item weight: "+product.getItemWeight());
    }*/

    }

