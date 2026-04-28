<%
String type = request.getParameter("type");
%>

<html>
<body>

<h2>Enter Details</h2>

<form action="reportCriteria" method="post">

<input type="hidden" name="type" value="<%=type%>">

<% if("room".equals(type)){ %>
Room Number: <input type="text" name="room"><br><br>
<% } %>

<% if("date".equals(type)){ %>
From: <input type="date" name="from"><br><br>
To: <input type="date" name="to"><br><br>
<% } %>

<input type="submit" value="Generate Report">

</form>

</body>
</html>