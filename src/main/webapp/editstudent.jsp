<%@ page import="com.model.Student" %>

<%
Student s = (Student)request.getAttribute("student");
%>

<html>
<body>

<h2>Edit Student</h2>

<form action="<%=request.getContextPath()%>/updateStudent" method="post">

ID: <input type="number" name="studentID" value="<%=s.getStudentID()%>" readonly><br><br>

Name: <input type="text" name="studentName" value="<%=s.getStudentName()%>"><br><br>

Room: <input type="text" name="roomNumber" value="<%=s.getRoomNumber()%>"><br><br>

Date: <input type="date" name="admissionDate" value="<%=s.getAdmissionDate()%>"><br><br>

Paid: <input type="number" step="0.01" name="feesPaid" value="<%=s.getFeesPaid()%>"><br><br>

Pending: <input type="number" step="0.01" name="pendingFees" value="<%=s.getPendingFees()%>"><br><br>

<input type="submit" value="Update Student">

</form>

</body>
</html>