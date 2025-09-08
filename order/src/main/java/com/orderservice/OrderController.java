package com.order;

import java.util.List;

import com.google.inject.Inject;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Controller("/orders")
@Tag(name = "Orders", description = "Gerenciamento de pedidos")
public class OrderController {
    @Inject
    private OrderService orderService;

    @Post
    @Operation(summary = "Cria um pedido", description = "Cria um novo pedido com base no OrderRequest enviado")
    public HttpResponse<?> createOrder(@Body OrderRequest orderRequest) {
        try {
            OrderResponse orderResponse = orderService.createOrder(orderRequest);
            return HttpResponse.created(orderResponse);
        } catch (IllegalArgumentException e) {
            return HttpResponse.badRequest("error: " + e.getMessage());
        }
    }
    

    @Get
    @Operation(summary = "Lista todos os pedidos", description = "Retorna uma lista de todos os pedidos")
    public List<OrderResponse> getAllOrders() {
        return orderService.findAll();
    }
}
