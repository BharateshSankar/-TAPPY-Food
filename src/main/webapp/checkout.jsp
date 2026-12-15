<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%@ page import="com.tap.model.Cart" %>
<%@ page import="com.tap.model.CartItem" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>TAPPY Food - Checkout</title>

    <style>

        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: Arial, sans-serif;
        }

        body {
            background-color: #f7f4ed;
            color: #222;
        }

        /* ================= NAVBAR ================= */

        .navbar {
            height: 70px;
            background-color: #17324d;
            display: flex;
            align-items: center;
            justify-content: space-between;
            padding: 0 6%;
            color: white;
        }

        .logo {
            font-size: 28px;
            font-weight: bold;
            color: white;
        }

        .nav-links {
            display: flex;
            align-items: center;
            gap: 25px;
        }

        .nav-links a {
            color: white;
            text-decoration: none;
            font-size: 15px;
        }

        .nav-links a:hover {
            text-decoration: underline;
        }

        /* ================= CHECKOUT ================= */

        .checkout-container {
            width: 90%;
            max-width: 1200px;
            margin: 40px auto;
        }

        .page-title {
            font-size: 30px;
            margin-bottom: 25px;
            color: #17324d;
        }

        .checkout-layout {
            display: grid;
            grid-template-columns: 1.2fr 0.8fr;
            gap: 30px;
            align-items: start;
        }

        /* ================= LEFT SIDE ================= */

        .customer-section {
            background-color: white;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 3px 10px rgba(0, 0, 0, 0.08);
        }

        .section-title {
            font-size: 22px;
            color: #17324d;
            margin-bottom: 25px;
        }

        /* ================= FORM ================= */

        .form-group {
            margin-bottom: 20px;
        }

        .form-group label {
            display: block;
            margin-bottom: 8px;
            font-weight: bold;
            font-size: 15px;
        }

        .form-group input,
        .form-group textarea {
            width: 100%;
            padding: 12px;
            border: 1px solid #ccc;
            border-radius: 7px;
            font-size: 15px;
            outline: none;
        }

        .form-group input:focus,
        .form-group textarea:focus {
            border-color: #17324d;
        }

        .form-group textarea {
            height: 100px;
            resize: vertical;
        }

        /* ================= PAYMENT ================= */

        .payment-section {
            margin-top: 30px;
            border-top: 1px solid #ddd;
            padding-top: 25px;
        }

        .payment-option {
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 15px;
            margin-bottom: 12px;
            cursor: pointer;
            display: flex;
            align-items: center;
            gap: 12px;
        }

        .payment-option:hover {
            border-color: #17324d;
            background-color: #f8fafc;
        }

        .payment-option input {
            width: 18px;
            height: 18px;
            cursor: pointer;
        }

        .payment-text {
            font-size: 15px;
        }

        .payment-text strong {
            display: block;
            margin-bottom: 3px;
        }

        .payment-text span {
            font-size: 13px;
            color: #777;
        }

        /* ================= RIGHT SIDE ================= */

        .order-summary {
            background-color: white;
            padding: 25px;
            border-radius: 12px;
            box-shadow: 0 3px 10px rgba(0, 0, 0, 0.08);
        }

        .summary-title {
            font-size: 22px;
            color: #17324d;
            margin-bottom: 20px;
        }

        /* ================= CART ITEMS ================= */

        .cart-item {
            padding: 15px 0;
            border-bottom: 1px solid #eee;
        }

        .item-details {
            width: 100%;
        }

        .item-name {
            font-weight: bold;
            font-size: 16px;
            margin-bottom: 7px;
            display: flex;
            align-items: center;
        }

        .item-quantity {
            font-size: 14px;
            color: #666;
            margin-bottom: 5px;
        }

        .item-price {
            font-weight: bold;
            font-size: 15px;
            color: #17324d;
        }

        /* ================= DELIVERY ================= */

        .delivery-info {
            margin-top: 20px;
            padding: 15px;
            background-color: #f7f4ed;
            border-radius: 8px;
        }

        .delivery-row {
            display: flex;
            justify-content: space-between;
            margin-bottom: 10px;
            font-size: 14px;
        }

        .delivery-row:last-child {
            margin-bottom: 0;
        }

        .delivery-time {
            color: #17324d;
            font-weight: bold;
        }

        /* ================= PRICE DETAILS ================= */

        .price-details {
            margin-top: 20px;
            border-top: 1px solid #ddd;
            padding-top: 18px;
        }

        .price-row {
            display: flex;
            justify-content: space-between;
            margin-bottom: 12px;
            font-size: 15px;
        }

        .price-row span:last-child {
            font-weight: 500;
        }

        /* ================= GRAND TOTAL ================= */

        .grand-total {
            border-top: 1px solid #ddd;
            margin-top: 15px;
            padding-top: 15px;
            display: flex;
            justify-content: space-between;
            font-size: 20px;
            font-weight: bold;
            color: #17324d;
        }

        /* ================= PLACE ORDER ================= */

        .place-order-btn {
            width: 100%;
            margin-top: 25px;
            padding: 14px;
            border: none;
            border-radius: 8px;
            background-color: #17324d;
            color: white;
            font-size: 17px;
            font-weight: bold;
            cursor: pointer;
        }

        .place-order-btn:hover {
            background-color: #0f263b;
        }

        /* ================= BACK TO CART ================= */

        .back-cart {
            display: block;
            width: 100%;
            margin-top: 12px;
            padding: 13px;
            border: 2px solid #17324d;
            border-radius: 8px;
            background-color: #17324d;
            color: white;
            font-size: 16px;
            font-weight: bold;
            text-align: center;
            text-decoration: none;
            cursor: pointer;
        }

        .back-cart:hover {
            background-color: #0f263b;
        }

        /* ================= TABLET ================= */

        @media (max-width: 800px) {

            .checkout-layout {
                grid-template-columns: 1fr;
            }

            .navbar {
                padding: 0 4%;
            }

            .nav-links {
                gap: 12px;
            }

            .nav-links a {
                font-size: 13px;
            }

            .checkout-container {
                width: 94%;
            }
        }

        /* ================= MOBILE ================= */

        @media (max-width: 500px) {

            .navbar {
                height: auto;
                padding: 18px;
                flex-direction: column;
                gap: 15px;
            }

            .logo {
                font-size: 25px;
            }

            .nav-links {
                flex-wrap: wrap;
                justify-content: center;
            }

            .customer-section,
            .order-summary {
                padding: 20px;
            }

            .page-title {
                font-size: 25px;
            }

            .section-title {
                font-size: 20px;
            }

            .grand-total {
                font-size: 18px;
            }
        }

    </style>

</head>

<body>

    <!-- ================= NAVBAR ================= -->

    <nav class="navbar">

        <div class="logo">
            TAPPY Food
        </div>

        <div class="nav-links">

            <a href="restaurant">
                Home
            </a>

            <a href="restaurant">
                Restaurants
            </a>

            <a href="cart.jsp">
                Cart
            </a>

            <a href="profile.jsp">
                Profile
            </a>

        </div>

    </nav>

    <!-- ================= CHECKOUT ================= -->

    <div class="checkout-container">

        <h1 class="page-title">
            Checkout
        </h1>

        <%
            Cart cart = (Cart) session.getAttribute("cart");

            double itemTotal = 0;
            double dc = 30;
            double gst = 42;
            double pf = 10;

            if (cart != null && !cart.getItems().isEmpty()) {

                for (CartItem item : cart.getItems().values()) {

                    itemTotal = itemTotal + item.getTotalPrice();
                }
            }

            double grandTotal = itemTotal + dc + gst + pf;

            session.setAttribute("grandTotal", grandTotal);
        %>

        <!-- ================= FORM ================= -->

        <form action="checkoutServlet" method="post">

            <div class="checkout-layout">

                <!-- ================= LEFT SIDE ================= -->

                <div class="customer-section">

                    <h2 class="section-title">
                        Delivery Details
                    </h2>

                    <!-- NAME -->

                    <div class="form-group">

                        <label for="name">
                            Full Name
                        </label>

                        <input
                            type="text"
                            id="name"
                            name="name"
                            placeholder="Enter your name"
                            required>

                    </div>

                    <!-- PHONE -->

                    <div class="form-group">

                        <label for="phone">
                            Phone Number
                        </label>

                        <input
                            type="tel"
                            id="phone"
                            name="phone"
                            placeholder="Enter your phone number"
                            maxlength="10"
                            required>

                    </div>

                    <!-- ADDRESS -->

                    <div class="form-group">

                        <label for="address">
                            Delivery Address
                        </label>

                        <textarea
                            id="address"
                            name="address"
                            placeholder="Enter your complete delivery address"
                            required></textarea>

                    </div>

                    <!-- ================= PAYMENT ================= -->

                    <div class="payment-section">

                        <h2 class="section-title">
                            Payment Method
                        </h2>

                        <!-- UPI -->

                        <label class="payment-option">

                            <input
                                type="radio"
                                name="payment"
                                value="UPI"
                                checked
                                required>

                            <div class="payment-text">

                                <strong>
                                    UPI
                                </strong>

                                <span>
                                    Pay using Google Pay, PhonePe, Paytm or other UPI apps
                                </span>

                            </div>

                        </label>

                        <!-- CARD -->

                        <label class="payment-option">

                            <input
                                type="radio"
                                name="payment"
                                value="CARD">

                            <div class="payment-text">

                                <strong>
                                    Credit / Debit Card
                                </strong>

                                <span>
                                    Pay securely using your card
                                </span>

                            </div>

                        </label>

                        <!-- COD -->

                        <label class="payment-option">

                            <input
                                type="radio"
                                name="payment"
                                value="COD">

                            <div class="payment-text">

                                <strong>
                                    Cash on Delivery
                                </strong>

                                <span>
                                    Pay when your order is delivered
                                </span>

                            </div>

                        </label>

                        <!-- NET BANKING -->

                        <label class="payment-option">

                            <input
                                type="radio"
                                name="payment"
                                value="NETBANKING">

                            <div class="payment-text">

                                <strong>
                                    Net Banking
                                </strong>

                                <span>
                                    Pay using your bank account
                                </span>

                            </div>

                        </label>

                    </div>

                </div>

                <!-- ================= RIGHT SIDE ================= -->

                <div class="order-summary">

                    <h2 class="summary-title">
                        Your Order
                    </h2>

                    <!-- ================= CART ITEMS ================= -->

                    <%
                        if (cart != null && !cart.getItems().isEmpty()) {

                            for (CartItem item : cart.getItems().values()) {
                    %>

                    <div class="cart-item">

                        <div class="item-details">

                            <div class="item-name">

                                <h4>
                                    <%= item.getName() %>
                                </h4>

                            </div>

                            <div class="item-quantity">

                                Quantity:
                                <%= item.getQty() %>

                            </div>

                            <div class="item-price">

                                ₹<%= item.getTotalPrice() %>

                            </div>

                        </div>

                    </div>

                    <%
                            }
                        }
                    %>

                    <!-- ================= DELIVERY INFORMATION ================= -->

                    <div class="delivery-info">

                        <div class="delivery-row">

                            <span>
                                Estimated Delivery
                            </span>

                            <span class="delivery-time">
                                30-40 mins
                            </span>

                        </div>

                        <div class="delivery-row">

                            <span>
                                Delivery Partner
                            </span>

                            <span>
                                TAPPY Food
                            </span>

                        </div>

                    </div>

                    <!-- ================= PRICE DETAILS ================= -->

                    <div class="price-details">

                        <div class="price-row">

                            <span>
                                Item Total
                            </span>

                            <span>
                                ₹<%= itemTotal %>
                            </span>

                        </div>

                        <div class="price-row">

                            <span>
                                Delivery Charges
                            </span>

                            <span>
                                ₹<%= dc %>
                            </span>

                        </div>

                        <div class="price-row">

                            <span>
                                GST
                            </span>

                            <span>
                                ₹<%= gst %>
                            </span>

                        </div>

                        <div class="price-row">

                            <span>
                                Platform Fee
                            </span>

                            <span>
                                ₹<%= pf %>
                            </span>

                        </div>

                        <!-- GRAND TOTAL -->

                        <div class="grand-total">

                            <span>
                                Grand Total
                            </span>

                            <span>
                                ₹<%= grandTotal %>
                            </span>

                        </div>

                    </div>

                    <!-- ================= PLACE ORDER ================= -->

                    <button
                        type="submit"
                        class="place-order-btn">

                        Place Order

                    </button>

                    <!-- ================= BACK TO CART ================= -->

                    <a href="cart.jsp"
                       class="back-cart">

                        Back To Cart

                    </a>

                </div>

            </div>

        </form>

    </div>

</body>

</html>