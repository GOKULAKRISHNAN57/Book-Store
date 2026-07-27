package BookStoreApplication.Category.Repository;

import BookStoreApplication.Category.Entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    public Boolean existsByNameIgnoreCase(String name);

    public Category findByName(String name);

}
