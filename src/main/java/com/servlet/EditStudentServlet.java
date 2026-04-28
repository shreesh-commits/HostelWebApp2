package com.servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import com.dao.HostelDAO;
import com.model.Student;

@WebServlet("/editStudent")
public class EditStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        HostelDAO dao = new HostelDAO();
        Student s = dao.getStudentById(id);

        request.setAttribute("student", s);

        RequestDispatcher rd = request.getRequestDispatcher("/editstudent.jsp");
        rd.forward(request, response);
    }
}