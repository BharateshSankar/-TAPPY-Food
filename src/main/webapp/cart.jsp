<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.Map" %>
<%@ page import="com.tap.model.Cart" %>
<%@ page import="com.tap.model.CartItem" %>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>TAPPY Food - Cart</title>

<style>

* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
}

body {
    font-family: Arial, sans-serif;
    background-color: #f7f4ed;
    color: #333;
}

/* ================= NAVBAR ================= */

.navbar {
    height: 70px;
    background-color: #17324d;
    display: flex;
    align-items: center;
    justify-content: space-between;
    padding: 0 50px;
}

.logo {
    color: white;
    font-size: 25px;
    font-weight: bold;
}

.nav-links {
    display: flex;
    gap: 28px;
}

.nav-links a {
    color: white;
    text-decoration: none;
    font-size: 16px;
    font-weight: 500;
}

.nav-links a:hover {
    color: #ff5a5f;
}

/* ================= PAGE ================= */

.container {
    width: 90%;
    max-width: 1100px;
    margin: 40px auto;
}

.page-title {
    text-align: center;
    margin-bottom: 15px;
    color: #17324d;
    font-size: 30px;
}

/* ================= BACK BUTTON ================= */

.back-row {
    margin-bottom: 25px;
}



.back-restaurant {
    display: inline-block;
    color: #17324d;
    text-decoration: none;
    font-size: 15px;
    font-weight: bold;
}



.back-restaurant:hover {
    color: #ff5a5f;
}

/* ================= CART BOX ================= */

.cart-box {
    background: white;
    border-radius: 12px;
    padding: 20px;
    box-shadow: 0 4px 15px rgba(0,0,0,0.10);
}

/* ================= CART HEADER ================= */

.cart-header {
    display: grid;
    grid-template-columns: 2fr 1fr 1fr 1.5fr 1fr;
    background-color: #17324d;
    color: white;
    padding: 15px;
    border-radius: 8px;
    font-weight: bold;
    text-align: center;
}

.cart-header div:first-child {
    text-align: left;
}

/* ================= CART ROW ================= */

.cart-row {
    display: grid;
    grid-template-columns: 2fr 1fr 1fr 1.5fr 1fr;
    align-items: center;
    padding: 18px 15px;
    border-bottom: 1px solid #ddd;
    text-align: center;
}

.cart-row div:first-child {
    text-align: left;
    font-weight: bold;
    color: #17324d;
}

/* ================= PRICE ================= */

.price {
    font-size: 15px;
}

.total {
    font-weight: bold;
    color: #ff5a5f;
}

/* ================= QUANTITY ================= */

.quantity {
    display: flex;
    justify-content: center;
    align-items: center;
    gap: 10px;
}

.quantity form {
    display: inline;
}

.quantity button {
    width: 30px;
    height: 30px;
    border: none;
    border-radius: 5px;
    background-color: #17324d;
    color: white;
    font-size: 18px;
    cursor: pointer;
}

.quantity button:hover {
    background-color: #ff5a5f;
}

.quantity span {
    min-width: 25px;
    font-weight: bold;
}

/* ================= REMOVE BUTTON ================= */

.remove-btn {
    background-color: #ff5a5f;
    color: white;
    border: none;
    padding: 8px 14px;
    border-radius: 5px;
    cursor: pointer;
    font-size: 14px;
}

.remove-btn:hover {
    background-color: #d9363e;
}

/* ================= GRAND TOTAL ================= */

.grand-total {
    text-align: right;
    padding: 25px 15px 10px;
    font-size: 22px;
    color: #17324d;
}

.grand-total span {
    color: #ff5a5f;
}

/* ================= BUTTONS ================= */

.cart-actions {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-top: 25px;
}

.add-more {
    background-color: #17324d;
    color: white;
    text-decoration: none;
    padding: 12px 22px;
    border-radius: 6px;
    font-weight: bold;
}

.add-more:hover {
    background-color: #244d70;
}

.checkout-btn {
    background-color: #ff5a5f;
    color: white;
    text-decoration: none;
    padding: 12px 22px;
    border-radius: 6px;
    font-weight: bold;
}

.checkout-btn:hover {
    background-color: #d9363e;
}

/* ================= EMPTY CART ================= */

.empty-cart {
    background-color: white;
    text-align: center;
    padding: 60px 20px;
    border-radius: 12px;
    box-shadow: 0 4px 15px rgba(0,0,0,0.10);
}

.empty-cart h2 {
    color: #17324d;
    margin-bottom: 12px;
}

.empty-cart p {
    color: #777;
    margin-bottom: 25px;
}

.empty-cart a {
    display: inline-block;
    background-color: #ff5a5f;
    color: white;
    text-decoration: none;
    padding: 12px 22px;
    border-radius: 6px;
    font-weight: bold;
}

/* ================= RESPONSIVE ================= */

@media screen and (max-width: 800px) {

    .navbar {
        padding: 0 20px;
    }

    .nav-links {
        gap: 12px;
    }

    .nav-links a {
        font-size: 13px;
    }

    .cart-header {
        display: none;
    }

    .cart-row {
        grid-template-columns: 1fr;
        gap: 12px;
        text-align: center;
        padding: 20px;
    }

    .cart-row div:first-child {
        text-align: center;
    }

    .cart-actions {
        flex-direction: column;
        gap: 15px;
    }

}

</style>

</head>

<body>

<!-- ================= NAVBAR ================= -->

<div class="navbar">

    <div class="logo">
        TAPPY Food
    </div>

    <div class="nav-links">

        <a href="restaurant">Home</a>

        <a href="login.html">Login</a>

        <a href="register.html">Sign Up</a>

        <a href="profile.jsp">Profile</a>

       

    </div>

</div>


<!-- ================= MAIN CONTENT ================= -->

<div class="container">

    <h1 class="page-title">
        Your Cart
    </h1>


    <!-- BACK TO RESTAURANT -->

    <div class="back-row">

        <a href="restaurant" class="back-restaurant">
            ← Back to Restaurant
        </a>

    </div>
    
  

<%

    Cart cart = (Cart) session.getAttribute("cart");

    Integer restaurantId =
        (Integer) session.getAttribute("restaurantId");

    double grandTotal = 0;


    if (cart != null && !cart.getItems().isEmpty()) {

%>


    <!-- ================= CART ================= -->

    <div class="cart-box">


        <!-- CART HEADER -->

        <div class="cart-header">

            <div>Item</div>

            <div>Price</div>

            <div>Total</div>

            <div>Quantity</div>

            <div>Action</div>

        </div>


<%

        for (CartItem item : cart.getItems().values()) {

        	double itemTotal =
        		    item.getPrice() * item.getQty();

            grandTotal =
                grandTotal + itemTotal;

%>


        <!-- CART ITEM -->

        <div class="cart-row">


            <!-- ITEM NAME -->

            <div>

                <%= item.getName() %>

            </div>


            <!-- PRICE -->

            <div class="price">

                ₹<%= item.getPrice() %>

            </div>


            <!-- TOTAL -->

            <div class="total">

                ₹<%= itemTotal %>

            </div>


            <!-- QUANTITY -->

            <div class="quantity">


                <!-- DECREASE -->

                <form action="cartServlet" method="post">

                    <input type="hidden"
                           name="restaurantId"
                           value="<%= restaurantId %>">

                    <input type="hidden"
                           name="menuId"
                           value="<%= item.getMenuId() %>">

                    <input type="hidden"
                           name="quantity"
                           value="<%= item.getQty() - 1 %>">

                    <input type="hidden"
                           name="action"
                           value="update">

                    <button type="submit">
                        −
                    </button>

                </form>


                <!-- CURRENT QUANTITY -->

                <span>

                    <%= item.getQty() %>

                </span>


                <!-- INCREASE -->

                <form action="cartServlet" method="post">

                    <input type="hidden"
                           name="restaurantId"
                           value="<%= restaurantId %>">

                    <input type="hidden"
                           name="menuId"
                           value="<%= item.getMenuId() %>">

                    <input type="hidden"
                           name="quantity"
                           value="<%= item.getQty() + 1 %>">

                    <input type="hidden"
                           name="action"
                           value="update">

                    <button type="submit">
                        +
                    </button>

                </form>


            </div>


            <!-- REMOVE -->

            <div>

                <form action="cartServlet" method="post">

                    <input type="hidden"
                           name="restaurantId"
                           value="<%= restaurantId %>">

                    <input type="hidden"
                           name="menuId"
                           value="<%= item.getMenuId() %>">

                    <input type="hidden"
                           name="action"
                           value="delete">

                    <button type="submit"
                            class="remove-btn">

                        Remove

                    </button>

                </form>

            </div>


        </div>


<%

        }

%>


        <!-- GRAND TOTAL -->

        <div class="grand-total">

            <strong>
                Grand Total:
            </strong>

            <span>
                ₹<%= grandTotal %>
            </span>

        </div>


    </div>


    <!-- ================= CART ACTIONS ================= -->

    <div class="cart-actions">


        <!-- ADD MORE ITEMS -->

        <a href="menu?restaurantId=<%= restaurantId %>"
           class="add-more">

            Add More Items

        </a>


        <!-- CHECKOUT -->

        <a href="checkout.jsp"
           class="checkout-btn">

            Proceed to Checkout

        </a>


    </div>


<%

    } else {

%>


    <!-- ================= EMPTY CART ================= -->

    <div class="empty-cart">

        <h2>
            Your Cart is Empty
        </h2>

        <p>
            Add some delicious food items to your cart.
        </p>

        <a href="restaurant">

            Browse Restaurants

        </a>

    </div>


<%

    }

%>


</div>

</body>

</html>