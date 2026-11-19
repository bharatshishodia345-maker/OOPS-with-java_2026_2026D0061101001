package com.example.ordermanagement.repository;

import com.example.ordermanagement.model.Order;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class OrderRepository {
    private final JdbcTemplate jdbcTemplate;

    public OrderRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Order> rowMapper = (rs, rowNum) -> new Order(
            rs.getInt("order_id"),
            rs.getString("customer_name"),
            rs.getString("product_name"),
            rs.getInt("quantity"),
            rs.getDouble("unit_price"),
            rs.getString("status")
    );

    public List<Order> findAll() {
        return jdbcTemplate.query("SELECT * FROM Orders ORDER BY order_id", rowMapper);
    }

    public Optional<Order> findById(int id) {
        try {
            return Optional.ofNullable(jdbcTemplate.queryForObject(
                    "SELECT * FROM Orders WHERE order_id = ?", rowMapper, id));
        } catch (EmptyResultDataAccessException ex) {
            return Optional.empty();
        }
    }

    public int insert(Order order) {
        return jdbcTemplate.update(
                "INSERT INTO Orders (order_id, customer_name, product_name, quantity, unit_price, status) VALUES (?, ?, ?, ?, ?, ?)",
                order.getOrderId(), order.getCustomerName(), order.getProductName(),
                order.getQuantity(), order.getUnitPrice(), order.getStatus());
    }

    public int update(int id, Order order) {
        return jdbcTemplate.update(
                "UPDATE Orders SET customer_name=?, product_name=?, quantity=?, unit_price=?, status=? WHERE order_id=?",
                order.getCustomerName(), order.getProductName(), order.getQuantity(),
                order.getUnitPrice(), order.getStatus(), id);
    }

    public int delete(int id) {
        return jdbcTemplate.update("DELETE FROM Orders WHERE order_id = ?", id);
    }


    public double getTotalOrderValue() {
        Double total = jdbcTemplate.queryForObject(
                "SELECT COALESCE(SUM(quantity * unit_price), 0) FROM Orders",
                Double.class);
        return total == null ? 0.0 : total;
    }
   public List<Order> findByStatusAndQuantity(String status) {
        return jdbcTemplate.query(
                "SELECT * FROM Orders WHERE status = ? AND quantity > 2 ORDER BY unit_price DESC",
                rowMapper, status);
    }
}
