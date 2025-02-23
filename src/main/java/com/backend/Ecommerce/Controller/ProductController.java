package com.backend.Ecommerce.Controller;

import com.backend.Ecommerce.Service.ProductService;
import com.backend.Ecommerce.model.Product;
import jakarta.annotation.Resource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/product")
public class ProductController {

    ProductService productService;

    ProductController(ProductService productService){
        this.productService = productService;
    }

    @GetMapping("/get")
    public List<Product> getProducts() {
        return productService.getProducts();
    }

    @PostMapping("/update")
    public void updateProduct(      @RequestParam("id") int id,
                                    @RequestParam("name") String name,
                                    @RequestParam("price") Integer price,
                                    @RequestParam(value = "image",required = false) MultipartFile image) {
        productService.updateProduct(id,name,price,image);
    }

    @PostMapping("/add")
    public void addProduct(@RequestParam("name") String name,
                           @RequestParam("price") Integer price,
                           @RequestParam(value = "image",required = false) MultipartFile image) {
        productService.addProduct(name,price,image);
    }

}
