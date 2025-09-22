<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%> <%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
  <head>
    <title>Cart Page</title>
    <link
      rel="stylesheet"
      href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.2.3/css/bootstrap.min.css"
      integrity="sha512-SbiR/eusphKoMVVXysTKG/7VseWii+Y3FdHrt0EpKgpToZeemhqHeZeLWLhJutz/2ut2Vw1uQEj2MbRF+TVBUA=="
      crossorigin="anonymous"
      referrerpolicy="no-referrer"
    />
    <style>
      body {
        display: flex;
        flex-direction: column;
        min-height: 100vh;
      }
      .table_center {
        margin-left: auto;
        margin-right: auto;
        width: 80%;
      }
    </style>
  </head>
  <body>
    <header>
      <nav
        class="navbar navbar-expand-md navbar-dark"
        style="background-color: tomato; padding-left: 100px"
      >
        <div class="navbar-brand">
          <a href="<%=request.getContextPath()%>" class="nav-link"
            >Sample Shopping</a
          >
        </div>
      </nav>
    </header>
    <div class="row">
      <div class="container">
        <h3 class="text-center">Shopping Carts</h3>
        <hr />
        <br />
        <table class="table table-striped table_center">
          <thead class="alert alert-info">
            <tr>
              <th>Option</th>
              <th>Id</th>
              <th>Name</th>
              <th>Price</th>
              <th>Quantity</th>
              <th>Sub Total</th>
            </tr>
          </thead>
          <c:set var="total" value="0" />
          <c:choose>
            <c:when test="${empty sessionScope.cart}">
              <tr>
                <td colspan="6" class="text-center">
                  Cart is currently empty -
                </td>
              </tr>
            </c:when>
            <c:otherwise>
              <c:forEach var="item" items="${sessionScope.cart}">
                <c:set
                  var="sub"
                  value="${item.product.price * item.quantity}"
                />
                <c:set var="total" value="${total + sub}" />
                <tr>
                  <td>
                    <a
                      href="${pageContext.request.contextPath}/cart?action=remove&id=${item.product.id}"
                      onclick="return confirm('Are you sure?')"
                      >Remove</a
                    >
                  </td>
                  <td>${item.product.id}</td>
                  <td>${item.product.name}</td>
                  <td>${item.product.price}</td>
                  <td>${item.quantity}</td>
                  <td>${sub}</td>
                </tr>
              </c:forEach>
              <tr>
                <td colspan="5">Total</td>
                <td>${total}</td>
              </tr>
            </c:otherwise>
          </c:choose>
        </table>
        <br />
        <h6 class="text-center">
          <a href="${pageContext.request.contextPath}/products"
            >Continue Shopping</a
          >
        </h6>
      </div>
    </div>
  </body>
</html>
