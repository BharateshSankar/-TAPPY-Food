package com.tap.DAOImpl;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.restaurantDAO;
import com.tap.model.Restaurant;
import com.tap.utility.DBconnection;

public class restaurantDAOImpl implements restaurantDAO {

    // INSERT
    String INSERT_QUERY = "INSERT INTO restaurant "
            + "(restaurantName, imageUrl, rating, deliveryTime, cuisineType, address, description, isActive) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

    // GET ONE RESTAURANT
    String GET_QUERY = "SELECT * FROM restaurant WHERE restaurantId=?";


    @Override
    public void addRestaurant(Restaurant restaurant) {

        Connection connection = DBconnection.getConnection();

        try {

            PreparedStatement psmt = connection.prepareStatement(INSERT_QUERY);

            psmt.setString(1, restaurant.getRestaurantName());
            psmt.setString(2, restaurant.getImageUrl());
            psmt.setBigDecimal(3, restaurant.getRating());
            psmt.setString(4, restaurant.getDeliveryTime());
            psmt.setString(5, restaurant.getCuisineType());
            psmt.setString(6, restaurant.getAddress());
            psmt.setString(7, restaurant.getDescription());
            psmt.setBoolean(8, restaurant.isActive());

            int i = psmt.executeUpdate();

            System.out.println(i + " restaurant inserted");

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }


    @Override
    public Restaurant getRestaurant(int restaurantId) {

        Restaurant restaurant = null;

        Connection connection = DBconnection.getConnection();

        try {

            PreparedStatement psmt = connection.prepareStatement(GET_QUERY);

            psmt.setInt(1, restaurantId);

            ResultSet rs = psmt.executeQuery();

            if (rs.next()) {

                int id = rs.getInt("restaurantId");

                String name = rs.getString("restaurantName");

                String imageUrl = rs.getString("imageUrl");

                BigDecimal rating = rs.getBigDecimal("rating");

                String deliveryTime = rs.getString("deliveryTime");

                String cuisineType = rs.getString("cuisineType");

                String address = rs.getString("address");

                String description = rs.getString("description");

                boolean isActive = rs.getBoolean("isActive");


                restaurant = new Restaurant(
                        id,
                        name,
                        imageUrl,
                        rating,
                        deliveryTime,
                        cuisineType,
                        address,
                        description,
                        isActive
                );
            }

            return restaurant;

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return null;
    }


    @Override
    public void updateRestaurant(Restaurant restaurant) {

        String UPDATE_QUERY = "UPDATE restaurant SET "
                + "restaurantName=?, "
                + "imageUrl=?, "
                + "rating=?, "
                + "deliveryTime=?, "
                + "cuisineType=?, "
                + "address=?, "
                + "description=?, "
                + "isActive=? "
                + "WHERE restaurantId=?";


        Connection connection = DBconnection.getConnection();

        try {

            PreparedStatement psmt = connection.prepareStatement(UPDATE_QUERY);

            psmt.setString(1, restaurant.getRestaurantName());

            psmt.setString(2, restaurant.getImageUrl());

            psmt.setBigDecimal(3, restaurant.getRating());

            psmt.setString(4, restaurant.getDeliveryTime());

            psmt.setString(5, restaurant.getCuisineType());

            psmt.setString(6, restaurant.getAddress());

            psmt.setString(7, restaurant.getDescription());

            psmt.setBoolean(8, restaurant.isActive());

            psmt.setInt(9, restaurant.getRestaurantId());


            int i = psmt.executeUpdate();

            System.out.println(i + " restaurant updated");

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }


    @Override
    public void deleteRestaurant(int restaurantId) {

        String DELETE_QUERY =
                "DELETE FROM restaurant WHERE restaurantId=?";

        Connection connection = DBconnection.getConnection();

        try {

            PreparedStatement psmt =
                    connection.prepareStatement(DELETE_QUERY);

            psmt.setInt(1, restaurantId);

            int i = psmt.executeUpdate();

            System.out.println(i + " restaurant deleted");

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }


    @Override
    public List<Restaurant> getAllRestaurants() {

        String GET_ALL_RESTAURANT =
                "SELECT * FROM restaurant";

        ArrayList<Restaurant> list = new ArrayList<>();

        Connection connection = DBconnection.getConnection();

        try {

            Statement stmt = connection.createStatement();

            ResultSet rs =
                    stmt.executeQuery(GET_ALL_RESTAURANT);

            while (rs.next()) {

                int id =
                        rs.getInt("restaurantId");

                String name =
                        rs.getString("restaurantName");

                String imageUrl =
                        rs.getString("imageUrl");

                BigDecimal rating =
                        rs.getBigDecimal("rating");

                String deliveryTime =
                        rs.getString("deliveryTime");

                String cuisineType =
                        rs.getString("cuisineType");

                String address =
                        rs.getString("address");

                String description =
                        rs.getString("description");

                boolean isActive =
                        rs.getBoolean("isActive");


                Restaurant restaurant =
                        new Restaurant(
                                id,
                                name,
                                imageUrl,
                                rating,
                                deliveryTime,
                                cuisineType,
                                address,
                                description,
                                isActive
                        );


                list.add(restaurant);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return list;
    }
}