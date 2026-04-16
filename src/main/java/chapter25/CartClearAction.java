package chapter25;
 
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;
 
public class CartClearAction extends Action {
    public String execute(
        HttpServletRequest request, HttpServletResponse response
    ) throws Exception {
 
        HttpSession session = request.getSession();
        session.removeAttribute("cart");
 
        return "cart.jsp";
    }
}