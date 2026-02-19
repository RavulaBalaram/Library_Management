package library_managment;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/addbook")
public class AddBook extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doPost(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String bookName=req.getParameter("bookname");
		String author=req.getParameter("author");
		int pages=Integer.parseInt(req.getParameter("pages"));
		double price=Double.parseDouble(req.getParameter("price"));
		PrintWriter pw=resp.getWriter();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/library_managment?user=root && password=root");
			PreparedStatement ps=connection.prepareStatement("insert into books values(?,?,?,?,?)");
			ps.setInt(1, 0);
			ps.setString(2, bookName);
			ps.setString(3, author);
			ps.setInt(4, pages);
			ps.setDouble(5, price);
			int res=ps.executeUpdate();
			pw.println("<html><body>");
			if(res>=0) {
				pw.println("<h1>Book added Succesfully</h1>"
						+ "<a href='homepage' style='text-decoration: none'><button cursor:'pointer'>Back</button></a>"
						+ "");
				pw.println("</body></html>");
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
