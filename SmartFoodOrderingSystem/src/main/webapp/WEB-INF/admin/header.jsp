<%@page import="com.smartfood.model.User"%>

<%
User user=(User)session.getAttribute("user");
%>

<div class="dashboard-header">

    <div class="profile">
        <img src="images/admin.jpg" alt="Admin">

        <div>
            <h3><%=user.getUsername()%></h3>
            <p>System Administrator</p>
        </div>
    </div>

</div>