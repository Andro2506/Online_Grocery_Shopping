<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    // Send everyone to the login page
    response.sendRedirect(request.getContextPath() + "/login");
%>
