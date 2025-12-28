<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Order Summary</title>
    <link rel="stylesheet"
          href="https://stackpath.bootstrapcdn.com/bootstrap/4.4.1/css/bootstrap.min.css">
</head>
<body class="container mt-4">

<h2>🧾 Order Summary</h2>
<hr>

<table class="table table-bordered">
    <tr>
        <th>Product</th>
        <th>Price</th>
        <th>Quantity</th>
        <th>Total</th>
    </tr>

    <c:forEach var="item" items="${cart}">
        <tr>
            <td>${item.key.name}</td>
            <td>₹ ${item.key.price}</td>
            <td>${item.value}</td>
            <td>₹ ${item.key.price * item.value}</td>
        </tr>
    </c:forEach>
</table>

<h4>Total Items: ${totalItems}</h4>
<h4>Total Price: ₹ ${totalPrice}</h4>

<hr>

<button class="btn btn-primary">Place Order</button>
<a href="cart" class="btn btn-secondary">Back to Cart</a>

</body>
</html>
