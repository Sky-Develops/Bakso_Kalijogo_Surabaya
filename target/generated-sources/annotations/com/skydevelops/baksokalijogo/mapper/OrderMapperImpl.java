package com.skydevelops.baksokalijogo.mapper;

import com.skydevelops.baksokalijogo.dto.request.order.OrderCreateRequest;
import com.skydevelops.baksokalijogo.dto.request.order.OrderItemCreateRequest;
import com.skydevelops.baksokalijogo.dto.response.order.OrderItemResponse;
import com.skydevelops.baksokalijogo.dto.response.order.OrderResponse;
import com.skydevelops.baksokalijogo.dto.response.payment.PaymentResponse;
import com.skydevelops.baksokalijogo.entity.Order;
import com.skydevelops.baksokalijogo.entity.OrderItem;
import com.skydevelops.baksokalijogo.entity.Payment;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-09T10:43:53+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 23.0.1 (Oracle Corporation)"
)
@Component
public class OrderMapperImpl implements OrderMapper {

    @Autowired
    private TableMapper tableMapper;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private ProductMapper productMapper;
    @Autowired
    private PaymentMapper paymentMapper;

    @Override
    public Order toEntity(OrderCreateRequest request) {
        if ( request == null ) {
            return null;
        }

        Order.OrderBuilder<?, ?> order = Order.builder();

        order.type( request.getType() );

        return order.build();
    }

    @Override
    public OrderItem toEntity(OrderItemCreateRequest request) {
        if ( request == null ) {
            return null;
        }

        OrderItem.OrderItemBuilder<?, ?> orderItem = OrderItem.builder();

        orderItem.quantity( request.getQuantity() );
        orderItem.notes( request.getNotes() );

        return orderItem.build();
    }

    @Override
    public OrderResponse toResponse(Order order) {
        if ( order == null ) {
            return null;
        }

        OrderResponse.OrderResponseBuilder orderResponse = OrderResponse.builder();

        orderResponse.id( order.getId() );
        orderResponse.orderNumber( order.getOrderNumber() );
        orderResponse.status( order.getStatus() );
        orderResponse.type( order.getType() );
        orderResponse.subtotal( order.getSubtotal() );
        orderResponse.discountAmount( order.getDiscountAmount() );
        orderResponse.taxAmount( order.getTaxAmount() );
        orderResponse.serviceCharge( order.getServiceCharge() );
        orderResponse.grandTotal( order.getGrandTotal() );
        orderResponse.restaurantTable( tableMapper.toResponse( order.getRestaurantTable() ) );
        orderResponse.user( userMapper.toResponse( order.getUser() ) );
        orderResponse.orderItems( orderItemListToOrderItemResponseList( order.getOrderItems() ) );
        orderResponse.payments( paymentListToPaymentResponseList( order.getPayments() ) );
        orderResponse.createdAt( order.getCreatedAt() );
        orderResponse.updatedAt( order.getUpdatedAt() );

        return orderResponse.build();
    }

    @Override
    public OrderItemResponse toResponse(OrderItem orderItem) {
        if ( orderItem == null ) {
            return null;
        }

        OrderItemResponse.OrderItemResponseBuilder orderItemResponse = OrderItemResponse.builder();

        orderItemResponse.id( orderItem.getId() );
        orderItemResponse.product( productMapper.toResponse( orderItem.getProduct() ) );
        orderItemResponse.quantity( orderItem.getQuantity() );
        orderItemResponse.price( orderItem.getPrice() );
        orderItemResponse.notes( orderItem.getNotes() );
        orderItemResponse.createdAt( orderItem.getCreatedAt() );
        orderItemResponse.updatedAt( orderItem.getUpdatedAt() );

        return orderItemResponse.build();
    }

    protected List<OrderItemResponse> orderItemListToOrderItemResponseList(List<OrderItem> list) {
        if ( list == null ) {
            return null;
        }

        List<OrderItemResponse> list1 = new ArrayList<OrderItemResponse>( list.size() );
        for ( OrderItem orderItem : list ) {
            list1.add( toResponse( orderItem ) );
        }

        return list1;
    }

    protected List<PaymentResponse> paymentListToPaymentResponseList(List<Payment> list) {
        if ( list == null ) {
            return null;
        }

        List<PaymentResponse> list1 = new ArrayList<PaymentResponse>( list.size() );
        for ( Payment payment : list ) {
            list1.add( paymentMapper.toResponse( payment ) );
        }

        return list1;
    }
}
