package com.csc311.assignment3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class productListController {


    private ProductListBean products;

    @Autowired
    public productListController(ProductListBean products) {
        this.products = products;
    }


    @GetMapping(value = "/")
    public String showIndex(Model model) {
        model.addAttribute("products", products);
        return "index";
    }

    @GetMapping("/productDetail")
    public String productDetail(@RequestParam String id, Model model) {
        Product targetProduct = null;
        for (Product p : products.getProductList()) {
            if (id.equals(p.getId())) {
                targetProduct = p;
            }
        }
        model.addAttribute("p", targetProduct);
        return "productDetail";
    }

}
