package com.medical.clinic_inventory.controllers;

import com.medical.clinic_inventory.models.Product;
import com.medical.clinic_inventory.services.ProductService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.net.http.HttpResponse;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;
    private static final Logger LOGGER = LogManager.getLogger(ProductController.class);

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @GetMapping("/inventory")
    public Mono<Product> getProductInventory(@RequestParam("product") Product product){
        Product productInventory = productService.getProductInventory(product);
        return Mono.just(productInventory);
    }

    @GetMapping("/inventory/all")
    public Mono<List<Product>> getProductsInventory(){
        LOGGER.info("A request was received to get all product inventory.");
        List<Product> productsInventory = productService.getProductsInventory();
        return Mono.just(productsInventory);
    }

    @PostMapping("/inventory")
    public Mono<Product> addProductIntoInventory(@RequestBody Product product){
        LOGGER.info("A request was received to add product: {}", product);
        Product newPorduct = productService.insertNewProductIntoInventory(product);
        return Mono.just(newPorduct);
    }

    @DeleteMapping("/inventory")
    public Mono<Product> deleteProductsInventory(@RequestBody Product product){
        LOGGER.info("A request was received to delete product: {}", product);
        Product productDeleted = productService.deleteProductFromInventory(product);
        return Mono.just(productDeleted);
    }

    @PutMapping("/inventory")
    public Mono<Product> updateProductInventory(@RequestBody Product product){
        Product productUpdated = productService.updateProductInventory(product);
        return Mono.just(productUpdated);
    }
}
