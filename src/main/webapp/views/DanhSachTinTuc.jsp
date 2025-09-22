<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Danh Sách Tin Tức</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-4">
    <h2>Danh Sách Tin Tức</h2>
    <a href="/Bai3/TinTucFormServlet" class="btn btn-primary mb-3">Thêm Tin Tức</a>
    <table class="table table-bordered table-striped">
        <thead>
        <tr>
            <th>Mã Tin</th>
            <th>Tiêu Đề</th>
            <th>Nội Dung</th>
            <th>Ngày Đăng</th>
            <th>Mã Danh Mục</th>
            <th>Hành Động</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="tt" items="${tinTucList}">
            <tr>
                <td>${tt.maTin}</td>
                <td>${tt.tieuDe}</td>
                <td>${tt.noiDung}</td>
                <td>${tt.ngayDang}</td>
                <td>${tt.maDM}</td>
                <td>
                    <form action="/Bai3/QuanLyFormServlet" method="post" style="display:inline;">
                        <input type="hidden" name="maTin" value="${tt.maTin}" />
                        <button type="submit" class="btn btn-danger btn-sm">Xóa</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>
