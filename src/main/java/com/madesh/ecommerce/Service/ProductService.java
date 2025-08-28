package com.madesh.ecommerce.Service;

import com.madesh.ecommerce.dto.ProductDTO;
import com.madesh.ecommerce.dto.ProductResponse;
import com.madesh.ecommerce.model.Category;
import com.madesh.ecommerce.model.Product;

public interface ProductService {
    ProductDTO addProduct(Product product, Long categoryId);

    ProductResponse getAllProducts();

    ProductResponse searchByCategory(Long categoryId);
}
