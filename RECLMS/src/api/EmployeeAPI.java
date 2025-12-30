package api;

import dao.EmployeeDAO;
import dto.EmployeeDTO;
import com.google.gson.Gson;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class EmployeeAPI extends HttpServlet {
    private EmployeeDAO employeeDAO;
    private Gson gson;

    @Override
    public void init() throws ServletException {
        employeeDAO = new EmployeeDAO();
        gson = new Gson();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String empCode = request.getParameter("empCode");
        response.setContentType("application/json");

        HttpSession session=request.getSession();
        String sessionEmpCode=(String)session.getAttribute("empno");
        
        System.out.println("Parameter :"+empCode +" Session: "+sessionEmpCode);

        if(!empCode.equalsIgnoreCase(sessionEmpCode)) {
         	System.out.println("Validation failed ");
        	response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
               response.getWriter().write("{\"error\":\"Unautherise Access\"}");
               return;
               
        }
        
        
        
        
        try {
            if (empCode != null && !empCode.isEmpty()) {
                EmployeeDTO employee = employeeDAO.getEmployeeById(empCode);
                response.getWriter().write(gson.toJson(employee));
            } else {
                List<EmployeeDTO> employees = employeeDAO.getAllEmployees();
                response.getWriter().write(gson.toJson(employees));
            }
        } catch (SQLException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\":\"Failed to fetch employee data\"}");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        EmployeeDTO empDTO = gson.fromJson(request.getReader(), EmployeeDTO.class);
        boolean success = employeeDAO.insertEmployee(empDTO);

        response.setContentType("application/json");
        if (success) {
            response.getWriter().write("{\"message\":\"Employee inserted successfully\"}");
        } else {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\":\"Failed to insert employee\"}");
        }
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) throws IOException {
        EmployeeDTO empDTO = gson.fromJson(request.getReader(), EmployeeDTO.class);
        boolean success = employeeDAO.updateEmployee(empDTO);

        response.setContentType("application/json");
        if (success) {
            response.getWriter().write("{\"message\":\"Employee updated successfully\"}");
        } else {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\":\"Failed to update employee\"}");
        }
    }
}