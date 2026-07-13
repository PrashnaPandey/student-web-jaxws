package com.nist.Studentweb.controller;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.nist.Studentweb.databaseconnection.DatabaseConnection;
import com.nist.Studentweb.model.Student;

/**
 * Servlet implementation class StudentController
 */
@WebServlet("/StudentController")
public class StudentController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public StudentController() {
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
		 String name=request.getParameter("name");
         String email=request.getParameter("email");
         String password=request.getParameter("password");
         String gender=request.getParameter("gender");
         String country=request.getParameter("country");
         
         Student student = new Student();
         student.setName(name);
         student.setEmail(email);
         student.setPassword(password);
         student.setGender(gender);
         student.setCountry(country);
         saveStudent(student);
         System.out.println("added");
		doGet(request, response);
	}
	public void saveStudent(Student student) {
		String sql = "insert into student(name,email,password,gender)values(?,?,?,?)";
		try {
			PreparedStatement ps= DatabaseConnection.getConnection().prepareStatement(sql);
			ps.setString(1, student.getName());
			ps.setString(2, student.getEmail());
			ps.setString(3, student.getPassword());
			ps.setString(4, student.getGender());
			//ps.setString(5, student.getCountry());
			
			ps.executeUpdate();
			
			
		}catch(Exception ex) {
			System.out.println(ex);
		}
		
		
		
		
	}
	
	public List<Student> getStudentList(){
		List<Student> studentList= new ArrayList<Student>();
		String sql="select * from student";
		try {
			PreparedStatement ps=DatabaseConnection.getConnection().prepareStatement(sql);
			ResultSet rs= ps.executeQuery();
			while(rs.next()) {
				int id=rs.getInt("id"); //1
				String name=rs.getString("name"); // "prash"
				String email=rs.getString("email");// prashna@gmail.com
				String password=rs.getString("password"); //1234
				String gender=rs.getString("gender"); // "female"
				
				Student s1= new Student();
				s1.setId(id);
				s1.setName(name);
				s1.setGender(gender);
				s1.setEmail(email);
				s1.setPassword(password);
				studentList.add(s1);
				
			}
			
		}catch(Exception ex) {
			System.out.println(ex);
		}
		return studentList;
		
	}

}
