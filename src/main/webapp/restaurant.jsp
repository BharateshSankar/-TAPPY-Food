<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
 <%@ page import = "java.util.List,com.tap.model.Restaurant"
  %>   
    
    
    
<!DOCTYPE html>
<html lang="en">
<head>

    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>TAPPY Food - Restaurants</title>

    <style>

        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: Arial, sans-serif;
        }

        body {
            background-color: #f7f4ed;
            color: #1f2937;
        }

        /* ================= NAVBAR ================= */

        .navbar {
            background-color: #17324d;
            height: 70px;

            padding: 0 5%;

            display: flex;
            align-items: center;
            justify-content: space-between;

            box-shadow: 0 3px 10px rgba(0, 0, 0, 0.15);

            position: sticky;
            top: 0;
            z-index: 100;
        }

        .logo {
            color: white;
            font-size: 25px;
            font-weight: bold;
        }

        .nav-links {
            display: flex;
            align-items: center;
            gap: 8px;
            list-style: none;
        }

        .nav-links a {
            color: white;
            text-decoration: none;

            padding: 10px 14px;

            border-radius: 7px;

            font-size: 15px;

            transition: 0.2s;
        }

        .nav-links a:hover {
            background-color: #2a9d8f;
        }

        .cart-link {
            background-color: #e9c46a;
            color: #17324d !important;
            font-weight: bold;
        }

        .cart-link:hover {
            background-color: #f4d58d !important;
        }


        /* ================= HEADER ================= */

        .header {
            background-color: #2a9d8f;

            color: white;

            text-align: center;

            padding: 35px 15px;
        }

        .header h1 {
            font-size: 32px;
            margin-bottom: 8px;
        }

        .header p {
            font-size: 16px;
        }


        /* ================= RESTAURANT CONTAINER ================= */

        .restaurant-container {
            width: 90%;
            max-width: 1200px;

            margin: 35px auto;

            display: grid;

            grid-template-columns:
            repeat(auto-fit, minmax(280px, 1fr));

            gap: 25px;
        }


        /* ================= RESTAURANT CARD ================= */

        .restaurant-card {

            background-color: white;

            border-radius: 12px;

            overflow: hidden;

            border: 1px solid #e5e0d5;

            box-shadow:
            0 5px 15px rgba(23, 50, 77, 0.10);

            transition: 0.3s;
        }

        .restaurant-card:hover {

            transform: translateY(-6px);

            box-shadow:
            0 10px 25px rgba(23, 50, 77, 0.18);
        }


        /* ================= RESTAURANT IMAGE ================= */

        .restaurant-card img {

            width: 100%;

            height: 210px;

            object-fit: cover;

            display: block;
        }


        /* ================= CONTENT ================= */

        .restaurant-content {

            padding: 18px;
        }


        .restaurant-name {

            color: #17324d;

            font-size: 22px;

            margin-bottom: 10px;
        }


        /* Rating + Time */

        .restaurant-info {

            display: flex;

            align-items: center;

            gap: 15px;

            margin-bottom: 12px;
        }


        .rating {

            background-color: #2a9d8f;

            color: white;

            padding: 5px 9px;

            border-radius: 5px;

            font-weight: bold;

            font-size: 14px;
        }


        .eta {

            color: #555;

            font-size: 14px;
        }


        /* Cuisine */

        .cuisine {

            color: #c77900;

            font-weight: bold;

            margin-bottom: 8px;

            font-size: 14px;
        }


        /* Address */

        .address {

            color: #555;

            margin-bottom: 10px;

            font-size: 14px;

            line-height: 1.4;
        }


        /* Description */

        .description {

            color: #666;

            font-size: 14px;

            line-height: 1.5;
        }


        /* ================= MOBILE ================= */

        @media (max-width: 700px) {

            .navbar {

                height: auto;

                padding: 15px 4%;

                flex-direction: column;

                gap: 12px;
            }

            .nav-links {

                flex-wrap: wrap;

                justify-content: center;
            }

            .nav-links a {

                padding: 8px 10px;

                font-size: 14px;
            }

        }
        /* ================= VIEW MENU BUTTON ================= */

.view-menu {
    display: inline-block;
    width: 250px;
    
    text-align: center;

    margin-top: 15px;

    padding: 10px 18px;

    background-color: #17324d;

    color: white;

    text-decoration: none;

    border-radius: 6px;

    font-size: 14px;

    font-weight: bold;

    transition: 0.2s;
}

.view-menu:hover {
    background-color: #2a9d8f;
}

    </style>

</head>


<body>


    <!-- ================= NAVIGATION BAR ================= -->

    <nav class="navbar">

        <div class="logo">
            TAPPY Food
        </div>


        <ul class="nav-links">

            <li>
                <a href="">Home</a>
            </li>

            <li>
                <a href="login.html">Login</a>
            </li>

            <li>
                <a href="register.html">Sign Up</a>
            </li>

            <li>
                <a href="cart.jsp" class="cart-link">
                    Cart
                </a>
            </li>
            <li>
                <a href="myOrders">MyOrders</a>
            </li>

            <li>
                <a href="#">
                    Profile
                </a>
            </li>

        </ul>

    </nav>



    <!-- ================= HEADER ================= -->

    <header class="header">

        <h1>
            Restaurants
        </h1>

        <p>
            Explore Restaurants Near You
        </p>

    </header>



    <!-- ================= RESTAURANTS ================= -->

    <main class="restaurant-container">
    
    <%
     List<Restaurant> allRestaurants = (List<Restaurant>) request.getAttribute("allRestaurants");
   
    for(Restaurant restaurant : allRestaurants)
	{
	  %>
    	 <div class="restaurant-card">

         <img
             src="<%=  restaurant.getImageUrl() %>"
             alt="Spice Garden Restaurant"
         >

         <div class="restaurant-content">

             <h2 class="restaurant-name">
                 <%= restaurant.getRestaurantName() %>
             </h2>

             <div class="restaurant-info">

                 <span class="rating">
                     ★ <%= restaurant.getRating() %>
                 </span>

                 <span class="eta">
                     <%= restaurant.getDeliveryTime() %>mins
                 </span>

             </div>

             <p class="cuisine">
                 <%= restaurant.getCuisineType() %>
             </p>

             <p class="address">
                 <%= restaurant.getAddress() %>
             </p>

             <p class="description">
                 <%= restaurant.getDescription() %>
             </p>
             
              <a

             href="menu?restaurantId=<%= restaurant.getRestaurantId() %>" 
             class="view-menu">
           
               view menu
               
   
        </a>

         </div>

     </div>
    	
    	
    <%	
	}
    %>
    
    
        
    </main>


</body>
</html>