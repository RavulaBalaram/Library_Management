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

@WebServlet("/remove")
public class RemoveBookById extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id=Integer.parseInt(req.getParameter("id"));
		
		PrintWriter pw=resp.getWriter();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/library_managment?user=root && password=root");
			PreparedStatement ps=connection.prepareStatement("delete from books where id=?");
			ps.setInt(1, id);
			int rs=ps.executeUpdate();
			pw.println("<html><body>");

			if(rs>=0) {
				pw.println("<h1>Book Deleted Succesfully</h1>"
						+ "<a href='homepage' style='text-decoration: none'><button cursor: pointer;>Back</button></a>"
						+ "");
				pw.println("</body></html>");
				
//				resp.sendRedirect("displayall");
			}
			else {
				pw.println("<html><body><h1 style='color:red'>No data found");
				RequestDispatcher rd=req.getRequestDispatcher("removebyid.html");
				rd.include(req, resp);
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
