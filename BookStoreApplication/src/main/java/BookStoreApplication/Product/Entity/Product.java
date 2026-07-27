package BookStoreApplication.Product.Entity;

import BookStoreApplication.Category.Entity.Category;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Data
@RequiredArgsConstructor
@Table(name = "products")
@EntityListeners(AuditingEntityListener.class)
@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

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

    @Column(nullable = false)
    @NotBlank
    @Size(max = 255)
    private String description;

    @Column(nullable = false)
    private Integer price;

    @Column(nullable = false)
    private Integer deliveryCharge;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Availability availability;

    @NotBlank
    @Column(nullable = false)
    private String soldBy;

    @NotBlank
    @Column(nullable = false)
    private String imageUrl;

    @CreatedDate
    @Column(nullable = false)
    private LocalDateTime createdTime;

    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime lastModifiedDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

}
