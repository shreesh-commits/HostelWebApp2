<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Student</title>
<style>
body{
    font-family: Arial;
    background:#f2f2f2;
}
.container{
    width:400px;
    margin:auto;
    margin-top:40px;
    background:white;
    padding:20px;
    border-radius:10px;
    box-shadow:0 0 10px gray;
}
input{
    width:100%;
    padding:10px;
    margin:8px 0;
}
button{
    width:100%;
    padding:10px;
    background:blue;
    color:white;
    border:none;
}
h2{
    text-align:center;
}
</style>
</head>
<body>

<div class="container">
<h2>Add Student</h2>
<%
String error = request.getParameter("error");
String msg = request.getParameter("msg");

if(error != null){
%>
<p style="color:red;"><%=error%></p>
<%
}

if("success".equals(msg)){
%>
<p style="color:green;">Student Added Successfully</p>
<%
}
%>

<form action="addStudent" method="post">

<input type="number" name="studentID" placeholder="Student ID" required>

<input type="text" name="studentName" placeholder="Student Name" required>

<input type="text" name="roomNumber" placeholder="Room Number" required>

<input type="date" name="admissionDate" required>

<input type="number" step="0.01" min="0" name="feesPaid" placeholder="Fees Paid" required>

<input type="number" step="0.01" min="0" name="pendingFees" placeholder="Pending Fees" required>

<button type="submit">Add Student</button>

</form>

</div>

</body>
</html>