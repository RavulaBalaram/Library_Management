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

@WebServlet("/display")
public class DisplayById extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id=Integer.parseInt(req.getParameter("id"));
		
		PrintWriter pw=resp.getWriter();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/library_managment?user=root && password=root");
			PreparedStatement ps=connection.prepareStatement("select * from books where id=?");
			ps.setInt(1, id);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				int id1=rs.getInt(1);
				String name=rs.getString("name");
				String author=rs.getString("author");
				int pages=rs.getInt("pages");
				double cost=rs.getDouble("cost");
				
				
				pw.println("<html><body>"
						+ "<h2>Book Details</h2>"
						+ "<table border='1'>");
				pw.println("<tr><th>Id</th>"
						+ "<th>Name</th>"
						+ "<th>author</th>"
						+ "<th>Pages</th>"
						+ "<th>Cost</th>"
						+ "</tr>");
				pw.println("<tr>"
						+ "<td>"+id1+"</td>"
						+ "<td>"+name+"</td>"
						+ "<td>"+author+"</td>"
						+ "<td>"+pages+"</td>"
						+ "<td>"+cost+"</td>"
						+ "</tr>");
				
				pw.println("</table><a href='homepage'><button>Back</button></a></form></body></html>");
			}
			else {
				pw.println("<html><body><h1 style='color:red'>No data found");
				RequestDispatcher rd=req.getRequestDispatcher("displaybyid.html");
				rd.include(req, resp);
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}

