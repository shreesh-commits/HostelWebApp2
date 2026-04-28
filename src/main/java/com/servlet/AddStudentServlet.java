package com.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.HostelDAO;
import com.model.Student;

@WebServlet("/addStudent")
public class AddStudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int id = Integer.parseInt(request.getParameter("studentID"));
            String name = request.getParameter("studentName");
            String room = request.getParameter("roomNumber");
            String date = request.getParameter("admissionDate");
            double paid = Double.parseDouble(request.getParameter("feesPaid"));
            double pending = Double.parseDouble(request.getParameter("pendingFees"));

            // ✅ VALIDATION
            if(name == null || name.trim().isEmpty()){
                response.sendRedirect("studentadd.jsp?error=Name required");
                return;
            }

            if(room == null || room.trim().isEmpty()){
                response.sendRedirect("studentadd.jsp?error=Room required");
                return;
            }

            if(date == null || date.trim().isEmpty()){
                response.sendRedirect("studentadd.jsp?error=Date required");
                return;
            }

            if(paid < 0 || pending < 0){
                response.sendRedirect("studentadd.jsp?error=Fees cannot be negative");
                return;
            }

            // ✅ INSERT
            Student s = new Student(id, name, room, date, paid, pending);

            HostelDAO dao = new HostelDAO();
            dao.addStudent(s);

            response.sendRedirect("studentadd.jsp?msg=success");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("studentadd.jsp?error=Something went wrong");
        }
    }
}