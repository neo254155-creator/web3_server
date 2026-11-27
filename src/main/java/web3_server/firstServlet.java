package web3_server;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/faah")
public class firstServlet extends HttpServlet {
@Override
protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException {
	System.out.println("processing do get request");
}
@Override
protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException, IOException{
	String msg =req.getParameter("message");
	System.out.println("message:"+msg);
	
	//sending response to browser 
	res.setContentType("text/html");
	PrintWriter writer=res.getWriter();
	writer.print("<h1>Form Sbmitted</h1>");
	Date date=new Date(0);
	
	writer.print ("""
			<h2>Message: %s</h2>
                    <h3>Current date is:%s</h3>""".formatted(msg,date));

	
}

}