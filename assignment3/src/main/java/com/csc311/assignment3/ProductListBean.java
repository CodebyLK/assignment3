package com.csc311.assignment3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@Component
public class ProductListBean {
    List<Product> productList;

    //@Autowired
    public ProductListBean() {

        productList = new ArrayList<>();

        try {
            String resourceName = "Products.csv";

            Resource resource = new ClassPathResource(resourceName);
            File file;
            file = resource.getFile();

            FileReader fr = new FileReader(file);
            Scanner infile = new Scanner(fr);

            while (infile.hasNext()) {

                String data = infile.nextLine();
                String[] dataSplit = data.split(",");

                String id = dataSplit[0];
                String name = dataSplit[1];
                double price = Double.parseDouble(dataSplit[2]);
                String stockStatus = dataSplit[3];
                double rating = Double.parseDouble(dataSplit[4]);
                String description = dataSplit[5];
                String customerReview = dataSplit[6];

                productList.add(new Product(id, name, price, stockStatus, rating, description, customerReview));

            }
            infile.close();
            fr.close();

        } catch (IOException e) {

            throw new RuntimeException(e);
        }

    }

    public List<Product> getProductList() {
        return productList;
    }
}
