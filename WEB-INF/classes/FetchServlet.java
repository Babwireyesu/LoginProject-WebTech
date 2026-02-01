import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/FetchServlet")
public class FetchServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Capture the input from the 'searchQuery' field
        String userInput = request.getParameter("searchQuery");

        if (userInput != null && !userInput.trim().isEmpty()) {
            // 2. Use sendRedirect to go to Google
            // The 'q' parameter is what Google uses for search terms
            String googleUrl = "https://www.google.com/search?q=" + userInput.trim();
            response.sendRedirect(googleUrl);
        } else {
            // If the input is empty, just go to the Google homepage
            response.sendRedirect("https://www.google.com");
        }
    }
}