package library_managment;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/homepage")
public class Homepage extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doPost(req, resp);
	}
	
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session=req.getSession();
		String name=(String)session.getAttribute("hrname");
		
		PrintWriter pw = resp.getWriter();

		pw.println("<!DOCTYPE html>");
		pw.println("<html>");
		pw.println("<head>");
		pw.println("<meta charset=\"UTF-8\">");
		pw.println("<title>Home Page</title>");
		pw.println("</head>");

		pw.println("<style>");
		pw.println("body {");
		pw.println("    background-color: #faf3e0;");
		pw.println("}");
		pw.println("body h1 {");
		pw.println("    display: flex;");
		pw.println("    justify-content: center;");
		pw.println("}");
		pw.println("#forms {");
		pw.println("    display: flex;");
		pw.println("    justify-content: center;");
		pw.println("    align-items: center;");
		pw.println("    padding-top: 100px;");
		pw.println("    flex-direction: column;");
		pw.println("    gap: 20px;");
		pw.println("}");
		pw.println("button {");
		pw.println("    width: 150px;");
		pw.println("    height: 50px;");
		pw.println("    cursor: pointer;");
		pw.println("}");
		pw.println("nav {");
		pw.println("    background-color: #d4a373;");
		pw.println("    color: black;");
		pw.println("    display: flex;");
		pw.println("    align-items: center;");
		pw.println("    justify-content: space-around;");
		pw.println("}");
		pw.println("#head {");
		pw.println("    text-align: center;");
		pw.println("    font-size: 30px;");
		pw.println("    font-weight: bold;");
		pw.println("}");
		pw.println("a {");
		pw.println("    color: black;");
		pw.println("    font-size: 20px;");
		pw.println("    font-weight: 300;");
		pw.println("    text-decoration: none;");
		pw.println("}");
		pw.println("</style>");

		pw.println("<body>");
		pw.println("<html><body><h1 style='color:green'>Hi "+name+"...</h1></body></html>");
		pw.println("<nav>");
		pw.println("    <a href='profile'>Profile</a>");
		pw.println("    <p id='head'>Welcome to the Library</p>");
		pw.println("    <a href='logout'>Logout</a>");
		pw.println("</nav>");

		pw.println("<div id='forms'>");

		pw.println("    <a href='addbook.html'><button>Add Book</button></a>");
		pw.println("    <a href='displaybyid.html'><button>Display Book by Id</button></a>");
		pw.println("    <a href='removebyid.html'><button>Remove Book by Id</button></a>");
		pw.println("    <a href='updatebyid.html'><button>Update Book by Id</button></a>");
		pw.println("    <a href='displayall'><button>Display All</button></a>");

		pw.println("</div>");

		pw.println("</body>");
		pw.println("</html>");

	}
}
