package ecom_application.Service;

import ecom_application.Repository.OrderRepository;
import ecom_application.Repository.UserRepository;
import ecom_application.dto.OrderItemDTO;
import ecom_application.dto.OrderResponse;
import ecom_application.model.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final CardService cardService;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    @Transactional
   public Optional<OrderResponse> createOrder(String userId){
             List<CartItem> cartItem =   cardService.getCart(userId);
             if(cartItem.isEmpty()){
               return Optional.empty();
             }

             Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));
             if(userOpt.isEmpty()){
                 return Optional.empty();
             }
             User user = userOpt.get();

       BigDecimal totalprice = cartItem.stream().map(
               CartItem::getPrice
       ).reduce(BigDecimal.ZERO,BigDecimal::add);

       Order order = new Order();
       order.setUser(user);
       order.setStatus(OrderStatus.CONFIRMED);
       order.setTotalAmount(totalprice);
       List<OrderItem> orderItems = cartItem.stream().map(item
               -> new OrderItem(null,item.getProduct(),item.getQuantity(),item.getProduct().getPrice(),order))
               .toList();
       order.setItems(orderItems);
       Order saved = orderRepository.save(order);
       cardService.clearcart(userId);
       return Optional.of(mapToOrderResponse(saved));
   }
    private OrderResponse mapToOrderResponse(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getTotalAmount(),
                order.getStatus(),
                order.getItems().stream()
                        .map(orderItem -> new OrderItemDTO(
                                orderItem.getId(),
                                orderItem.getProduct().getId(),
                                orderItem.getQuantity(),
                                orderItem.getPrice(),
                                orderItem.getPrice().multiply(
                                        new BigDecimal(orderItem.getQuantity())
                                )
                        ))
                        .toList(),
                order.getCreatedAt()
        );
    }
}
