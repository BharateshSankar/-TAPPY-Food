package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.orderItemDAO;
import com.tap.model.OrderItem;
import com.tap.utility.DBconnection;

public class orderItemDAOImpl implements orderItemDAO {

    String INSERT_QUERY = "INSERT INTO orderItem "
            + "(orderId, menuItemId, quantity, price) "
            + "VALUES (?, ?, ?, ?)";

    String GET_QUERY = "SELECT * FROM orderItem WHERE orderItemId=?";

    @Override
    public void addOrderItem(OrderItem orderItem) {

        Connection connection = DBconnection.getConnection();

        try {

            PreparedStatement psmt = connection.prepareStatement(INSERT_QUERY);

            psmt.setInt(1, orderItem.getOrderId());
            psmt.setInt(2, orderItem.getMenuItemId());
            psmt.setInt(3, orderItem.getQuantity());
            psmt.setDouble(4, orderItem.getPrice());

            int i = psmt.executeUpdate();

            System.out.println(i);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public OrderItem getOrderItem(int orderItemId) {

        OrderItem orderItem = null;

        Connection connection = DBconnection.getConnection();

        try {

            PreparedStatement psmt = connection.prepareStatement(GET_QUERY);

            psmt.setInt(1, orderItemId);

            ResultSet rs = psmt.executeQuery();

            if (rs.next()) {

                int id = rs.getInt("orderItemId");
                int orderId = rs.getInt("orderId");
                int menuItemId = rs.getInt("menuItemId");
                int quantity = rs.getInt("quantity");
                double price = rs.getDouble("price");

                orderItem = new OrderItem(
                        id,
                        orderId,
                        menuItemId,
                        quantity,
                        price);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orderItem;
    }

    @Override
    public List<OrderItem> getAllOrderItems() {

        String GET_ALL_ORDER_ITEM = "SELECT * FROM orderItem";

        ArrayList<OrderItem> list = new ArrayList<OrderItem>();

        Connection connection = DBconnection.getConnection();

        try {

            Statement stmt = connection.createStatement();

            ResultSet rs = stmt.executeQuery(GET_ALL_ORDER_ITEM);

            while (rs.next()) {

                int id = rs.getInt("orderItemId");
                int orderId = rs.getInt("orderId");
                int menuItemId = rs.getInt("menuItemId");
                int quantity = rs.getInt("quantity");
                double price = rs.getDouble("price");

                OrderItem orderItem = new OrderItem(
                        id,
                        orderId,
                        menuItemId,
                        quantity,
                        price);

                list.add(orderItem);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public List<OrderItem> getOrderItemsByOrder(int orderId) {

        String GET_BY_ORDER = "SELECT * FROM orderItem WHERE orderId=?";

        ArrayList<OrderItem> list = new ArrayList<OrderItem>();

        Connection connection = DBconnection.getConnection();

        try {

            PreparedStatement psmt = connection.prepareStatement(GET_BY_ORDER);

            psmt.setInt(1, orderId);

            ResultSet rs = psmt.executeQuery();

            while (rs.next()) {

                int id = rs.getInt("orderItemId");
                int oId = rs.getInt("orderId");
                int menuItemId = rs.getInt("menuItemId");
                int quantity = rs.getInt("quantity");
                double price = rs.getDouble("price");

                OrderItem orderItem = new OrderItem(
                        id,
                        oId,
                        menuItemId,
                        quantity,
                        price);

                list.add(orderItem);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public void updateOrderItem(OrderItem orderItem) {

        String UPDATE_QUERY = "UPDATE orderItem SET "
                + "orderId=?, menuItemId=?, quantity=?, price=? "
                + "WHERE orderItemId=?";

        Connection connection = DBconnection.getConnection();

        try {

            PreparedStatement psmt = connection.prepareStatement(UPDATE_QUERY);

            psmt.setInt(1, orderItem.getOrderId());
            psmt.setInt(2, orderItem.getMenuItemId());
            psmt.setInt(3, orderItem.getQuantity());
            psmt.setDouble(4, orderItem.getPrice());
            psmt.setInt(5, orderItem.getOrderItemId());

            int i = psmt.executeUpdate();

            System.out.println(i);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteOrderItem(int orderItemId) {

        String DELETE_QUERY = "DELETE FROM orderItem WHERE orderItemId=?";

        Connection connection = DBconnection.getConnection();

        try {

            PreparedStatement psmt = connection.prepareStatement(DELETE_QUERY);

            psmt.setInt(1, orderItemId);

            int i = psmt.executeUpdate();

            System.out.println(i);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}