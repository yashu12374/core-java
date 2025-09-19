package com.xworkz.amazonapp.amazon;

import com.xworkz.amazonapp.product.Product;

public class Amazon {
    public Amazon(int size){
    products = new Product[size];
    }
    public Product[] products;
    int index;

    public boolean addProduct(Product product){
        boolean isProductAdded = false;
        if (product != null){
            products[index++]=product;
            isProductAdded = true;
        }
        else {
            System.out.println("Invalid product");
        }
        return isProductAdded;
    }

    public boolean updateProductNameByProductId(int productId,String updateProductName){
        boolean productNameUpdate = false;

            for (Product product:this.products){
                if (product.getProductId()==productId){
                    product.setProductName(updateProductName);
                    System.out.println("Update product name");
                    productNameUpdate = true;
                }
            }
        if (productNameUpdate == false) System.out.println("product id" +productId+ "does not exist");
        return productNameUpdate;
    }

    public boolean updateBrandByModelName(String updateBrand, String modelName){
        boolean brandUpdate = false;

        for (Product product : this.products){
            if (product.getModelName().equals(modelName)){
                product.setBrand(updateBrand);
                System.out.println("Update Brand name");
                brandUpdate = true;
            }
        }
        if (brandUpdate == false) System.out.println("model name" +modelName+ "does not exist");
        return brandUpdate;
    }

    public boolean updatePriceByProductId(int productId,double updatePrice){
        boolean priceUpdate = false;

        for (Product product : this.products){
            if (product.getProductId()==productId){
                product.setPrice(updatePrice);
                System.out.println("Update Price");
                priceUpdate = true;
            }
        }
        if (priceUpdate == false) System.out.println("product id" +productId+ "does not exist");
        return priceUpdate;
    }

    public String getProductNameByBrand(String brand){
        String productName = null;

            for(Product product:this.products){
                if (product.getBrand().equals(brand)){
                   return product.getProductName();
                }
            }
         if (productName == null) System.out.println("Product name is not found with brand"+brand);
         return productName;
    }

    public String getBrandByProductName(String productName) {
        String brand = null;
        for (Product product : this.products) {
            if (product.getProductName().equals(productName)) {
                return product.getBrand();
            }
        }
        if (brand==null)System.out.println("Brand not found for product name: " + productName);
        return brand;
    }

    public String getItemWeightByBrand(String brand){
        String itemWeight = null;
        for (Product product:this.products){
            if (product.getBrand().equals(brand)){
               return product.getItemWeight();
            }
        }
        if (itemWeight == null) System.out.println("Item weight not found brand: "+brand);
        return itemWeight;
    }

    public double getPriceByProductName(String productName1){
        double price = 0.0;

        for (Product product : this.products){
            if (product.getProductName().equals(productName1)){
                return product.getPrice();
            }
        }
        if (price!=0.0) System.out.println("Price is not found productName:"+productName1);
        return price;
    }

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

