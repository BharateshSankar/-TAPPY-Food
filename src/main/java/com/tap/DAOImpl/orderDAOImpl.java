package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.orderDAO;
import com.tap.model.Order;
import com.tap.utility.DBconnection;

public class orderDAOImpl implements orderDAO {

    // Insert new order
    String INSERT_QUERY = "INSERT INTO orders "
            + "(userId, restaurantId, totalAmount, orderStatus, paymentMethod, deliveryAddress) "
            + "VALUES (?, ?, ?, ?, ?, ?)";

    // Get one order
    String GET_QUERY = "SELECT * FROM orders WHERE orderId=?";

    @Override
    public int addOrder(Order order) {

        Connection connection = DBconnection.getConnection();

        int orderId = 0;

        try {

            PreparedStatement psmt = connection.prepareStatement(
                    INSERT_QUERY,
                    Statement.RETURN_GENERATED_KEYS);

            psmt.setInt(1, order.getUserId());
            psmt.setInt(2, order.getRestaurantId());
            psmt.setDouble(3, order.getTotalAmount());
            psmt.setString(4, order.getOrderStatus());
            psmt.setString(5, order.getPaymentMethod());
            psmt.setString(6, order.getDeliveryAddress());

            psmt.executeUpdate();

            ResultSet res = psmt.getGeneratedKeys();

            if (res.next()) {
                orderId = res.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orderId;
    }

    @Override
    public Order getOrder(int orderId) {

        Order order = null;

        Connection connection = DBconnection.getConnection();

        try {

            PreparedStatement psmt = connection.prepareStatement(GET_QUERY);

            psmt.setInt(1, orderId);

            ResultSet rs = psmt.executeQuery();

            if (rs.next()) {

                int id = rs.getInt("orderId");
                int userId = rs.getInt("userId");
                int restaurantId = rs.getInt("restaurantId");
                double totalAmount = rs.getDouble("totalAmount");
                String orderStatus = rs.getString("orderStatus");
                String paymentMethod = rs.getString("paymentMethod");
                String deliveryAddress = rs.getString("deliveryAddress");
                Timestamp orderDate = rs.getTimestamp("orderDate");

                order = new Order(
                        id,
                        userId,
                        restaurantId,
                        totalAmount,
                        orderStatus,
                        paymentMethod,
                        deliveryAddress,
                        orderDate);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return order;
    }

    @Override
    public List<Order> getAllOrders() {

        String GET_ALL_ORDER = "SELECT * FROM orders";

        ArrayList<Order> list = new ArrayList<Order>();

        Connection connection = DBconnection.getConnection();

        try {

            Statement stmt = connection.createStatement();

            ResultSet rs = stmt.executeQuery(GET_ALL_ORDER);

            while (rs.next()) {

                int id = rs.getInt("orderId");
                int userId = rs.getInt("userId");
                int restaurantId = rs.getInt("restaurantId");
                double totalAmount = rs.getDouble("totalAmount");
                String orderStatus = rs.getString("orderStatus");
                String paymentMethod = rs.getString("paymentMethod");
                String deliveryAddress = rs.getString("deliveryAddress");
                Timestamp orderDate = rs.getTimestamp("orderDate");

                Order order = new Order(
                        id,
                        userId,
                        restaurantId,
                        totalAmount,
                        orderStatus,
                        paymentMethod,
                        deliveryAddress,
                        orderDate);

                list.add(order);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public List<Order> getOrdersByUser(int userId) {

        String GET_BY_USER = "SELECT * FROM orders WHERE userId=?";

        ArrayList<Order> list = new ArrayList<Order>();

        Connection connection = DBconnection.getConnection();

        try {

            PreparedStatement psmt = connection.prepareStatement(GET_BY_USER);

            psmt.setInt(1, userId);

            ResultSet rs = psmt.executeQuery();

            while (rs.next()) {

                int id = rs.getInt("orderId");
                int uId = rs.getInt("userId");
                int restaurantId = rs.getInt("restaurantId");
                double totalAmount = rs.getDouble("totalAmount");
                String orderStatus = rs.getString("orderStatus");
                String paymentMethod = rs.getString("paymentMethod");
                String deliveryAddress = rs.getString("deliveryAddress");
                Timestamp orderDate = rs.getTimestamp("orderDate");

                Order order = new Order(
                        id,
                        uId,
                        restaurantId,
                        totalAmount,
                        orderStatus,
                        paymentMethod,
                        deliveryAddress,
                        orderDate);

                list.add(order);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public void updateOrder(Order order) {

        String UPDATE_QUERY = "UPDATE orders SET "
                + "userId=?, restaurantId=?, totalAmount=?, "
                + "orderStatus=?, paymentMethod=?, deliveryAddress=? "
                + "WHERE orderId=?";

        Connection connection = DBconnection.getConnection();

        try {

            PreparedStatement psmt = connection.prepareStatement(UPDATE_QUERY);

            psmt.setInt(1, order.getUserId());
            psmt.setInt(2, order.getRestaurantId());
            psmt.setDouble(3, order.getTotalAmount());
            psmt.setString(4, order.getOrderStatus());
            psmt.setString(5, order.getPaymentMethod());
            psmt.setString(6, order.getDeliveryAddress());
            psmt.setInt(7, order.getOrderId());

            int i = psmt.executeUpdate();

            System.out.println(i);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteOrder(int orderId) {

        String DELETE_QUERY = "DELETE FROM orders WHERE orderId=?";

        Connection connection = DBconnection.getConnection();

        try {

            PreparedStatement psmt = connection.prepareStatement(DELETE_QUERY);

            psmt.setInt(1, orderId);

            int i = psmt.executeUpdate();

            System.out.println(i);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}