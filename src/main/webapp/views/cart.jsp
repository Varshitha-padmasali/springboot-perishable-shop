<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<h2>My Cart</h2>
<hr>

<c:forEach var="entry" items="${cart}">
    <h4>${entry.key.name}</h4>
    <p>Price: ₹ ${entry.key.price}</p>
    <p>Description: ${entry.key.description}</p>

    <p>
        Quantity:
        <a href="decrease?productId=${entry.key.id}">−</a>
        ${entry.value}
        <a href="increase?productId=${entry.key.id}">+</a>
    </p>

    <a href="remove?productId=${entry.key.id}" style="color:red;">Remove</a>
    <hr>
</c:forEach>

<h3>Total Price: ₹ ${total}</h3>

<a href="/">⬅ Back to Shop</a>
<a href="checkout" class="btn btn-success btn-lg">
    Checkout
</a>
