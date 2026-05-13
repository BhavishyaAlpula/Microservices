package com.example.product_service.service;

import com.example.product_service.dto.ProductsDto;
import com.example.product_service.entity.Products;
import com.example.product_service.exception.ProductsNotFoundException;
import com.example.product_service.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductsServiceImpl implements ProductsService {

    private final ProductRepository productRepository;

    public ProductsServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Products saveProduct(ProductsDto productsDto) {
        Products product=new Products();
        product.setName(productsDto.getName());
        product.setDescription(productsDto.getDescription());
        product.setPrice(productsDto.getPrice());
        return productRepository.save(product);
    }

    @Override
    public Products getProduct(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductsNotFoundException("Product Not Found"));
    }

    @Override
    public List<Products> getAllProducts() {

        if(productRepository.findAll().isEmpty()){
            throw new ProductsNotFoundException("Products Not Present");
        }
        return productRepository.findAll();
    }

    @Override
    public Products updateProduct(Long id, ProductsDto productsDto) {
        Products products = getProduct(id);

        if(productsDto.getName()!=null) {
            products.setName(productsDto.getName());
        }
        if(productsDto.getDescription()!=null) {
            products.setDescription(productsDto.getDescription());
        }
        if(productsDto.getPrice()!=null) {
            products.setPrice(productsDto.getPrice());
        }

        return productRepository.save(products);
    }

    @Override
    public String deleteProduct(Long id) {
        Products product = getProduct(id);
        if(product != null) {
            productRepository.deleteById(product.getId());

            return "Product Deleted Successfully";
        }
        return null;
    }
}
