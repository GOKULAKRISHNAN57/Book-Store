package BookStoreApplication.Product.Repository;

import BookStoreApplication.Product.DTO.ProductResponse;
import BookStoreApplication.Product.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Long> {

    List<Product> findAllByName(String name);

}
