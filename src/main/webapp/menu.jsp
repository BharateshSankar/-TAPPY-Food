<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%@ page import = "java.util.List,com.tap.model.Menu" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>TAPPY Food - Menu</title>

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

        /* Navbar */
        .navbar {
            background-color: #17324d;
            color: white;
            padding: 15px 50px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        .logo {
            font-size: 28px;
            font-weight: bold;
            color: #e9c46a;
        }

        .nav-links {
            display: flex;
            gap: 25px;
        }

        .nav-links a {
            color: white;
            text-decoration: none;
            font-size: 16px;
        }

        .nav-links a:hover {
            color: #e9c46a;
        }

        /* Header */
        .menu-header {
            text-align: center;
            padding: 40px 20px 25px;
        }

        .menu-header h1 {
            color: #17324d;
            font-size: 36px;
            margin-bottom: 10px;
        }

        .menu-header p {
            color: #666;
            font-size: 17px;
        }
        
        
        
        /* ================= BACK BUTTON ================= */

.back-row {
    width: 85%;
margin: 0 auto 25px auto;
text-align: left;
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
        
        
        
        

        /* Menu Container */
        .menu-container {
            width: 90%;
            max-width: 1200px;
            margin: 20px auto 50px;

            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
            gap: 25px;
        }

        /* Menu Card */
        .menu-card {
            background-color: white;
            border: 1px solid #e5e0d5;
            border-radius: 12px;
            overflow: hidden;

            box-shadow: 0 4px 10px rgba(0, 0, 0, 0.08);

            transition: transform 0.3s ease,
                        box-shadow 0.3s ease;
        }

        .menu-card:hover {
            transform: translateY(-5px);

            box-shadow: 0 8px 18px rgba(0, 0, 0, 0.15);
        }

        /* Food Image */
        .menu-card img {
            width: 100%;
            height: 210px;
            object-fit: cover;
        }

        /* Menu Information */
        .menu-info {
            padding: 18px;
        }

        .menu-info h2 {
            color: #17324d;
            font-size: 22px;
            margin-bottom: 10px;
        }

        .menu-details {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 12px;
        }

        .price {
            color: #2a9d8f;
            font-size: 19px;
            font-weight: bold;
        }

        .rating {
            background-color: #2a9d8f;
            color: white;
            padding: 5px 9px;
            border-radius: 6px;
            font-size: 14px;
        }

        .description {
            color: #666;
            font-size: 14px;
            line-height: 1.5;
            margin-bottom: 15px;
        }

        /* Add To Cart Button */
        .add-cart {
            width: 100%;
            padding: 11px;

            border: none;
            border-radius: 6px;

            background-color: #e9c46a;
            color: #17324d;

            font-size: 15px;
            font-weight: bold;

            cursor: pointer;
            transition: background-color 0.3s ease;
        }

        .add-cart:hover {
            background-color: #f4b942;
        }

        /* Responsive */
        @media (max-width: 600px) {

            .navbar {
                padding: 15px 20px;
                flex-direction: column;
                gap: 12px;
            }

            .nav-links {
                gap: 15px;
            }

            .menu-header h1 {
                font-size: 30px;
            }

            .menu-container {
                width: 92%;
            }
        }
    </style>
</head>

<body>

    <!-- Navbar -->
    <nav class="navbar">

        <div class="logo">
            TAPPY Food
        </div>

        <div class="nav-links">
            <a href="restaurant">Home</a>
            <a href="restaurant">Restaurants</a>
            <a href="register.html">Sign up</a>
            <a href="login.html">Login</a>
            <a href="cart.jsp">Cart</a>
        </div>

    </nav>


    <!-- Header -->
    <section class="menu-header">

        <h1>Our Menu</h1>

        <p>
            Choose your favourite food and enjoy delicious meals
        </p>

    </section>
    
    <div class="back-row">

        <a href="restaurant" class="back-restaurant">
            ← Back to Restaurant
        </a>

    </div>


    <!-- Menu Cards -->
    <section class="menu-container">

     <%
   List<Menu> allMenuByRestaurant =  (List<Menu>)request.getAttribute("allMenuByRestaurant");
   for(Menu menu: allMenuByRestaurant)
	{
	 %>
		
		
		
		<div class="menu-card">

            <img
                src="<%= menu.getImageUrl() %>"
                alt="Masala Dosa">

            <div class="menu-info">

                <h2><%= menu.getItemName()  %></h2>

                <div class="menu-details">

                    <span class="price">
                        <%= menu.getPrice() %>
                    </span>

                    <span class="rating">
                        ⭐ <%= menu.getRating() %>
                    </span>

                </div>

                <p class="description">
                    <%= menu.getDescription() %>
                </p>
                
                <form action="cartServlet" method = "post">
                <input type=hidden name=menuId value=<%= menu.getMenuId() %>>
                 <input type=hidden name=restaurantId value=<%= menu.getRestaurantId() %>>
                 <input type=hidden name=qty value= 1 >
                 <input type=hidden name=action value= add >
                
                 <input type=submit class="add-cart" value="Add to Cart">
                
                </form>
                
                


            </div>

        </div>

		
		
		
		
		
		
	<% 	
	}
   %>



     

    </section>

</body>
</html>