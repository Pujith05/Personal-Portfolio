<%@ page import="com.portofolio.entity.Cart"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%
    // Retrieve cart items from the session if necessary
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
        .add-item-btn {
            margin-bottom: 20px;
        }
    </style>
</head>
<body>
    <!-- Header -->
    <header class="navbar navbar-expand-lg navbar-light bg-light mb-4">
        <div class="container">
            <a class="navbar-brand" href="#">MyCartApp</a>
            <span class="navbar-text">
                <a href="/cart/Viewers" class="btn btn-primary text-white">Viewers</a>
            </span>
            
            <span class="navbar-text">
                Logged in as: <%= userEmail %>
            </span>
        </div>
    </header>

    <!-- Main Content -->
    <div class="container">
        <h1 class="my-4">Your Cart</h1>

        <!-- Add Item Button -->
        <div class="add-item-btn">
            <a href="/cart/add" class="btn btn-primary">Add Item</a>
        </div>

        <table class="table">
            <thead>
                <tr>
                    <th scope="col">Item Type</th>
                    <th scope="col">Item Name</th>
                    <th scope="col">Image</th>
                    <th scope="col">Actions</th>
                </tr>
            </thead>
            <tbody>
                <%
                    // Check if cartItems is not null to avoid NullPointerException
                    if (cartItems != null && !cartItems.isEmpty()) {
                        for (Cart item : cartItems) {
                %>
                    <tr>
                        <td><%= item.getType() %></td>
                        <td><%= item.getItemName() %></td>
<td><img src="${pageContext.request.contextPath}<%= item.getImageUrl() %>" alt="<%= item.getItemName() %>" width="50"></td>
                        <td>
                            <form action="/cart/removeItem" method="post" class="d-inline">
                                <input type="hidden" name="itemId" value="<%= item.getId() %>">
                                <button type="submit" class="btn btn-danger">Remove</button>
                            </form>
                        </td>
                    </tr>
                <%
                        }
                    } else {
                %>
                    <tr>
                        <td colspan="4" class="text-center">No items in your cart.</td>
                    </tr>
                <%
                    }
                %>
            </tbody>
        </table>
    </div>

    <!-- Footer -->
    <footer class="footer">
        <div class="container">
            <span class="text-muted">© 2024 MyCartApp. All rights reserved.</span>
        </div>
    </footer>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
