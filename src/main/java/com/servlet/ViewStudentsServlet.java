package com.servlet;

import java.io.IOException;
import java.util.List;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.dao.HostelDAO;
import com.model.Student;

@WebServlet("/viewStudents")
public class ViewStudentsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
    HttpServletResponse response)
    throws ServletException, IOException {

        HostelDAO dao = new HostelDAO();

        List<Student> list = dao.getAllStudents();

        request.setAttribute("students", list);

        RequestDispatcher rd =
        request.getRequestDispatcher("viewstudents.jsp");

        rd.forward(request, response);
    }
}