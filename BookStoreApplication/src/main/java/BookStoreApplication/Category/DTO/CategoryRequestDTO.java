package BookStoreApplication.Category.DTO;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CategoryRequestDTO {

    @Column(nullable = false, unique = true)
    @Size(min = 3, max = 25)
    @NotBlank(message = "Category name cannot be blank")
    private String name;

    @Size(max = 255)
    private String description;

}
