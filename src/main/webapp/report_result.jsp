<%@ page import="java.util.*,com.model.Student" %>

<html>
<body>

<h2>Report Result</h2>

<table border="1">
<tr>
<th>ID</th><th>Name</th><th>Room</th><th>Date</th><th>Paid</th><th>Pending</th>
</tr>

<%
List<Student> list = (List<Student>)request.getAttribute("students");

if(list == null || list.isEmpty()){
%>

<tr>
<td colspan="6">No data found</td>
</tr>

<%
} else {

for(Student s : list){
%>

<tr>
<td><%=s.getStudentID()%></td>
<td><%=s.getStudentName()%></td>
<td><%=s.getRoomNumber()%></td>
<td><%=s.getAdmissionDate()%></td>
<td><%=s.getFeesPaid()%></td>
<td><%=s.getPendingFees()%></td>
</tr>

<%
}
}
%>

</table>

</body>
</html>