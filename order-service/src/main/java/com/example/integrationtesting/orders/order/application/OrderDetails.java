package com.example.integrationtesting.orders.order.application;

import com.example.integrationtesting.orders.order.domain.Order;

public record OrderDetails(Order order, UserSummary user) {
}
