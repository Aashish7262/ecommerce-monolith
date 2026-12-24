package ecom_application.Controllers;

import ecom_application.Service.CardService;
import ecom_application.dto.CartItemRequest;
import ecom_application.dto.CartItemResponse;
import ecom_application.model.CartItem;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CardController {
    private final CardService cartService;
    @PostMapping
    public ResponseEntity<String> addTocart(@RequestHeader("X-User-ID") String UserId, @RequestBody CartItemRequest request){

        if(!cartService.addTocart(UserId,request)){
            return ResponseEntity.badRequest().body("Product is out of stock or Product not found or user not found");
        }
         return  ResponseEntity.status(HttpStatus.CREATED).build();
    }
    @DeleteMapping("/items/{product_id}")
    public ResponseEntity<Void> removeFromcart(
            @RequestHeader("X-User-ID") String userId,
            @PathVariable("product_id") Long productId) {

        Boolean deleted = cartService.deleteItemFromcart(userId, productId);

        return deleted ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<CartItem>> getCart(@RequestHeader("X-User-ID") String userId){
        return ResponseEntity.ok(cartService.getCart(userId));
    }
}
