package web;

import datos.CuentaDao;
import dominio.Cuenta;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/ServletCuenta")
public class ServletCuenta extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion != null) {
            switch (accion) {
                case "editar":
                    this.editarCuenta(request, response);
                    break;
                case "eliminar":
                    this.eliminarCuenta(request, response);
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
        List<Cuenta> cuentas = new CuentaDao().listar();
        System.out.println("cuentas = " + cuentas);
        HttpSession sesion = request.getSession();
        sesion.setAttribute("cuentas", cuentas);
        sesion.setAttribute("totalCuentas", cuentas.size());
        request.getRequestDispatcher("cuentas.jsp").forward(request, response);
    }

    private void editarCuenta(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int ctaId = Integer.parseInt(request.getParameter("ctaId"));
        Cuenta cuenta = new CuentaDao().encontrar(new Cuenta(ctaId));
        request.setAttribute("cuenta", cuenta);
        String jspEditar = "/WEB-INF/paginas/cuenta/editarCuenta.jsp";
        request.getRequestDispatcher(jspEditar).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion != null) {
            switch (accion) {
                case "insertar":
                    this.insertarCuenta(request, response);
                    break;
                case "modificar":
                    this.modificarCuenta(request, response);
                    break;
                default:
                    this.accionDefault(request, response);
            }
        } else {
            this.accionDefault(request, response);
        }
    }

    private void insertarCuenta(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int ctaCliente = Integer.parseInt(request.getParameter("ctaCliente"));
        String ctaTipo = request.getParameter("ctaTipo");
        String ctaNumero = request.getParameter("ctaNumero");
        Date ctaRegistro = new Date(); // fecha actual

        Cuenta cuenta = new Cuenta(ctaCliente, ctaTipo, ctaNumero, ctaRegistro);
        int registrosModificados = new CuentaDao().insertar(cuenta);
        System.out.println("registrosModificados = " + registrosModificados);

        this.accionDefault(request, response);
    }

    private void modificarCuenta(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int ctaId = Integer.parseInt(request.getParameter("ctaId"));
        int ctaCliente = Integer.parseInt(request.getParameter("ctaCliente"));
        String ctaTipo = request.getParameter("ctaTipo");
        String ctaNumero = request.getParameter("ctaNumero");
        Date ctaRegistro = new Date();

        Cuenta cuenta = new Cuenta(ctaId, ctaCliente, ctaTipo, ctaNumero, ctaRegistro);
        int registrosModificados = new CuentaDao().actualizar(cuenta);
        System.out.println("registrosModificados = " + registrosModificados);

        this.accionDefault(request, response);
    }

    private void eliminarCuenta(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int ctaId = Integer.parseInt(request.getParameter("ctaId"));
        Cuenta cuenta = new Cuenta(ctaId);
        int registrosModificados = new CuentaDao().eliminar(cuenta);
        System.out.println("registrosModificados = " + registrosModificados);

        this.accionDefault(request, response);
    }
}