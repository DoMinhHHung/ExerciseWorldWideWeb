package iuh.fit.se.tuan4.Bai2.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemCart {
    private Product product;
    private int quantity;
}
