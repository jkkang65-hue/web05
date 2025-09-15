package spms.servlets;

import java.io.IOException;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import spms.dao.MySqlMemberDao;

@WebServlet("/member/list")
public class MemberListServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	public void doGet(
			HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException
	{

		System.out.printf("debug> 1. MemberListServlet()\n\n\n");
		
		try {
			ServletContext sc = this.getServletContext();

			MySqlMemberDao memberDao = (MySqlMemberDao)sc.getAttribute("memberDao");
			
			request.setAttribute("members", memberDao.selectList());
			
			//response.setContentType("text/html; charset=UTF-8");
			
			//RequestDispatcher rd = request.getRequestDispatcher("/member/MemberList.jsp");
			//rd.include(request, response);
			request.setAttribute("viewUrl", "/member/MemberList.jsp");
		} catch (Exception e) {
			throw new ServletException(e);
			
			//request.setAttribute("error", e);
			//RequestDispatcher rd = request.getRequestDispatcher("/Error.jsp");
			
			//rd.forward(request, response);
		} 
	}
}