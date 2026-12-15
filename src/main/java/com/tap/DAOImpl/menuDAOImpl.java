package com.tap.DAOImpl;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.menuDAO;
import com.tap.model.Menu;
import com.tap.utility.DBconnection;

public class menuDAOImpl implements menuDAO {

    // INSERT
    String INSERT_QUERY = "INSERT INTO menuItem "
            + "(restaurantId, itemName, imageUrl, description, price, category, isAvailable) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?)";

    // GET BY ID
    String GET_QUERY = "SELECT * FROM menuItem WHERE menuItemId=?";


    // ---------------------------------------------------------
    // ADD MENU
    // ---------------------------------------------------------

    @Override
    public void addMenu(Menu menu) {

        Connection connection = DBconnection.getConnection();

        try {

            PreparedStatement psmt =
                    connection.prepareStatement(INSERT_QUERY);

            psmt.setInt(1, menu.getRestaurantId());
            psmt.setString(2, menu.getItemName());
            psmt.setString(3, menu.getImageUrl());
            psmt.setString(4, menu.getDescription());
            psmt.setDouble(5, menu.getPrice());
            psmt.setString(6, menu.getCategory());
            psmt.setBoolean(7, menu.isAvailable());

            int i = psmt.executeUpdate();

            System.out.println(i + " menu inserted");

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }


    // ---------------------------------------------------------
    // GET MENU BY ID
    // ---------------------------------------------------------

    @Override
    public Menu getMenu(int menuId) {

        Menu menu = null;

        Connection connection = DBconnection.getConnection();

        try {

            PreparedStatement psmt =
                    connection.prepareStatement(GET_QUERY);

            psmt.setInt(1, menuId);

            ResultSet rs = psmt.executeQuery();

            if (rs.next()) {

                int id = rs.getInt("menuItemId");
                int restaurantId = rs.getInt("restaurantId");
                String itemName = rs.getString("itemName");
                String description = rs.getString("description");
                double price = rs.getDouble("price");
                boolean isAvailable = rs.getBoolean("isAvailable");
                String category = rs.getString("category");
                String imageUrl = rs.getString("imageUrl");

                menu = new Menu(
                        id,
                        restaurantId,
                        itemName,
                        description,
                        price,
                        isAvailable,
                        category,
                        imageUrl,
                        null,
                        null,
                        null,
                        null
                );
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return menu;
    }


    // ---------------------------------------------------------
    // GET ALL MENUS
    // ---------------------------------------------------------

    @Override
    public List<Menu> getAllMenus() {

        String GET_ALL_MENU =
                "SELECT * FROM menuItem";

        ArrayList<Menu> list =
                new ArrayList<Menu>();

        Connection connection =
                DBconnection.getConnection();

        try {

            PreparedStatement psmt =
                    connection.prepareStatement(GET_ALL_MENU);

            ResultSet rs =
                    psmt.executeQuery();

            while (rs.next()) {

                int id = rs.getInt("menuItemId");
                int restaurantId = rs.getInt("restaurantId");
                String itemName = rs.getString("itemName");
                String description = rs.getString("description");
                double price = rs.getDouble("price");
                boolean isAvailable = rs.getBoolean("isAvailable");
                String category = rs.getString("category");
                String imageUrl = rs.getString("imageUrl");

                Menu menu = new Menu(
                        id,
                        restaurantId,
                        itemName,
                        description,
                        price,
                        isAvailable,
                        category,
                        imageUrl,
                        null,
                        null,
                        null,
                        null
                );

                list.add(menu);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return list;
    }


    // ---------------------------------------------------------
    // GET MENUS BY RESTAURANT
    // ---------------------------------------------------------

    @Override
    public List<Menu> getMenusByRestaurant(int restaurantId) {

        String GET_BY_RESTAURANT =
                "SELECT * FROM menuItem WHERE restaurantId=?";

        ArrayList<Menu> list =
                new ArrayList<Menu>();

        Connection connection =
                DBconnection.getConnection();

        try {

            PreparedStatement psmt =
                    connection.prepareStatement(GET_BY_RESTAURANT);

            psmt.setInt(1, restaurantId);

            ResultSet rs =
                    psmt.executeQuery();

            while (rs.next()) {

                int id = rs.getInt("menuItemId");
                int resId = rs.getInt("restaurantId");
                String itemName = rs.getString("itemName");
                String description = rs.getString("description");
                double price = rs.getDouble("price");
                boolean isAvailable = rs.getBoolean("isAvailable");
                String category = rs.getString("category");
                String imageUrl = rs.getString("imageUrl");

                Menu menu = new Menu(
                        id,
                        resId,
                        itemName,
                        description,
                        price,
                        isAvailable,
                        category,
                        imageUrl,
                        null,
                        null,
                        null,
                        null
                );

                list.add(menu);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return list;
    }


    // ---------------------------------------------------------
    // UPDATE MENU
    // ---------------------------------------------------------

    @Override
    public void updateMenu(Menu menu) {

        String UPDATE_QUERY =
                "UPDATE menuItem SET "
                + "restaurantId=?, "
                + "itemName=?, "
                + "imageUrl=?, "
                + "description=?, "
                + "price=?, "
                + "category=?, "
                + "isAvailable=? "
                + "WHERE menuItemId=?";

        Connection connection =
                DBconnection.getConnection();

        try {

            PreparedStatement psmt =
                    connection.prepareStatement(UPDATE_QUERY);

            psmt.setInt(1, menu.getRestaurantId());
            psmt.setString(2, menu.getItemName());
            psmt.setString(3, menu.getImageUrl());
            psmt.setString(4, menu.getDescription());
            psmt.setDouble(5, menu.getPrice());
            psmt.setString(6, menu.getCategory());
            psmt.setBoolean(7, menu.isAvailable());
            psmt.setInt(8, menu.getMenuId());

            int i = psmt.executeUpdate();

            System.out.println(i + " menu updated");

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }


    // ---------------------------------------------------------
    // DELETE MENU
    // ---------------------------------------------------------

    @Override
    public void deleteMenu(int menuId) {

        String DELETE_QUERY =
                "DELETE FROM menuItem WHERE menuItemId=?";

        Connection connection =
                DBconnection.getConnection();

        try {

            PreparedStatement psmt =
                    connection.prepareStatement(DELETE_QUERY);

            psmt.setInt(1, menuId);

            int i = psmt.executeUpdate();

            System.out.println(i + " menu deleted");

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }
}