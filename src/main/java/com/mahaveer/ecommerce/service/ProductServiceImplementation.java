package com.mahaveer.ecommerce.service;

import com.mahaveer.ecommerce.exception.ProductException;
import com.mahaveer.ecommerce.model.Category;
import com.mahaveer.ecommerce.model.Product;
import com.mahaveer.ecommerce.model.User;
import com.mahaveer.ecommerce.repository.CategoryRepository;
import com.mahaveer.ecommerce.repository.ProductRepository;
import com.mahaveer.ecommerce.request.CreateProductRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductServiceImplementation implements ProductService{

    private ProductRepository productRepository;
    private UserService userService;
    private CategoryRepository categoryRepository;

    public ProductServiceImplementation(ProductRepository productRepository, UserService userService, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.userService = userService;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Product createProduct(CreateProductRequest request) {
        Category topLevel=categoryRepository.findByName(request.getTopLevelCategory());

        if (topLevel==null){
            Category topLevelCategory=new Category();
            topLevelCategory.setName(request.getTopLevelCategory());
            topLevelCategory.setLevel(1);

            topLevel=categoryRepository.save(topLevelCategory);
        }

        Category secondLevel=categoryRepository.findByNameAndParant(request.getSecondLavelCategory(),topLevel.getName());
        if (secondLevel==null){

            Category secondLevelCategory=new Category();
            secondLevelCategory.setName(request.getSecondLavelCategory());
            secondLevelCategory.setParentCategory(topLevel);
            secondLevelCategory.setLevel(2);

            secondLevel=categoryRepository.save(secondLevelCategory);
        }
        Category thirdLevel=categoryRepository.findByNameAndParant(request.getThirdLavelCategory(),secondLevel.getName());
        if (thirdLevel==null){

            Category thirdLavelCategory=new Category();
            thirdLavelCategory.setName(request.getThirdLavelCategory());
            thirdLavelCategory.setParentCategory(secondLevel);
            thirdLavelCategory.setLevel(3);

            thirdLevel=categoryRepository.save(thirdLavelCategory);
        }

        Product product=new Product();
        product.setTitle(request.getTitle());
        product.setColor(request.getColor());
        product.setDescription(request.getDescription());
        product.setDiscountedPrice(request.getDiscountedPrice());
        product.setDiscountPercent(request.getDiscountedPercent());
        product.setImageUrl(request.getImageUrl());
        product.setBrand(request.getBrand());
        product.setPrice(request.getPrice());
        product.setSizes(product.getSizes());
        product.setQuantity(request.getQuantity());
        product.setCategory(thirdLevel);
        product.setCreateAt(LocalDateTime.now());

        Product savedProduct=productRepository.save(product);

        System.out.println("product - "+product);
        return savedProduct;
    }

    @Override
    public String deleteProduct(Long productId) throws ProductException {
        Product product=findProductById(productId);

        product.getSizes().clear();
        productRepository.delete(product);
        return "Product deleted Successfully...!!!";
    }

    @Override
    public Product updateProduct(Long productId, Product request) throws ProductException {

        Product product=findProductById(productId);

        if(request.getQuantity()!=0){
            product.setQuantity(request.getQuantity());
        }
        return productRepository.save(product);
    }

    @Override
    public Product findProductById(Long id) throws ProductException {
        Optional<Product> opt=productRepository.findById(id);

        if (opt.isPresent()){
            return opt.get();
        }
        throw new ProductException("Product not found with id"+id);
    }

    @Override
    public List<Product> findProductByCategory(String category) {
        return List.of();
    }

    @Override
    public Page<Product> getAllProduct(String category, List<String> colors, List<String> sizes, Integer minPrice, Integer maxPrice, Integer minDiscount, String sort, String stock, Integer pageNumber, Integer pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);

        List<Product> products =
                productRepository.filterProducts(category, minPrice, maxPrice, minDiscount, sort);


        if (colors != null && !colors.isEmpty()) {
            products = products.stream()
                    .filter(p -> colors.stream()
                            .anyMatch(c -> c.equalsIgnoreCase(p.getColor())))
                    .collect(Collectors.toList());
        }

        return null;
    }
}
