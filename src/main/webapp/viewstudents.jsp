<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*,com.model.Student" %>

<html>
<head>
<title>View Students</title>

<style>
body {
    font-family: 'Segoe UI', Arial;
    background: linear-gradient(to right, #e3f2fd, #ffffff);
    margin: 0;
    padding: 0;
}

.container {
    width: 80%;
    margin: 40px auto;
    background: white;
    padding: 25px;
    border-radius: 12px;
    box-shadow: 0 4px 15px rgba(0,0,0,0.2);
}

h2 {
    text-align: center;
    margin-bottom: 20px;
    color: #333;
}

.top-bar {
    text-align: right;
    margin-bottom: 15px;
}

.top-bar a {
    background: #007bff;
    color: white;
    padding: 8px 12px;
    margin-left: 5px;
    border-radius: 6px;
    text-decoration: none;
}

.top-bar a:hover {
    background: #0056b3;
}

table {
    width: 100%;
    border-collapse: collapse;
}

th {
    background: #007bff;
    color: white;
    padding: 12px;
}

td {
    padding: 10px;
    text-align: center;
}

tr:nth-child(even) {
    background-color: #f9f9f9;
}

a {
    text-decoration: none;
    padding: 6px 12px;
    border-radius: 6px;
    font-size: 14px;
}

.delete-btn {
    background: #dc3545;
    color: white;
}

.delete-btn:hover {
    background: #b52a37;
}

.edit-btn {
    background: #28a745;
    color: white;
}

.edit-btn:hover {
    background: #1e7e34;
}

.no-data {
    text-align: center;
    padding: 20px;
    color: #555;
    font-weight: bold;
}
</style>
</head>

<body>

<div class="container">

<h2>📋 Students List</h2>

<div class="top-bar">
    <a href="index.jsp">🏠 Home</a>
    <a href="studentadd.jsp">➕ Add Student</a>
</div>

<table>

<tr>
<th>ID</th>
<th>Name</th>
<th>Room</th>
<th>Date</th>
<th>Paid</th>
<th>Pending</th>
<th>Delete</th>
<th>Edit</th>
</tr>

<%
List<Student> list = (List<Student>)request.getAttribute("students");

if(list == null || list.isEmpty()){
%>

<tr>
<td colspan="8" class="no-data">No students found</td>
</tr>

<%
} else {

for(Student s : list){
%>

<tr>
<td><%= s.getStudentID() %></td>
<td><%= s.getStudentName() %></td>
<td><%= s.getRoomNumber() %></td>
<td><%= s.getAdmissionDate() %></td>
<td><%= s.getFeesPaid() %></td>
<td><%= s.getPendingFees() %></td>

<td>
<a class="delete-btn"
   href="<%=request.getContextPath()%>/deleteStudent?id=<%= s.getStudentID() %>"
   onclick="return confirm('Are you sure?')">
Delete
</a>
</td>

<td>
<a class="edit-btn"
   href="<%=request.getContextPath()%>/editStudent?id=<%=s.getStudentID()%>">
Edit
</a>
</td>

</tr>

<%
}
}
%>

</table>

</div>

</body>
</html>