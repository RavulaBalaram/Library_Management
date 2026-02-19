package library_managment;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/updatehrcon")
public class Hr_Update_Conform extends HttpServlet{

	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doPost(req, resp);
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session=req.getSession();
		int id=(int)session.getAttribute("hrid");
		
		String name=req.getParameter("name");
		String mail=req.getParameter("mail");
		
		long number=Long.parseLong(req.getParameter("number"));
		String pass=req.getParameter("pass");
		
		PrintWriter pw=resp.getWriter();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/library_managment?user=root && password=root");
			PreparedStatement ps=connection.prepareStatement("update hr set name=?,email=?,phone_number=?,password=? where id=?");
			ps.setString(1, name);
			ps.setString(2, mail);
			ps.setLong(3, number);
			ps.setString(4, pass);
			ps.setInt(5, id);
			int rs=ps.executeUpdate();
			
			session.setAttribute("hrid", id);
			session.setAttribute("hremail", mail);
			session.setAttribute("hrname", name);
			session.setAttribute("hrnumber", number);
			session.setAttribute("hrpassword", pass);
			
			
			if(rs>=0) {
				RequestDispatcher dispatcher=req.getRequestDispatcher("profile");
				dispatcher.forward(req, resp);
				
			}
			
			else {
				pw.println("<html><body><h1 style='color:red'>Something Went Wrong...");
				RequestDispatcher rd=req.getRequestDispatcher("profile");
				rd.include(req, resp);
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
