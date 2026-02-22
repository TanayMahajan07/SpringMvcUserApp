<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Index</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head>
<body>
    <div class="container">
        <h1>User App</h1>


        <form action ="user/register" >
            <button>Register</button>
        </form>

         <form action ="user/login">
                    <button>login</button>
         </form>

        <form action="<%=request.getContextPath()%>/user/userDetails" method="get">
            <button type="submit">Get User Detail</button>
            <input type="number" placeholder="Enter User Id" name="id">
        </form>
    </div>
</body>
</html>
