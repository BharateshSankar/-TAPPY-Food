<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.tap.model.Order"%>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>TAPPY Food - My Orders</title>

    <style>

        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: Arial, sans-serif;
        }

        body {
            background-color: #f7f4ed;
            color: #333;
        }

        nav {
            background-color: #17324d;
            padding: 18px 40px;

            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        nav h2 {
            color: white;
        }

        nav a {
            color: white;
            text-decoration: none;
            margin-left: 20px;
            font-size: 15px;
        }

        nav a:hover {
            text-decoration: underline;
        }

        .container {
            width: 90%;
            max-width: 1100px;
            margin: 40px auto;
        }

        .container h1 {
            text-align: center;
            margin-bottom: 30px;
            color: #17324d;
        }

        .order-card {
            background: white;
            padding: 25px;
            margin-bottom: 20px;

            border-radius: 10px;

            box-shadow: 0 3px 10px rgba(0, 0, 0, 0.10);
        }

        .order-header {
            display: flex;
            justify-content: space-between;
            align-items: center;

            border-bottom: 1px solid #ddd;

            padding-bottom: 15px;
            margin-bottom: 15px;
        }

        .order-header h3 {
            color: #17324d;
        }

        .status {
            background-color: #e8f5e9;
            color: #2e7d32;

            padding: 7px 12px;

            border-radius: 20px;

            font-size: 14px;
            font-weight: bold;
        }

        .order-details {
            line-height: 1.8;
        }

        .order-details p {
            margin-bottom: 5px;
        }

        .order-details strong {
            color: #17324d;
        }

        .empty {
            text-align: center;

            background: white;

            padding: 50px 20px;

            border-radius: 10px;

            box-shadow: 0 3px 10px rgba(0, 0, 0, 0.10);
        }

        .empty p {
            margin-bottom: 20px;
            font-size: 18px;
        }

        .btn {
            display: inline-block;

            background-color: #17324d;
            color: white;

            padding: 10px 20px;

            text-decoration: none;

            border-radius: 5px;
        }

        .btn:hover {
            background-color: #244c70;
        }

        @media (max-width: 600px) {

            nav {
                padding: 15px 20px;

                flex-direction: column;

                gap: 10px;
            }

            nav a {
                margin-left: 8px;
                font-size: 14px;
            }

            .container {
                width: 94%;
                margin: 25px auto;
            }

            .order-header {
                flex-direction: column;

                align-items: flex-start;

                gap: 10px;
            }

        }

    </style>

</head>

<body>

    <!-- NAVBAR -->

    <nav>

        <h2>TAPPY Food</h2>

        <div>

            <a href="restaurant">Home</a>

            <a href="restaurant">Restaurants</a>

            <a href="cart.jsp">Cart</a>

           

        </div>

    </nav>


    <!-- MAIN CONTENT -->

    <div class="container">

        <h1>My Orders</h1>

        <%

        List<Order> orders =
                (List<Order>) request.getAttribute("orders");

        if (orders != null && !orders.isEmpty()) {

            for (Order order : orders) {

        %>

        <div class="order-card">

            <div class="order-header">

                <h3>
                    Order #<%= order.getOrderId() %>
                </h3>

                <span class="status">
                    <%= order.getOrderStatus() %>
                </span>

            </div>


            <div class="order-details">

                <p>
                    <strong>Restaurant ID:</strong>
                    <%= order.getRestaurantId() %>
                </p>

                <p>
                    <strong>Total Amount:</strong>
                    ₹<%= String.format("%.2f",
                            order.getTotalAmount()) %>
                </p>

                <p>
                    <strong>Payment Method:</strong>
                    <%= order.getPaymentMethod() %>
                </p>

                <p>
                    <strong>Delivery Address:</strong>
                    <%= order.getDeliveryAddress() %>
                </p>

                <p>
                    <strong>Order Date:</strong>
                    <%= order.getOrderDate() %>
                </p>

            </div>

        </div>

        <%

            }

        } else {

        %>

        <div class="empty">

            <p>
                You have not placed any orders yet.
            </p>

            <a href="restaurant.jsp" class="btn">
                Order Now
            </a>

        </div>

        <%

        }

        %>

    </div>

</body>

</html>