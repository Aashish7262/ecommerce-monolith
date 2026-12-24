package ecom_application.Repository;

import ecom_application.model.CartItem;
import ecom_application.model.Product;
import ecom_application.model.User;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

import java.awt.*;
import java.util.function.Consumer;

@Repository
public interface CartitemRespositoty extends JpaRepository<CartItem,Long> {


    CartItem findByUserAndProduct(User user, Product product);
    @Transactional
    void deleteByUserAndProduct(User user, Product product);

     List<CartItem> findByUser(User user);


    void deleteByUser(User user);
}
