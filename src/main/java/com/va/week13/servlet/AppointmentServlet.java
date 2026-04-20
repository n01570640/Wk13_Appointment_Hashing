package com.va.week13.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.va.week13.dao.AppointmentDao;
import com.va.week13.dao.Sha256Hashing;
import com.va.week13.model.Appointment;

/**
 * Servlet implementation class AppointmentServlet
 * 
 * Controller servlet for the appointment form. Recieves form post,
 *  hashes all fields with SHA-256, and saves to DB via DAO
 */
@WebServlet("/AppointmentServlet")
public class AppointmentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private AppointmentDao apptDao;
	
	public void init() {
		apptDao = new AppointmentDao();
	}
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AppointmentServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		//hashing instance
		Sha256Hashing hasher = new Sha256Hashing();
		
		//grab from values 
		String pname = request.getParameter("pname");
		String phone = request.getParameter("phone");
		String email = request.getParameter("email");
		String symptoms = request.getParameter("symptoms");
		String apptDate = request.getParameter("apptDate");
		String department = request.getParameter("department");
		String gender = request.getParameter("gender");
		String apptTime = request.getParameter("apptTime");
		
		//hash every field and store
		String hashedPname = hasher.getSha256(pname);
		String hashedPhone = hasher.getSha256(phone);
		String hashedEmail = hasher.getSha256(email);
		String hashedSymptoms = hasher.getSha256(symptoms);
		String hashedApptDate = hasher.getSha256(apptDate);
		String hashedDepartment = hasher.getSha256(department);
		String hashedGender = hasher.getSha256(gender);
		String hashedApptTime = hasher.getSha256(apptTime);
		
		//build the appointment object with hashed values
		Appointment appt = new Appointment();
		appt.setPname(hashedPname);
		appt.setPhone(hashedPhone);
		appt.setEmail(hashedEmail);
		appt.setSymptoms(hashedSymptoms);
		appt.setApptDate(hashedApptDate);
		appt.setDepartment(hashedDepartment);
		appt.setGender(hashedGender);
		appt.setApptTime(hashedApptTime);
		
		//save to db
		try {
			int result = apptDao.registerAppointment(appt);
			System.out.println("Rows inserted: " + result);
		} catch (Exception e) {
			e.printStackTrace();
		}

		//redirect to confirmation page
		response.sendRedirect("AppointmentConfirmation.jsp");
	}

}
