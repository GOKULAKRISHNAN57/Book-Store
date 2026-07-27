package BookStoreApplication.Product.Controller;

import BookStoreApplication.Product.DTO.ProductRequest;
import BookStoreApplication.Product.DTO.ProductResponse;
import BookStoreApplication.Product.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/bookstore/api/products")
@CrossOrigin
public class ProductController {

    private final ProductService productService;

    @GetMapping()
    public ResponseEntity<List<ProductResponse>> getAllProducts(){

        return ResponseEntity.ok(productService.getAllProducts());

    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable("id") Long id) {

        return ResponseEntity.ok(productService.getProductById(id));

    }


    @GetMapping("/product")
    public ResponseEntity<List<ProductResponse>> getProductByName(@RequestParam String name){
        return ResponseEntity.ok(productService.getProductByName(name));
    }


    @PostMapping
    public ResponseEntity<ProductResponse> addProduct(@RequestBody @Valid ProductRequest productRequest){

        return new ResponseEntity<>(productService.addProduct(productRequest), HttpStatus.CREATED);

    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(@PathVariable("id") Long id, @RequestBody @Valid ProductRequest productRequest){

        return new ResponseEntity<>(productService.updateProduct(id, productRequest),HttpStatus.OK);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProductById(@PathVariable("id") Long id) {

        productService.deleteProductById(id);
        return ResponseEntity.noContent().build();

    }


}
