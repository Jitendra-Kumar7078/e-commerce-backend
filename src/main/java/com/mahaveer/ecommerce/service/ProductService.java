package com.mahaveer.ecommerce.service;


import com.mahaveer.ecommerce.exception.ProductException;
import com.mahaveer.ecommerce.model.Product;
import com.mahaveer.ecommerce.request.CreateProductRequest;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {

    public Product createProduct(CreateProductRequest request);

    public String deleteProduct(Long productId) throws ProductException;

    public Product updateProduct(Long productId,Product request) throws ProductException;

    public Product findProductById(Long id) throws ProductException;

    public List<Product> findProductByCategory(String category);

    public Page<Product>getAllProduct(String category,List<String> colors,List<String>sizes,Integer minPrice,Integer maxPrice,
                                      Integer minDiscount,String sort,String stock,Integer pageNumber,Integer pageSize);
}
