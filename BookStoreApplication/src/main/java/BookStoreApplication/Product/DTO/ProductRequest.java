package BookStoreApplication.Product.DTO;

import BookStoreApplication.Category.Entity.Category;
import BookStoreApplication.Product.Entity.Availability;
import BookStoreApplication.Product.Entity.Format;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductRequest {

    @Column(nullable = false)
    @NotBlank
    @Size(min = 1, max = 30)
    private String name;

    @Column(nullable = false)
    @NotBlank
    @Size(max = 30)
    private String author;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Format format;


    @NotBlank
    @Size(max = 255)
    private String description;

    @NotBlank
    private Integer price;

    @NotBlank
    private Integer deliveryCharge;

    @Enumerated(EnumType.STRING)
    @NotBlank
    private Availability availability;

    @NotBlank
    @Column(nullable = false)
    private String soldBy;

    @NotBlank
    @Column(nullable = false)
    private String imageUrl;

    @NotBlank
    private Long categoryId;

}
