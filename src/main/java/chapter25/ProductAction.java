package chapter25;
 
import java.util.List;

import bean.Product;
import dao.ProductDAO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;
 
public class ProductAction extends Action {
    public String execute(
        HttpServletRequest request, HttpServletResponse response
    ) throws Exception {
 
        HttpSession session = request.getSession();
 
        String keyword = request.getParameter("keyword");
        if (keyword == null) keyword = "";
 
        String minStr = request.getParameter("minPrice");
        String maxStr = request.getParameter("maxPrice");
 
        ProductDAO dao = new ProductDAO();
        List<Product> list;
 
        if ((minStr != null && !minStr.isEmpty()) || (maxStr != null && !maxStr.isEmpty())) {
            int minPrice = (minStr == null || minStr.isEmpty()) ? 0 : Integer.parseInt(minStr);
            int maxPrice = (maxStr == null || maxStr.isEmpty()) ? Integer.MAX_VALUE : Integer.parseInt(maxStr);
            list = dao.search(keyword, minPrice, maxPrice);
        } else {
            list = dao.search(keyword);
        }
 
        session.setAttribute("list", list);
 
        return "product.jsp";
    }
}