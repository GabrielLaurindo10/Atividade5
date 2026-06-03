package controller;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/curso")
public class CursoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {
            String idioma = "pt";
            Cookie[] cookies = request.getCookies();
            if (cookies != null) {
                for (Cookie cookie : cookies) {
                    if ("idiomaPreferido".equals(cookie.getName())) {
                        idioma = cookie.getValue();
                        break;
                    }
                }
            }
            response.setContentType("text/html");
            if ("en".equals(idioma)) {
                response.getWriter().println("<h2>Welcome!</h2>");
            } else if ("es".equals(idioma)) {
                response.getWriter().println("<h2>¡Bienvenido!</h2>");
            } else {
                response.getWriter().println("<h2>Bem-vindo!</h2>");
            }
        }
    }