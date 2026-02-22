<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Details</title>

<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">

</head>
<body>

<div class="container">

<h1>User Details</h1>

<table class="user-table">

<tr>
<th>ID</th>
<td>${user.id}</td>
</tr>

<tr>
<th>Full Name</th>
<td>${user.fullname}</td>
</tr>

<tr>
<th>Address</th>
<td>${user.address}</td>
</tr>

<tr>
<th>Mobile</th>
<td>${user.mobile}</td>
</tr>

<tr>
<th>Username</th>
<td>${user.username}</td>
</tr>

</table>

<div class="btn-area">
<a href="/index.html" class="btn">Home</a>
</div>

</div>

</body>
</html>