package ecom_application.Service;


import ecom_application.Repository.CartitemRespositoty;
import ecom_application.Repository.ProductRepository;
import ecom_application.Repository.UserRepository;
import ecom_application.dto.CartItemRequest;
import ecom_application.model.Product;
import ecom_application.model.User;
import ecom_application.model.CartItem;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CardService {
    private final ProductRepository productRepository;
    private final CartitemRespositoty cartitemRespositoty;
    private final UserRepository userRepository;
    public Boolean addTocart(String userId, CartItemRequest request){
         Optional<Product> productOpt = productRepository.findById(request.getProductId());
         if(productOpt.isEmpty()){
             return false;
         }

         Product product = productOpt.get();
         if(product.getStockQuantity()<request.getQuantity()){
             return false;
         }
         Optional<User> userOp = userRepository.findById(Long.valueOf(userId));
         if(userOp.isEmpty()) return false;
         User user = userOp.get();
         CartItem existingCartItem = cartitemRespositoty.findByUserAndProduct(user,product);
         if(existingCartItem!=null){
//             update the quantity
               existingCartItem.setQuantity(existingCartItem.getQuantity()+request.getQuantity());
             existingCartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(existingCartItem.getQuantity())));
             cartitemRespositoty.save(existingCartItem);
         }
         else{
             CartItem cartItem = new CartItem();
             cartItem.setUser(user);
             cartItem.setProduct(product);
             cartItem.setQuantity(request.getQuantity());
             cartItem.setPrice(
                     product.getPrice().multiply(
                             BigDecimal.valueOf(request.getQuantity())
                     )
             );
             cartitemRespositoty.save(cartItem);

         }
         return true;
    }

    @Transactional
    public Boolean deleteItemFromcart(String userId, Long productId) {

        Optional<Product> productOpt = productRepository.findById(productId);

        if (productOpt.isEmpty()) {
            return false;
        }

        Optional<User> userOp = userRepository.findById(Long.valueOf(userId));

        if (userOp.isEmpty()) {
            return false;
        }

        return userOp.flatMap(user -> productOpt.map(product -> {
            cartitemRespositoty.deleteByUserAndProduct(user, product);
            return true;
        })).orElse(false);
    }

    public List<CartItem> getCart(String userId) {
        return userRepository.findById(Long.valueOf(userId)).map(
                cartitemRespositoty::findByUser
        ).orElseGet(List::of);
    }
    @Transactional
    public void clearcart(String userId) {
        userRepository.findById(Long.valueOf(userId)).ifPresent(
                cartitemRespositoty::deleteByUser
        );
    }
}
