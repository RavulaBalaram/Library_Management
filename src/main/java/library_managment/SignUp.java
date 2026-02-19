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

@WebServlet("/sign")
public class SignUp extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		String name=req.getParameter("name");
		String mail=req.getParameter("email");
		long number=Long.parseLong(req.getParameter("number"));
		String password=req.getParameter("password");
		PrintWriter printWriter=resp.getWriter();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/library_managment?user=root && password=root");
			PreparedStatement ps=con.prepareStatement("insert into hr values(?,?,?,?,?)");
			ps.setInt(1, 0);
			ps.setString(2, name);
			ps.setString(3, mail);
			ps.setLong(4, number);
			ps.setString(5, password);
			int res=ps.executeUpdate();
			if(res>0) {
				RequestDispatcher dispatcher=req.getRequestDispatcher("login.html");
				dispatcher.forward(req, resp);
			}
			else {
				printWriter.println("<html><body><h1>Something Went Wrong try again...</h1></body></html>");
				RequestDispatcher dispatcher=req.getRequestDispatcher("signUp.html");
				dispatcher.include(req, resp);
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
