<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.portofolio.entity.Cart" %>

<%
    // Retrieve cart items from the request
    List<Cart> cartItems = (List<Cart>) request.getAttribute("cartItems");
    String userEmail = (String) session.getAttribute("email"); // Get email from session
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Cart Dashboard</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        .footer {
            background-color: #f8f9fa;
            padding: 1rem;
            text-align: center;
            position: fixed;
            bottom: 0;
            width: 100%;
        }
        .card {
            margin-bottom: 20px; /* Spacing between cards */
        }
        .card img {
            max-width: 100%; /* Responsive image */
            height: auto; /* Maintain aspect ratio */
        }
        .navbar-text {
            margin-left: auto; /* Align login info to the right */
        }
    </style>
</head>
<body>
    <!-- Header -->
    <header class="navbar navbar-expand-lg navbar-light bg-light mb-4">
        <div class="container">
            <a class="navbar-brand" href="#">MyCartApp</a>
            
            
        </div>
    </header>

    <!-- Main Content -->
    <div class="container">
        <h1 class="my-4">Portofolio</h1>

        <!-- Add Item Button -->
      
        <div class="row">
            <%
                // Check if cartItems is not null to avoid NullPointerException
                if (cartItems != null && !cartItems.isEmpty()) {
                    for (Cart cartItem : cartItems) {
            %>
                <div class="col-md-4">
                    <div class="card">
                        <img src="<%= request.getContextPath() + cartItem.getImageUrl() %>" class="card-img-top" alt="<%= cartItem.getItemName() %>">
                        <div class="card-body">
                            <h5 class="card-title"><%= cartItem.getItemName() %></h5>
                           
                            <a href="<%= cartItem.getItemLink() %>" class="btn btn-primary">View Details</a>
                            
                        </div>
                    </div>
                </div>
            <%
                    }
                } else {
            %>
                <div class="col-12">
                    <div class="alert alert-info text-center">No items in your cart.</div>
                </div>
            <%
                }
            %>
        </div>
    </div><br><br><br><br><br><br><br><br><br>

    <!-- Footer -->
    <footer class="footer">
        <div class="container">
            <span class="text-muted">© 2024 MyCartApp. All rights reserved.</span>
        </div>
    </footer>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
