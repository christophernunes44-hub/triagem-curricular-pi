import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// Mapeia a URL que o HTML vai chamar
@WebServlet("/receber-curriculo")
public class TriagemServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        
        // Recebe os dados enviados pelo formulário HTML
        String nome = request.getParameter("nome");
        String email = request.getParameter("email");
        String experiencia = request.getParameter("experiencia");

        // Lógica de Triagem (em desenvolvimento)
        try (PrintWriter out = response.getWriter()) {
            out.println("<html><body>");
            out.println("<h2>Candidatura recebida com sucesso!</h2>");
            out.println("<p>Obrigado, " + nome + ". Seus dados foram salvos para a triagem.</p>");
            out.println("</body></html>");
        }
    }
}
