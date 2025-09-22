<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Thêm Tin Tức</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-4">
    <h2>Thêm Tin Tức Mới</h2>
    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>
    <form action="/Bai3/TinTucFormServlet" method="post">
        <div class="mb-3">
            <label for="tieuDe" class="form-label">Tiêu Đề</label>
            <input type="text" class="form-control" id="tieuDe" name="tieuDe" required>
        </div>
        <div class="mb-3">
            <label for="noiDung" class="form-label">Nội Dung</label>
            <textarea class="form-control" id="noiDung" name="noiDung" rows="4" required></textarea>
        </div>
        <div class="mb-3">
            <label for="lienKet" class="form-label">Liên Kết</label>
            <input type="text" class="form-control" id="lienKet" name="lienKet" required>
        </div>
        <div class="mb-3">
            <label for="ngayDang" class="form-label">Ngày Đăng</label>
            <input type="date" class="form-control" id="ngayDang" name="ngayDang" required>
        </div>
        <div class="mb-3">
            <label for="maDM" class="form-label">Mã Danh Mục</label>
            <input type="number" class="form-control" id="maDM" name="maDM" required>
        </div>
        <button type="submit" class="btn btn-success">Thêm Tin Tức</button>
        <a href="/Bai3/DanhSachTinTucServlet?maDM=1" class="btn btn-secondary">Quay lại</a>
    </form>
</div>
</body>
</html>
