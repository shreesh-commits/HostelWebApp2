package com.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.dao.HostelDAO;
import com.model.Student;

@WebServlet("/reportCriteria")
public class ReportCriteriaServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String type = request.getParameter("type");

        HostelDAO dao = new HostelDAO();
        List<Student> list = null;

        if ("pending".equals(type)) {
            list = dao.getStudentsWithPendingFees();
        }
        else if ("room".equals(type)) {
            String room = request.getParameter("room");
            list = dao.getStudentsByRoom(room);
        }
        else if ("date".equals(type)) {
            String from = request.getParameter("from");
            String to = request.getParameter("to");
            list = dao.getStudentsByDateRange(from, to);
        }

        request.setAttribute("students", list);
        request.getRequestDispatcher("report_result.jsp").forward(request, response);
    }
}