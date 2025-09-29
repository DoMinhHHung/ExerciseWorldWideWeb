<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Trang chủ - Quản lý điện thoại</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 0;
            background-color: #f5f5f5;
        }
        .header {
            background-color: #fff;
            border-bottom: 2px solid #007bff;
            padding: 20px;
            text-align: center;
        }
        .logo h1 {
            color: #007bff;
            font-size: 2.5em;
            margin: 0;
        }
        .logo .subtitle {
            color: #666;
            font-size: 1.2em;
            margin: 5px 0;
        }
        .main-content {
            background-color: #fff;
            margin: 20px;
            padding: 30px;
            border: 1px solid #ddd;
            border-radius: 8px;
        }
        .welcome {
            text-align: center;
            margin-bottom: 30px;
        }
        .welcome h2 {
            color: #333;
            margin-bottom: 10px;
        }
        .welcome p {
            color: #666;
            font-size: 1.1em;
        }
        .menu-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
            gap: 20px;
            margin-top: 30px;
        }
        .menu-item {
            background-color: #fff;
            border: 2px solid #007bff;
            border-radius: 8px;
            padding: 20px;
            text-align: center;
            transition: all 0.3s ease;
            text-decoration: none;
            display: block;
        }
        .menu-item:hover {
            background-color: #007bff;
            color: white;
            transform: translateY(-2px);
            box-shadow: 0 4px 8px rgba(0,123,255,0.3);
        }
        .menu-item h3 {
            color: #007bff;
            margin: 0 0 10px 0;
            font-size: 1.3em;
        }
        .menu-item:hover h3 {
            color: white;
        }
        .menu-item p {
            color: #666;
            margin: 0;
            font-size: 0.9em;
        }
        .menu-item:hover p {
            color: #e6f2ff;
        }
        .menu-icon {
            font-size: 2em;
            margin-bottom: 10px;
            display: block;
        }
        .footer {
            background-color: #fff;
            border-top: 1px solid #007bff;
            padding: 15px;
            text-align: center;
            color: #007bff;
            margin-top: 20px;
        }
        .quick-links {
            background-color: #f8f9fa;
            padding: 20px;
            margin: 20px 0;
            border-radius: 8px;
            border-left: 4px solid #007bff;
        }
        .quick-links h4 {
            color: #007bff;
            margin-top: 0;
        }
        .quick-links a {
            display: inline-block;
            margin: 5px 10px 5px 0;
            padding: 8px 15px;
            background-color: #007bff;
            color: white;
            text-decoration: none;
            border-radius: 4px;
            font-size: 0.9em;
        }
        .quick-links a:hover {
            background-color: #0056b3;
        }
    </style>
</head>
<body>
    <div class="header">
        <div class="logo">
            <h1>fango™</h1>
            <div class="subtitle">HomePHONE</div>
        </div>
    </div>

    <div class="main-content">
        <div class="welcome">
            <h2>Chào mừng đến với Hệ thống Quản lý Điện thoại</h2>
            <p>Hệ thống quản lý thông tin điện thoại và nhà cung cấp</p>
        </div>

        <div class="menu-grid">
            <a href="${pageContext.request.contextPath}/form" class="menu-item">
                <span class="menu-icon">📱</span>
                <h3>Thêm điện thoại mới</h3>
                <p>Thêm thông tin điện thoại mới vào hệ thống</p>
            </a>

            <a href="${pageContext.request.contextPath}/listdt" class="menu-item">
                <span class="menu-icon">📋</span>
                <h3>Danh sách điện thoại</h3>
                <p>Xem tất cả điện thoại trong hệ thống</p>
            </a>

            <a href="${pageContext.request.contextPath}/QuanLyFormServlet" class="menu-item">
                <span class="menu-icon">⚙️</span>
                <h3>Quản lý điện thoại</h3>
                <p>Tìm kiếm và xóa điện thoại</p>
            </a>
        </div>

        <div class="quick-links">
            <h4>🔗 Liên kết nhanh theo nhà cung cấp:</h4>
            <a href="${pageContext.request.contextPath}/listdt?maNCC=NCC001">Apple (NCC001)</a>
            <a href="${pageContext.request.contextPath}/listdt?maNCC=NCC002">Samsung (NCC002)</a>
            <a href="${pageContext.request.contextPath}/listdt?maNCC=NCC003">Xiaomi (NCC003)</a>
            <a href="${pageContext.request.contextPath}/listdt?maNCC=NCC004">Oppo (NCC004)</a>
            <a href="${pageContext.request.contextPath}/listdt?maNCC=NCC005">Vivo (NCC005)</a>
        </div>

        <div class="quick-links">
            <h4>🎯 Chức năng khác:</h4>
            <a href="${pageContext.request.contextPath}/hello-servlet">Hello Servlet (Demo)</a>
        </div>
    </div>

    <div class="footer">
        Họ tên sinh viên – Mã sinh viên – Lớp | © 2025 fango™ HomePHONE
    </div>
</body>
</html>