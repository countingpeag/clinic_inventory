package com.medical.clinic_inventory.serviceTests;

import com.medical.clinic_inventory.models.Product;
import com.medical.clinic_inventory.repositories.ProductRepository;
import com.medical.clinic_inventory.services.ProductService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    public void getProductByNameTest() {
        Product product = new Product();
        product.setName("Shampoo");
        product.setQuantity(2);
        product.setDescription("Product to wash your hair.");

        given(productRepository.findByName(product.getName())).willReturn(Optional.of(product));

        Product currentProduct = productService.getProductInventoryByName(product.getName());

        assertNotNull(currentProduct);
        assertEquals(currentProduct, product);
    }

    @Test
    public void getProductByNameNotExistTest() {
        Product product = new Product();
        product.setName("Shampoo");
        product.setQuantity(2);
        product.setDescription("Product to wash your hair.");

        given(productRepository.findByName(product.getName())).willReturn(Optional.ofNullable(null));
        assertThrows(RuntimeException.class, () -> productService.getProductInventoryByName(product.getName()));
    }

    @Test
    public void insertNewProductIntoInventoryTest() {
        Product product = new Product();
        product.setName("Shampoo");
        product.setQuantity(2);
        product.setDescription("Product to wash your hair.");

        given(productRepository.findByName(product.getName())).willReturn(Optional.ofNullable(null));
        given(productRepository.save(product)).willReturn(product);

        Product productInserted = productService.insertNewProductIntoInventory(product);

        assertNotNull(productInserted);
        assertEquals(productInserted, product);
    }

    @Test
    public void insertExistedProductIntoInventoryTest() {
        Product product = new Product();
        product.setName("Shampoo");
        product.setQuantity(2);
        product.setDescription("Product to wash your hair.");

        given(productRepository.findByName(product.getName())).willReturn(Optional.of(product));

        assertThrows(RuntimeException.class, () -> productService.insertNewProductIntoInventory(product));
    }

    @Test
    public void updateProductInventoryTest() {
        Product product = new Product();
        product.setName("Shampoo");
        product.setQuantity(2);
        product.setDescription("Product to wash your hair.");

        given(productRepository.findByName(product.getName())).willReturn(Optional.of(product));
        given(productRepository.save(product)).willReturn(product);

        Product productDeleted = productService.updateProductInventory(product);

        assertNotNull(productDeleted);
        assertEquals(productDeleted, product);
    }

    @Test
    public void updateProductInventoryNotFoundTest(){
        Product product = new Product();
        product.setName("Shampoo");
        product.setQuantity(2);
        product.setDescription("Product to wash your hair.");

        given(productRepository.findByName(product.getName())).willReturn(Optional.ofNullable(null));

        assertThrows(RuntimeException.class, () -> productService.updateProductInventory(product));
    }

    @Test
    public void deleteProductFromInventoryTest(){
        Product product = new Product();
        product.setName("Shampoo");
        product.setQuantity(2);
        product.setDescription("Product to wash your hair.");

        given(productRepository.findById(product.getId())).willReturn(Optional.of(product));

        Product productDeleted = productService.deleteProductFromInventory(product);

        assertNotNull(productDeleted);
        assertEquals(productDeleted, product);
    }

    @Test
    public void deleteProductFromInventoryNotFoundTest(){
        Product product = new Product();
        product.setName("Shampoo");
        product.setQuantity(2);
        product.setDescription("Product to wash your hair.");

        given(productRepository.findById(product.getId())).willReturn(Optional.ofNullable(null));

        assertThrows(RuntimeException.class, () -> productService.deleteProductFromInventory(product));
    }
}
