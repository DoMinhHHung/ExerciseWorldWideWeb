package iuh.fit.se.tuan4.Bai2.dao;

import iuh.fit.se.tuan4.Bai2.entities.Product;

import java.util.List;

public interface ProductDAO {
    public List<Product> findAll();
    public Product getById(int id);
    public void addProduct(Product p);
}
