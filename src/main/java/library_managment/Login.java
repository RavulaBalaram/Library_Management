package library_managment;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class Login extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String mail=req.getParameter("email");
		String password=req.getParameter("password");
		PrintWriter printWriter=resp.getWriter();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/library_managment?user=root && password=root");
			PreparedStatement ps=con.prepareStatement("select * from hr where email=? and password=?");
			ps.setString(1, mail);
			ps.setString(2, password);
			ResultSet res=ps.executeQuery();
			if(res.next()) {
				HttpSession session=req.getSession();
				session.setAttribute("hrid", res.getInt("id"));
				session.setAttribute("hremail", res.getString("email"));
				session.setAttribute("hrname", res.getString("name"));
				session.setAttribute("hrnumber", res.getLong("phone_number"));
				session.setAttribute("hrpassword", res.getString("password"));
				
				
				
				RequestDispatcher dispatcher=req.getRequestDispatcher("homepage");
				dispatcher.forward(req, resp);
				
			}
			else {
				printWriter.println("<html><body><h1 style='color:red'>Invalid Credentials!!!</h1></body></html>");
				RequestDispatcher dispatcher=req.getRequestDispatcher("login.html");
				dispatcher.include(req, resp);
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
