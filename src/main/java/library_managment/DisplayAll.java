package library_managment;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/displayall")
public class DisplayAll extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doPost(req, resp);
	}
	
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		PrintWriter pw=resp.getWriter();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/library_managment?user=root && password=root");
			PreparedStatement ps=connection.prepareStatement("select * from books");
			ResultSet rs=ps.executeQuery();
			
			pw.println("<html><head></head><body>");
			pw.println("<h2>All Book Details</h2>");
			if(rs.next()) {
				pw.println("<button style='cursor:pointer' onclick='history.back()'>Back</button>");
				pw.println("<table border='1' style='border-collapse: collapse;'>");
				pw.println("<tr><th>Id</th><th>Name</th><th>Author</th><th>Pages</th><th>Cost</th><th>operations</th></tr>");
					
				do {
					int id1=rs.getInt("id");
					pw.println("<tr>");
				    pw.println("<td>"+id1+"</td>");
				    pw.println("<td>"+rs.getString("name")+"</td>");
				    pw.println("<td>"+rs.getString("author")+"</td>");
				    pw.println("<td>"+rs.getInt("pages")+"</td>");
				    pw.println("<td>"+rs.getDouble("cost")+"</td>");
				    pw.println("<td><a href='update?id="+id1+"'><button style='cursor:pointer'>Update</button></a>"
							+ "<a href='remove?id="+id1+"'><button style='cursor:pointer'>Delete</button> </a> </td>");
				    pw.println("</tr>");
					
					
				}while(rs.next());
				pw.println("</table>");
				pw.println("</body></html>");
			}
			else {
				pw.println("<body>");
				
				pw.println("<h1 style='color:red'>No data found</h1>"
						+ "<a href='homepage' style='text-decoration: none'><button cursor:'pointer'>Back</button></a>");
				
				pw.println("</body></html>");
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
