package BookStoreApplication.Product.Service;

import BookStoreApplication.Category.Entity.Category;
import BookStoreApplication.Category.Repository.CategoryRepository;
import BookStoreApplication.Product.DTO.ProductRequest;
import BookStoreApplication.Product.DTO.ProductResponse;
import BookStoreApplication.Product.Entity.Product;
import BookStoreApplication.Product.Repository.ProductRepository;
import Exceptions.CategoryException.CategoryDoesNotExists;
import Exceptions.ProductException.ProductNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ProductService implements ProductServiceInterface{

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<ProductResponse> getAllProducts(){

        log.info("Getting all products");

        return productRepository.findAll().stream().map((product -> {
            ProductResponse productResponse = modelMapper.map(product, ProductResponse.class);
            productResponse.setCategoryName(product.getCategory().getName());
            return productResponse;
        })).toList();

    }

    @Override
    public ProductResponse getProductById(Long id) {

        Optional<Product> byId = productRepository.findById(id);

        if(byId.isPresent()){
            ProductResponse productResponse = modelMapper.map(byId.get(), ProductResponse.class);
            Product product = byId.get();
            String categoryName = product.getCategory().getName();
            productResponse.setCategoryName(categoryName);

            return productResponse;
        }
        else{
            throw new ProductNotFoundException(String.valueOf(id));
        }

    }

    @Override
    public List<ProductResponse> getProductByName(String name){
        List<Product> productsList = productRepository.findAllByName(name);
        return productsList.stream().map((product -> {
            ProductResponse productResponse = modelMapper.map(product, ProductResponse.class);
            productResponse.setCategoryName(product.getCategory().getName());
            return productResponse;
        })).toList();
    }

    @Override
    public ProductResponse addProduct(ProductRequest productRequest){

        Category category = categoryRepository.findById(productRequest.getCategoryId()).orElseThrow(() -> new CategoryDoesNotExists(String.valueOf(productRequest.getCategoryId())));

        Product product = modelMapper.map(productRequest, Product.class);
        product.setCategory(category);
        Product savedProduct = productRepository.save(product);

        log.info("Added product: {}", productRequest.getName());

        ProductResponse productResponse = modelMapper.map(savedProduct, ProductResponse.class);

        productResponse.setCategoryName(category.getName());

        return productResponse;
    }

    @Override
    public ProductResponse updateProduct(Long id, ProductRequest productRequest){

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(String.valueOf(id)));

        modelMapper.map(productRequest, product);

        product.setCategory(categoryRepository.findById(productRequest.getCategoryId()).orElseThrow(() -> new CategoryDoesNotExists(String.valueOf(productRequest.getCategoryId()))));

        Product updatedProduct = productRepository.save(product);

        ProductResponse productResponse = modelMapper.map(updatedProduct, ProductResponse.class);
        productResponse.setCategoryName(updatedProduct.getCategory().getName());

        return productResponse;

    }

    @Override
    public void deleteProductById(Long id) {

        Optional<Product> byId = productRepository.findById(id);

        if(byId.isPresent()){
            productRepository.delete(byId.get());
            log.info("Deleted product with id: {}", id);
        }
        else{
            throw new ProductNotFoundException(String.valueOf(id));
        }

    }

}
