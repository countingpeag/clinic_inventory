package com.medical.clinic_inventory.services;

import com.medical.clinic_inventory.CustomExceptions.ProductFoundException;
import com.medical.clinic_inventory.CustomExceptions.ProductNotFoundException;
import com.medical.clinic_inventory.models.Product;
import com.medical.clinic_inventory.repositories.ProductRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private static final Logger LOGGER = LogManager.getLogger(ProductService.class);

    @Autowired
    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    @Cacheable(value = "products")
    public List<Product> getProductsInventory(){
        LOGGER.info("Retrieving product...");
        List<Product> productList = productRepository.findAll();

        if(!productList.isEmpty()){
            return productList;
        }
        else {
            throw new ProductNotFoundException("No product inventory.");
        }
    }

    @Cacheable(value = "products")
    public Product getProductInventoryByName(String productName) {
        LOGGER.info("Retrieving product...");
        Optional<Product> product = productRepository.findByName(productName);

        return product.orElseThrow(() -> new RuntimeException("No product found. Product Name: "+productName));
    }

    @Cacheable(value = "products")
    public Product getProductInventory(Product product){
        LOGGER.info("Retrieving product...");
        Optional<Product> currentProduct = productRepository.findById(product.getId());

        return currentProduct.orElseThrow(() -> new RuntimeException("No product found. Product Name: "+product));
    }

    public Product getProductInventoryById(int productId){
        return null;
    }

    @Cacheable(value = "products")
    public Product insertNewProductIntoInventory(Product product){
        LOGGER.info("Inserting product...");
        Optional<Product> currentProduct = productRepository.findByName(product.getName());

        if(currentProduct.isPresent()){
            throw new ProductFoundException("Product already exist in the inventory.");
        }
        else
            return productRepository.save(product);
    }

    @CacheEvict(value = "products")
    public Product deleteProductFromInventory(Product product){
        LOGGER.info("Deleting product...");
        Product currentProduct = getProductInventory(product);

        if(currentProduct!=null) {
            productRepository.delete(product);
            return currentProduct;
        }
        else
        {
            throw new RuntimeException("Deletion was not completed. Product: "+product);
        }
    }

    @CachePut(value = "products")
    public Product updateProductInventory(Product product){
        LOGGER.info("Updating product...");
        Product currentProduct = getProductInventoryByName(product.getName());

        if(product.getName()!=null && !product.getName().isEmpty())
            currentProduct.setName(product.getName());
        if(product.getDescription()!=null && !product.getDescription().isEmpty())
            currentProduct.setDescription(product.getDescription());

        currentProduct.setQuantity(product.getQuantity());

        return productRepository.save(currentProduct);
    }

    public List<Product> updateProductsInventory(List<Product> products){
        return null;
    }

    @Scheduled(fixedRate = 30000)
    @CacheEvict(value = "products", allEntries = true)
    protected void cleanProductsCacheMemory(){}
}
