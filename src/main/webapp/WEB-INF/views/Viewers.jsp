<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.portofolio.entity.Viewer" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Viewers List</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        /* Custom CSS directly within the page */
        body {
            background-color: #f8f9fa;
        }
        .header, .footer {
            background-color: #343a40;
            color: #fff;
            padding: 15px;
            text-align: center;
        }
        .header h1, .footer p {
            margin: 0;
        }
    </style>
</head>
<body>

   <!-- Header Section -->
<div class="header d-flex justify-content-between align-items-center bg-primary text-white p-3">
    <h1>Portfolio Viewer Management</h1>
    <a href="/home" class="btn btn-success">Cart</a>
</div>


    <div class="container mt-4">
        <h2>Viewers List</h2>
        
        <!-- Add Viewer button -->
        <div class="d-flex justify-content-end mb-3">
            <a href="/addViewer" class="btn btn-primary">Add Viewer</a>
        </div>
        
        <table class="table table-bordered">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>User ID</th>
                    <th>Actions</th> <!-- New column for actions -->
                </tr>
            </thead>
            <tbody>
                <%
                    // Retrieve the viewers list from the model attribute
                    List<Viewer> viewersList = (List<Viewer>) request.getAttribute("viewersList");

                    if (viewersList != null && !viewersList.isEmpty()) {
                        for (Viewer viewer : viewersList) {
                %>
                    <tr>
                        <td><%= viewer.getId() %></td>
                        <td><%= viewer.getName() %></td>
                        <td><%= viewer.getEmail() %></td>
                        <td><%= viewer.getUser_id() %></td>
                        <td>
                            <!-- Remove button that passes the viewer's ID as a parameter -->
                            <a href="removeViewer?id=<%= viewer.getId() %>" class="btn btn-danger btn-sm" onclick="return confirm('Are you sure you want to remove this viewer?');">Remove</a>
                        </td>
                    </tr>
                <%
                        }
                    } else {
                %>
                    <tr>
                        <td colspan="5" class="text-center">No viewers found.</td>
                    </tr>
                <%
                    }
                %>
            </tbody>
        </table>
    </div>

    <!-- Footer Section -->
    <div class="footer">
        <p>&copy; 2024 Portfolio Viewer Management. All rights reserved.</p>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
