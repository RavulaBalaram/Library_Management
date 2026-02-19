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

@WebServlet("/updateconform")
public class UpdateConform extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id=Integer.parseInt(req.getParameter("id"));
		String name=req.getParameter("nm");
		String author=req.getParameter("at");
		int pages=Integer.parseInt(req.getParameter("pg"));
		double cost=Double.parseDouble(req.getParameter("ct"));
		HttpSession session=req.getSession();
		
		int id11=(int)session.getAttribute("id");
		
		PrintWriter pw=resp.getWriter();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/library_managment?user=root && password=root");
			PreparedStatement ps=connection.prepareStatement("update books set id=?,name=?,author=?,pages=?,cost=? where id=?");
			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setString(3, author);
			ps.setInt(4, pages);
			ps.setDouble(5, cost);
			ps.setInt(6, id11);
			int rs=ps.executeUpdate();
			//session.setAttribute("id", id);
			if(rs>=0) {
				pw.println("<html><body>");
				pw.println("<h1>Book Updated Succesfully</h1>"
						+ "<a href='homepage' style='text-decoration: none'><button cursor:'pointer'>Back</button></a>"
						+ "");
				pw.println("</body></html>");
				
//				resp.sendRedirect("displayall");
			}
			
			else {
				pw.println("<html><body><h1 style='color:red'>No data found");
				RequestDispatcher rd=req.getRequestDispatcher("updatebyid.html");
				rd.include(req, resp);
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
