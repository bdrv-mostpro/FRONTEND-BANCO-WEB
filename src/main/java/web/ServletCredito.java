package web;

import datos.ClienteDao;
import datos.CreditoDao;
import datos.DetalleCreditoDao;
import dominio.Credito;
import dominio.DetalleCredito;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/ServletCredito")
public class ServletCredito extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion != null) {
            switch (accion) {
                case "nuevo":
                    this.mostrarFormulario(request, response);
                    break;
                case "verDetalle":
                    this.verDetalle(request, response);
                    break;
                case "eliminar":
                    this.eliminarCredito(request, response);
                    break;
                default:
                    this.accionDefault(request, response);
            }
        } else {
            this.accionDefault(request, response);
        }
    }

    private void accionDefault(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Credito> creditos = new CreditoDao().listar();
        HttpSession sesion = request.getSession();
        sesion.setAttribute("creditos", creditos);
        request.getRequestDispatcher("creditos.jsp").forward(request, response);
    }

    private void mostrarFormulario(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("clientes", new ClienteDao().listar());
        request.getRequestDispatcher("registrarcredito.jsp").forward(request, response);
    }

    private void verDetalle(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int credId = Integer.parseInt(request.getParameter("credId"));
        Credito credito = new CreditoDao().encontrar(new Credito(credId));
        double cuotaFija = calcularCuotaFija(
            credito.getCredValor(),
            credito.getCredTasa(),
            credito.getCredTiempo()
        );
        double interesTotal = (cuotaFija * credito.getCredTiempo()) - credito.getCredValor();
        List<DetalleCredito> detalles = new DetalleCreditoDao().listarPorCredito(credId);
        request.setAttribute("cuotaFija", String.format("%.2f", cuotaFija));
        request.setAttribute("interesTotal", String.format("%.2f", interesTotal));
        request.setAttribute("detalles", detalles);
        request.getRequestDispatcher("/WEB-INF/tablaamortizacion.jsp")
               .forward(request, response);
    }

    private void eliminarCredito(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int credId = Integer.parseInt(request.getParameter("credId"));
        new CreditoDao().eliminar(new Credito(credId));
        response.sendRedirect(request.getContextPath() + "/ServletCredito");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion != null) {
            switch (accion) {
                case "insertar":
                    this.insertarCredito(request, response);
                    break;
                default:
                    this.accionDefault(request, response);
            }
        } else {
            this.accionDefault(request, response);
        }
    }

    private void insertarCredito(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int credCliente = Integer.parseInt(request.getParameter("credCliente"));
        double credValor = Double.parseDouble(request.getParameter("credValor"));
        float credTasa = Float.parseFloat(request.getParameter("credTasa")) / 100;
        int credTiempo = Integer.parseInt(request.getParameter("credTiempo"));
        Date credFecha = new Date();

        Credito credito = new Credito(credCliente, credValor, credTasa, credTiempo, credFecha);
        int credId = new CreditoDao().insertarRetornandoId(credito);

        double cuotaFija = calcularCuotaFija(credValor, credTasa, credTiempo);

        List<DetalleCredito> detalles = generarTablaAmortizacion(
            credId, credValor, credTasa, credTiempo, cuotaFija
        );
        DetalleCreditoDao detalleDao = new DetalleCreditoDao();
        for (DetalleCredito detalle : detalles) {
            detalleDao.insertar(detalle);
        }

        double interesTotal = (cuotaFija * credTiempo) - credValor;

        request.setAttribute("cuotaFija", String.format("%.2f", cuotaFija));
        request.setAttribute("interesTotal", String.format("%.2f", interesTotal));
        request.setAttribute("detalles", detalles);
        request.getRequestDispatcher("/WEB-INF/tablaamortizacion.jsp")
               .forward(request, response);
    }

    // Fórmula: R = (A * i) / (1 - (1+i)^-n)
    private double calcularCuotaFija(double A, double i, int n) {
        return (A * i) / (1 - Math.pow(1 + i, -n));
    }

    private List<DetalleCredito> generarTablaAmortizacion(
            int credId, double A, double i, int n, double cuotaFija) {
        List<DetalleCredito> detalles = new ArrayList<>();
        double deudaTotal = A;
        for (int cuota = 1; cuota <= n; cuota++) {
            double interesMensual = deudaTotal * i;
            double capital = cuotaFija - interesMensual;
            deudaTotal = deudaTotal - capital;
            if (cuota == n) deudaTotal = 0;
            DetalleCredito detalle = new DetalleCredito(
                credId,
                cuota,
                cuotaFija,
                (float) interesMensual,
                (float) capital,
                deudaTotal,
                new Date()
            );
            detalles.add(detalle);
        }
        return detalles;
    }
}