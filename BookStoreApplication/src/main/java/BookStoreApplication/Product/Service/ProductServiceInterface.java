package BookStoreApplication.Product.Service;

import BookStoreApplication.Product.DTO.ProductRequest;
import BookStoreApplication.Product.DTO.ProductResponse;

import java.util.List;

public interface ProductServiceInterface {

    List<ProductResponse> getAllProducts();

    ProductResponse getProductById(Long id);

    ProductResponse updateProduct(Long id, ProductRequest productRequest);

    ProductResponse addProduct(ProductRequest productRequest);

    List<ProductResponse> getProductByName(String name);

    void deleteProductById(Long id);

}
