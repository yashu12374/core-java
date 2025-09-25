package com.xworkz.amazonapp;

import com.xworkz.amazonapp.amazon.Amazon;
import com.xworkz.amazonapp.amazon.AmazonImpl;
import com.xworkz.amazonapp.product.Product;

import java.util.Scanner;

public class AmazonRunner {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter no of Products:");
        int size = scanner.nextInt();

        AmazonImpl amazon = new AmazonImpl(size);
        System.out.println("Products are");
        for (int i=0; i<size; i++){
            Product product = new Product();
            System.out.println("Enter product id:");
            product.setProductId(scanner.nextInt());
            System.out.println("Enter product name:");
            product.setProductName(scanner.next());
            System.out.println("Enter product brand:");
            product.setBrand(scanner.next());
            System.out.println("Enter model name:");
            product.setModelName(scanner.next());
            System.out.println("Enter color:");
            product.setColor(scanner.next());
            System.out.println("Enter product prize:");
            product.setPrice(scanner.nextDouble());
            System.out.println("Enter product item weight:");
            product.setItemWeight(scanner.next());

            amazon.addProduct(product);
        }
        amazon.getProduct();

        System.out.println("Enter product id with update product name:"); scanner.nextLine();
        int productId = scanner.nextInt();
        System.out.println("Enter update product name: ");
        amazon.updateProductNameByProductId(productId,scanner.next());
        amazon.getProduct();

        System.out.println("Enter product model name with update product brand:"); scanner.nextLine();
        String modelName = scanner.next();
        System.out.println("Enter update product brand:");
        amazon.updateBrandByModelName(modelName,scanner.next());
        amazon.getProduct();

        System.out.println("Enter project id with update price:"); scanner.nextLine();
        int projectId = scanner.nextInt();
        System.out.println("Enter update price:");
        amazon.updatePriceByProductId(projectId,scanner.nextDouble());
        amazon.getProduct();

        System.out.println("Enter brand name to fetch the product name:"); scanner.nextLine();
        String brand = amazon.getProductNameByBrand(scanner.next());
        System.out.println(brand);

        System.out.println("Enter product name to fetch the brand:"); scanner.nextLine();
        String productName = amazon.getBrandByProductName(scanner.next());
        System.out.println(productName);

        System.out.println("Enter Product brand to fetch the item weight:"); scanner.nextLine();
        String itemWeight = amazon.getItemWeightByBrand(scanner.next());
        System.out.println(itemWeight);

        System.out.println("Enter Product name to fetch the price:"); scanner.nextLine();
        double productName1 =amazon.getPriceByProductName(scanner.next());
        System.out.println(productName1);


        /*Product product = new Product();
        product.setProductId(1);
        product.setProductName("Laptop");
        product.setBrand("HP");
        product.setModelName("HP laptop");
        product.setColor("Silver");
        product.setPrice(42990.00);
        product.setItemWeight("1700 grams");

        Amazon amazon = new Amazon();
        boolean addProduct = amazon.addProduct(product);

        if (addProduct){
            amazon.getProductInfo();
        }
        amazon.updateProductPrice(7889.00);
        amazon.getProductInfo();
    }*/

        /*Product product1 = new Product();
        product1.setProductId(1);
        product1.setProductName("Laptop");
        product1.setBrand("HP");
        product1.setModelName("HP Pavilion");
        product1.setColor("Silver");
        product1.setPrice(42990.00);
        product1.setItemWeight("1700 grams");


        Product product2 = new Product();
        product2.setProductId(2);
        product2.setProductName("Smartphone");
        product2.setBrand("Samsung");
        product2.setModelName("Galaxy S23");
        product2.setColor("Phantom Black");
        product2.setPrice(79999.00);
        product2.setItemWeight("168 grams");

        Product product3 = new Product();
        product3.setProductId(3);
        product3.setProductName("Headphones");
        product3.setBrand("Sony");
        product3.setModelName("WH-1000XM4");
        product3.setColor("Black");
        product3.setPrice(24990.00);
        product3.setItemWeight("255 grams");

        Product product4 = new Product();
        product4.setProductId(4);
        product4.setProductName("Smartwatch");
        product4.setBrand("Apple");
        product4.setModelName("Apple Watch Series 8");
        product4.setColor("Starlight");
        product4.setPrice(45900.00);
        product4.setItemWeight("32 grams");

        Product product5 = new Product();
        product5.setProductId(5);
        product5.setProductName("Tablet");
        product5.setBrand("Lenovo");
        product5.setModelName("Tab M10");
        product5.setColor("Gray");
        product5.setPrice(18990.00);
        product5.setItemWeight("460 grams");

        Product product6 = new Product();
        product6.setProductId(6);
        product6.setProductName("Bluetooth Speaker");
        product6.setBrand("JBL");
        product6.setModelName("Flip 6");
        product6.setColor("Blue");
        product6.setPrice(11990.00);
        product6.setItemWeight("550 grams");

        Product product7 = new Product();
        product7.setProductId(7);
        product7.setProductName("Camera");
        product7.setBrand("Canon");
        product7.setModelName("EOS 1500D");
        product7.setColor("Black");
        product7.setPrice(38990.00);
        product7.setItemWeight("475 grams");

        Product product8 = new Product();
        product8.setProductId(8);
        product8.setProductName("Microwave Oven");
        product8.setBrand("LG");
        product8.setModelName("NeoChef");
        product8.setColor("Black");
        product8.setPrice(15990.00);
        product8.setItemWeight("18 kg");

        Product product9 = new Product();
        product9.setProductId(9);
        product9.setProductName("Refrigerator");
        product9.setBrand("Whirlpool");
        product9.setModelName("IntelliFresh");
        product9.setColor("Silver");
        product9.setPrice(30990.00);
        product9.setItemWeight("58 kg");

        Product product10 = new Product();
        product10.setProductId(10);
        product10.setProductName("Washing Machine");
        product10.setBrand("Samsung");
        product10.setModelName("EcoBubble");
        product10.setColor("White");
        product10.setPrice(26990.00);
        product10.setItemWeight("62 kg");

        Product product11 = new Product();
        product11.setProductId(11);
        product11.setProductName("Air Conditioner");
        product11.setBrand("Daikin");
        product11.setModelName("FTKP50");
        product11.setColor("White");
        product11.setPrice(39990.00);
        product11.setItemWeight("11.5 kg (indoor unit)");

        Product product12 = new Product();
        product12.setProductId(12);
        product12.setProductName("Television");
        product12.setBrand("Sony");
        product12.setModelName("Bravia 55X80J");
        product12.setColor("Black");
        product12.setPrice(67990.00);
        product12.setItemWeight("14.5 kg");

        Product product13 = new Product();
        product13.setProductId(13);
        product13.setProductName("Mixer Grinder");
        product13.setBrand("Preethi");
        product13.setModelName("Zodiac MG-218");
        product13.setColor("Steel/Black");
        product13.setPrice(8490.00);
        product13.setItemWeight("6.9 kg");

        Product product14 = new Product();
        product14.setProductId(14);
        product14.setProductName("Ceiling Fan");
        product14.setBrand("Crompton");
        product14.setModelName("Aura Prime");
        product14.setColor("Ivory");
        product14.setPrice(2990.00);
        product14.setItemWeight("3.7 kg");

        Product product15 = new Product();
        product15.setProductId(15);
        product15.setProductName("Induction Cooktop");
        product15.setBrand("Philips");
        product15.setModelName("Viva Collection");
        product15.setColor("Black");
        product15.setPrice(3490.00);
        product15.setItemWeight("2.7 kg");

        Product product16 = new Product();
        product16.setProductId(16);
        product16.setProductName("Electric Kettle");
        product16.setBrand("Pigeon");
        product16.setModelName("Favourite 1.5L");
        product16.setColor("Steel/Black");
        product16.setPrice(990.00);
        product16.setItemWeight("940 grams");

        Product product17 = new Product();
        product17.setProductId(17);
        product17.setProductName("Water Purifier");
        product17.setBrand("Kent");
        product17.setModelName("Grand Plus");
        product17.setColor("White/Blue");
        product17.setPrice(15990.00);
        product17.setItemWeight("8.4 kg");

        Product product18 = new Product();
        product18.setProductId(18);
        product18.setProductName("Gaming Console");
        product18.setBrand("Sony");
        product18.setModelName("PlayStation 5");
        product18.setColor("White/Black");
        product18.setPrice(54990.00);
        product18.setItemWeight("4.5 kg");

        Product product19 = new Product();
        product19.setProductId(19);
        product19.setProductName("Vacuum Cleaner");
        product19.setBrand("Dyson");
        product19.setModelName("V11 Absolute Pro");
        product19.setColor("Purple");
        product19.setPrice(52990.00);
        product19.setItemWeight("3 kg");

        Amazon amazon = new Amazon();
        amazon.addProduct(product1);
        amazon.addProduct(product2);
        amazon.addProduct(product3);
        amazon.addProduct(product4);
        amazon.addProduct(product5);
        amazon.addProduct(product6);
        amazon.addProduct(product7);
        amazon.addProduct(product8);
        amazon.addProduct(product9);
        amazon.addProduct(product10);
        amazon.addProduct(product11);
        amazon.addProduct(product12);
        amazon.addProduct(product13);
        amazon.addProduct(product14);
        amazon.addProduct(product15);
        amazon.addProduct(product16);
        amazon.addProduct(product17);
        amazon.addProduct(product18);
        amazon.addProduct(product19);
        amazon.getProduct();*/
    }
}
