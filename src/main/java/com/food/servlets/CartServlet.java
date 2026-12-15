package com.food.servlets;

import java.io.IOException;

import com.tap.DAOImpl.menuDAOImpl;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cartServlet")
public class CartServlet  extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException 
	{
		
//	new cart creation	this for cart creation when 1. cart is null 2. new restaurant item added 
	  HttpSession session	= req.getSession();
	  Cart cart = (Cart)session.getAttribute("cart");
	  
	 int newRestaurantId = Integer.parseInt( req.getParameter("restaurantId"));
	 Integer restaurantId =(Integer)session.getAttribute("restaurantId");
	  
	  if(cart == null || restaurantId != newRestaurantId)
	  {
		  cart = new Cart();
		  session.setAttribute("cart", cart);
		  session.setAttribute("restaurantId", newRestaurantId);
		  
	  }
//	  new cart creation end
	
		
		
		String action = req.getParameter("action");
		if(action.equals("add"))
		{
			addItemToCart(req,cart);
		}
		else if(action.equals("update"))
		{
			updateItemToCart(req,cart);
		}
		else if(action.equals("delete"))
		{
			removeItemToCart(req,cart);
		}
		
	   RequestDispatcher rd	= req.getRequestDispatcher("cart.jsp");
	   rd.forward(req, resp);
	
	}

	

	private void removeItemToCart(HttpServletRequest req, Cart cart) {
		
		int menuId	= Integer.parseInt(req.getParameter("menuId"));
		
		cart.remove(menuId);
		
		
	}

	
	


	private void updateItemToCart(HttpServletRequest req, Cart cart) {
		
	int menuId	= Integer.parseInt(req.getParameter("menuId"));
	int quantity = Integer.parseInt(req.getParameter("quantity"));
	
	cart.updateItem(menuId,quantity);
	
		
		
		
	}

	private void addItemToCart(HttpServletRequest req, Cart cart) {
		
		 int menuId = Integer.parseInt(req.getParameter("menuId"));

		    int qty = Integer.parseInt(req.getParameter("qty"));

		    menuDAOImpl menuDAOImpl = new menuDAOImpl();
	        Menu menu  = menuDAOImpl.getMenu(menuId);
	        
	        HttpSession session =  req.getSession();
	       session.setAttribute("restaurantId", menu.getRestaurantId());
	        
	        CartItem  cartItem  =  new CartItem(menu.getMenuId(),
	        		menu.getRestaurantId(),
	        		menu.getItemName(),
	        		menu.getPrice(),
	        		 qty);
		    		

		      
		    cart.addItem(cartItem);
		
	}
	

}
