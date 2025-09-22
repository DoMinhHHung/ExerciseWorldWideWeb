package iuh.fit.se.tuan4.Bai2.controllers;

import iuh.fit.se.tuan4.Bai2.dao.ProductDAO;
import iuh.fit.se.tuan4.Bai2.dao.impl.ProductDAOImpl;
import iuh.fit.se.tuan4.Bai2.entities.Product;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import javax.sql.DataSource;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "productController", urlPatterns = "/products")
public class ProductController extends HttpServlet {
    @Resource(name = "jdbc/shopping")
    private DataSource dataSource;
    private ProductDAO productDAO;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        this.productDAO = new ProductDAOImpl(this.dataSource);
        createProduct();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("products", productDAO.findAll());
        req.getRequestDispatcher("/views/bai2/product/product.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doGet(req, resp);
    }

    public void createProduct(){
        List<Product> products = List.of(
                new Product("Nokia Lumia", 99000.0),
                new Product("BlackBerry Lumia", 48000),
                new Product("HTC Lumia", 52000),
                new Product("Samsung Lumia", 83000),
                new Product("iPhone Lumia", 71000),
                new Product("Sony Lumia", 120000)
        );
        products.forEach(productDAO::addProduct);
    }
}
