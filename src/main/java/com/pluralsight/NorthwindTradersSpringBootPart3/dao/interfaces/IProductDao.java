package com.pluralsight.NorthwindTradersSpringBootPart3.dao.interfaces;



import com.pluralsight.NorthwindTradersSpringBootPart3.models.Product;

import java.util.List;

public interface IProductDao {
    Product insert(Product product);

    List<Product> getAll();

    Product getById(int productId);

    void update(int productId, Product product);

    void delete(int productId);
}