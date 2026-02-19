package library_managment;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/updatehr")
public class Hr_Update extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doGet(req, resp);
	}
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session=req.getSession();
		
		int id=(int)session.getAttribute("hrid");
		String email=(String)session.getAttribute("hremail");
		String name=(String)session.getAttribute("hrname");
		long number=(long)session.getAttribute("hrnumber");
		String password=(String)session.getAttribute("hrpassword");
		PrintWriter pw = resp.getWriter();

		pw.println("<!DOCTYPE html>");
		pw.println("<html>");
		pw.println("<head>");
		pw.println("<title>Librarian Details</title>");
		pw.println("<style>");
		pw.println("body {");
		pw.println("  background-color: #faf3e0;");
		pw.println("  font-family: Arial, sans-serif;");
		pw.println("  display: flex;");
		pw.println("  justify-content: center;");
		pw.println("  align-items: center;");
		pw.println("  height: 100vh;");
		pw.println("}");
		pw.println(".card {");
		pw.println("  background-color: #ffffff;");
		pw.println("  padding: 30px;");
		pw.println("  border-radius: 10px;");
		pw.println("  box-shadow: 0 4px 10px rgba(0,0,0,0.1);");
		pw.println("  width: 350px;");
		pw.println("}");
		pw.println(".card h2 {");
		pw.println("  text-align: center;");
		pw.println("  margin-bottom: 20px;");
		pw.println("}");
		pw.println(".row {");
		pw.println("  margin: 10px 0;");
		pw.println("}");
		pw.println(".label {");
		pw.println("  font-weight: bold;");
		pw.println("  color: #3e2723;");
		pw.println("}");
		pw.println(".btn { flex: 1; padding: 10px; margin:8px -3px; background-color: #3e2723; color: white; border: none; border-radius: 5px; cursor: pointer;"
				+ "margin-left:30%;}");
		pw.println(".btn:hover { background-color: #5d4037; }");
		pw.println("</style>");
		pw.println("</head>");
		pw.println("<body>");

		pw.println("<div class='card'>");
		pw.println("<h2>Librarian Details</h2>");
		pw.println("<form action='updatehrcon' method='post' ");
		pw.println("<div class='row'><span class='label'>ID:</span> <input type='text'  value='" + id + "' readonly='readonly'</div>");
		pw.println("<div class='row'><span class='label'>Name:</span> <input type='text' name='name' value='" + name + "'</div>");
		pw.println("<div class='row'><span class='label'>Email:</span> <input type='email' name='mail' value='" + email + "'</div>");
		pw.println("<div class='row'><span class='label'>Number:</span> <input type='tel' name='number' value='" + number + "'</div>");
		pw.println("<div class='row'><span class='label'>Password:</span> <input type='text'  name='pass' value='" + password + "'</div>");
		pw.println("<button class='btn'>Update</button>");
		pw.println("<a href='homepage'><button class='btn'>Back</button></a>");
		pw.println("</form></div>");

		pw.println("</body>");
		pw.println("</html>");
	}
}
