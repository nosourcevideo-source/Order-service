package com.order_service.Service;

import com.order_service.Dao.OrderRepository;
import com.order_service.Exception.OrderNotFoundException;
import com.order_service.Model.Order;
import com.order_service.Model.OrderDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // Save a single order
    public Order addOrder(OrderDTO orderDTO) {
        Order order = Order.builder()
                .productId(orderDTO.getProductId())
                .quantity(orderDTO.getQuantity())
                .totalPrice(orderDTO.getTotalPrice())
                .status(orderDTO.getStatus())
                .build();
        return orderRepository.save(order);
    }

    // Save multiple orders in bulk
    public List<Order> saveBulk(List<OrderDTO> orderDTOList) {
        List<Order> orders = orderDTOList.stream().map(dto ->
                Order.builder()
                        .productId(dto.getProductId())
                        .quantity(dto.getQuantity())
                        .totalPrice(dto.getTotalPrice())
                        .status(dto.getStatus())
                        .build()
        ).toList();
        return orderRepository.saveAll(orders);
    }

    // Get all orders with pagination
    public Page<Order> getAllOrders(Pageable pageable) {

        return orderRepository.findAll(pageable);
    }

    // Get single order by id
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with id: " + id));
    }

    // Update order status
    public Order updateOrderStatus(Long id, String status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with id: " + id));
        order.setStatus(status);
        return orderRepository.save(order);
    }

    // Delete order
    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}

