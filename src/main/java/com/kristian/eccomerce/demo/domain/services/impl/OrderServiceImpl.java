package com.kristian.eccomerce.demo.domain.services.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.kristian.eccomerce.demo.domain.entities.Order;
import com.kristian.eccomerce.demo.domain.entities.OrderItem;
import com.kristian.eccomerce.demo.domain.entities.Product;
import com.kristian.eccomerce.demo.domain.entities.User;
import com.kristian.eccomerce.demo.domain.services.OrderService;
import com.kristian.eccomerce.demo.dtos.OrderDto;
import com.kristian.eccomerce.demo.dtos.OrderItemDto;
import com.kristian.eccomerce.demo.dtos.OrderResponseDto;
import com.kristian.eccomerce.demo.exception.InsufficientStockException;
import com.kristian.eccomerce.demo.exception.OrderNotFoundException;
import com.kristian.eccomerce.demo.exception.ProductsNotExistException;
import com.kristian.eccomerce.demo.exception.UserNotFoundException;
import com.kristian.eccomerce.demo.mapper.OrderMapper;
import com.kristian.eccomerce.demo.repository.OrderRepository;
import com.kristian.eccomerce.demo.repository.ProductRepository;
import com.kristian.eccomerce.demo.repository.UsersRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl  implements  OrderService{

    private final UsersRepository usersRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    @Override
    @Transactional
    public OrderResponseDto createOrder(OrderDto orderDto){
        User user = usersRepository.findById(orderDto.id()).orElseThrow(UserNotFoundException::new);
        Map<Long, Integer> itemsIdWithQuantity = normalizeItems(orderDto.items());
        Map<Long, Product> products = findProductsAndConvertToMap(itemsIdWithQuantity);
        productsExist(itemsIdWithQuantity, products);
        validateStock(itemsIdWithQuantity, products);
        updateStock(itemsIdWithQuantity, products);
        Order order = calculateTotalAndCreateItems(itemsIdWithQuantity, products, user);
        orderRepository.save(order);
        return OrderMapper.orderToDto(order);

    }

    //metodo para normalizar items sumar cantidades si los ids vienen repetidos
    private Map<Long, Integer> normalizeItems(List<OrderItemDto> items){
        Map<Long, Integer> result = new HashMap<>();
        for(OrderItemDto item : items){
            result.merge(item.id(), item.quantity(),  (oldVal, newVal) -> oldVal + newVal);
        }
        return result;
    }

    //metodo que transforma los ids en un set busca los productos los trae y los vuelve un map para trabajar
    private Map<Long, Product> findProductsAndConvertToMap(Map<Long, Integer> items){
        Set<Long> idsProducts = items.keySet();
        List<Product> listProducts = productRepository.findAllById(idsProducts);
        return listProducts.stream().collect(Collectors.toMap(Product::getId, p -> p));
    }

    //metodo que valida que los productos existan
    private void productsExist(Map<Long, Integer> productsSearch, Map<Long, Product> productsInBd){
        Set<Long> idsInBd = productsInBd.keySet();
        Set<Long> idsRequest = productsSearch.keySet();
        Set<Long> idsMissing = idsRequest.stream().
                                        filter(id -> !idsInBd.contains(id))
                                        .collect(Collectors.toSet());
        if(!idsMissing.isEmpty()){
            throw new ProductsNotExistException(idsMissing);
        }
    }

    //metodo que valida stock de los productos buscados
    private void validateStock(Map<Long, Integer> idProductAndQuantity, Map<Long, Product> products){
        for (Map.Entry<Long, Integer> entry : idProductAndQuantity.entrySet()) {
            Long idProduct = entry.getKey();
            Integer quantity = entry.getValue();
            Product product = products.get(idProduct);
            if(product.getStock() < quantity ){
                throw new InsufficientStockException(idProduct);
            }
        }
    }
    
    //metodo que actualiza el stock
    private void updateStock(Map<Long,Integer> idsProductsAndQuantity, Map<Long, Product> products){
        for (Map.Entry<Long, Integer> entry : idsProductsAndQuantity.entrySet()) {
            Long idProduct = entry.getKey();
            Integer quantity = entry.getValue();
            Product product = products.get(idProduct);
            product.decreaseStock(quantity);
        }
    }

    private Order calculateTotalAndCreateItems(Map<Long,Integer> idsProductsAndQuantity, Map<Long, Product> products, User user){
        Order order = new Order();
        List<OrderItem> items = new ArrayList<>();
        BigDecimal totalOrder = BigDecimal.ZERO;
         for (Map.Entry<Long, Integer> entry : idsProductsAndQuantity.entrySet()) {
            Long idProduct = entry.getKey();
            Integer quantity = entry.getValue();
            Product product = products.get(idProduct);
            BigDecimal price = product.getPrice();
            BigDecimal totalQuantity = BigDecimal.valueOf(quantity);
            BigDecimal subTotal = price.multiply(totalQuantity);
            totalOrder = totalOrder.add(subTotal);
            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(product);
            orderItem.setPrice(price);
            orderItem.setQuantity(quantity);
            orderItem.setOrder(order);
            items.add(orderItem);
        }

        order.setItems(items);
        order.setTotal(totalOrder);
        order.setUser(user);
        return order;
    }

    @Override
    @Transactional
    public OrderResponseDto findOrderById(Long id) {
        return OrderMapper.orderToDto(orderRepository.findById(id).orElseThrow(OrderNotFoundException::new));
    }
}
