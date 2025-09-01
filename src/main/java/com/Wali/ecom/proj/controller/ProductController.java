package com.Wali.ecom.proj.controller;

import com.Wali.ecom.proj.model.Product;
import com.Wali.ecom.proj.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {
    @Autowired
    private ProductService service;


    @GetMapping("/product/{id}")
    public Product getProductById(@PathVariable int id)
    {
        return service.getProductById(id);

    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProduct()
    {
        return new ResponseEntity<>(service.getAllProducts(), HttpStatus.OK);
    }
@PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile)          //we will use Requestpart not RequestBody due to image
{
    try {
        System.out.println(product);
        Product p1 = service.addProduct(product, imageFile);
        return new ResponseEntity<>(p1, HttpStatus.CREATED);
    } catch (Exception e) {
        return new ResponseEntity<>("ERROR : "+e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

@GetMapping("/product/{productId}/image")
public ResponseEntity<byte[]> getImageByProductId(@PathVariable int productId)
{
    Product product= service.getProductById(productId);
    byte[] imageFile=product.getImageData();

    return ResponseEntity.ok()
            .contentType(MediaType.valueOf(product.getImageType()))
            .body(imageFile);
}
@PutMapping("/product/{id}")
public ResponseEntity<String> updateProduct(@PathVariable int id,@RequestPart Product product, @RequestPart MultipartFile imageFile)
{
    Product product1= null;
    try {
        product1 = service.updateProduct(id,product,imageFile);
    } catch (IOException e) {
        return new ResponseEntity<>("Updation Failed",HttpStatus.BAD_REQUEST);
    }
    if(product1!=null)
     return new ResponseEntity<>("Updated Successfully",HttpStatus.OK);
    return new ResponseEntity<>("Updation Failed",HttpStatus.BAD_REQUEST);
}
@DeleteMapping("/product/{id}")
public ResponseEntity<String> deleteProduct(@PathVariable int id){
    Product p=service.getProductById(id);
    if(p!=null)
    {
        service.deleteProduct(id);
        return new ResponseEntity<>("Deletion Successfully",HttpStatus.OK);
    }

    return new ResponseEntity<>("Deletion Failed",HttpStatus.INTERNAL_SERVER_ERROR);
}
@GetMapping("/products/search")
public ResponseEntity<List<Product>> searchProduct(@RequestParam String keyword)
{
    System.out.println("searching with "+ keyword);
    List<Product> products=service.searchProduct(keyword);
    return new ResponseEntity<>(products,HttpStatus.OK);
}
}
