<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Add Cart Item</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css">
</head>
<body>
    <div class="container">
        <header class="mt-4">
            <h1 class="text-center">Add Cart Item</h1>
        </header>

        <div class="card mt-4">
            <div class="card-header">
                Enter Item Details
            </div>
            <div class="card-body">
                <form action="${pageContext.request.contextPath}/cart/add" method="post" enctype="multipart/form-data">
                    <div class="mb-3">
                        <label for="itemName" class="form-label">Item Name</label>
                        <input type="text" class="form-control" id="itemName" name="itemName" required>
                    </div>
                    <div class="mb-3">
                        <label for="itemLink" class="form-label">Item Link</label>
                        <input type="url" class="form-control" id="itemLink" name="itemLink" required>
                    </div>
                    <div class="mb-3">
                        <label for="image" class="form-label">Image Upload</label>
                        <input type="file" class="form-control" id="image" name="image" required>
                    </div>
                    <div class="mb-3">
                        <label for="type" class="form-label">Type</label>
                        <select class="form-select" id="type" name="type" required>
                            <option value="" disabled selected>Select item type</option>
                            <option value="certificate">Certificate</option>
                            <option value="project">Project</option>
                            <option value="achievement">Achievement</option>
                        </select>
                    </div>
                    <button type="submit" class="btn btn-primary">Add Item</button>
                    <a href="/dashboard" class="btn btn-secondary">Cancel</a>
                </form>
            </div>
        </div>

        <footer class="mt-4">
            <p class="text-center">&copy; 2024 My Website</p>
        </footer>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
