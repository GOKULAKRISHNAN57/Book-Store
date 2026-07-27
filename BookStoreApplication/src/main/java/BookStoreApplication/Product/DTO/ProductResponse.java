package BookStoreApplication.Product.DTO;

import BookStoreApplication.Product.Entity.Availability;
import BookStoreApplication.Product.Entity.Format;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
public class ProductResponse {

    private String id;

    private String name;

    private String author;

    private Format format;

    private String description;

    private Integer price;

    private Integer deliveryCharge;

    private Availability availability;

    private String soldBy;

    private String imageUrl;

    private String categoryName;

}
