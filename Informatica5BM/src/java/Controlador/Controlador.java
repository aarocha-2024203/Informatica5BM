package Controlador;

import com.Informatica5BM.modelo.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "Controlador", urlPatterns = {"/Controlador"})
public class Controlador extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String menu = request.getParameter("menu");
        String accion = request.getParameter("accion");
        CategoriasDAO categoriasDAO = new CategoriasDAO();
        ProductosDAO productosDAO = new ProductosDAO();
        if (menu.equals("Principal")) {
            request.getRequestDispatcher("index.jsp").forward(request, response);
            return;
        } else if (menu.equals("Categoria")) {
            switch (accion) {
                case "Listar":
                    List<Categorias> listaCategorias = categoriasDAO.listar();
                    request.setAttribute("categorias", listaCategorias);
                     break;
                case "Buscar":
                    String codigoCat = request.getParameter("txtBuscarId");
                    List<Categorias> listaCategoriasB = new ArrayList<>();
                    if (codigoCat != null && !codigoCat.trim().isEmpty()) {
                        try {
                            int codigoC = Integer.parseInt(codigoCat);
                            Categorias categoriaEncontrada = categoriasDAO.buscar(codigoC);
                            if (categoriaEncontrada != null) {
                                listaCategoriasB.add(categoriaEncontrada);
                            } else {
                                request.setAttribute("error", "Categoría no encontrada");
                            }
                        } catch (NumberFormatException e) {
                            request.setAttribute("error", "ID de Categoría inválido");
                        }
                    } else {
                        listaCategoriasB = categoriasDAO.listar();
                    }
                    request.setAttribute("categorias", listaCategoriasB);
                    request.getRequestDispatcher("/Index/vistaCategorias.jsp").forward(request, response);
                    break;
                case "Agregar":
                    String nombreCategoria = request.getParameter("txtNombreCategoria");
                    String descripcionCategoria = request.getParameter("txtDescripcionCategoria");
                    Categorias categorias = new Categorias();
                    categorias.setNombreCategoria(nombreCategoria);
                    categorias.setDescripcionCategoria(descripcionCategoria);
                    int resultado = categoriasDAO.agregar(categorias);
                    if (resultado > 0) {
                        request.setAttribute("mensaje", "Categoria agregada");
                    } else {
                        request.setAttribute("error", "Error al agregar la categoría");

                    }
                    request.setAttribute("categorias", categoriasDAO.listar());
                    request.getRequestDispatcher("/Index/vistaCategorias.jsp").forward(request, response);
                    return;
                case "Editar":
                    int idEditar = Integer.parseInt(request.getParameter("id"));
                    Categorias categoriaEditar = categoriasDAO.buscar(idEditar);
                    request.setAttribute("categoria", categoriaEditar);
                    request.setAttribute("categorias", categoriasDAO.listar());
                    request.getRequestDispatcher("/Index/vistaCategorias.jsp").forward(request, response);
                    break;
                case "Actualizar":
                    int codigoCategoria = Integer.parseInt(request.getParameter("txtCodigoCategoria"));
                    String nuevoNombreCategoria = request.getParameter("txtNombreCategoria");
                    String nuevaDescripcionCategoria = request.getParameter("txtDescripcionCategoria");
                    Categorias ct = new Categorias();
                    ct.setCodigoCategoria(codigoCategoria);
                    ct.setNombreCategoria(nuevoNombreCategoria);
                    ct.setDescripcionCategoria(nuevaDescripcionCategoria);
                    int filasActualizadas = categoriasDAO.actualizar(ct);
                    if (filasActualizadas > 0) {
                        request.setAttribute("mensaje", "Categoria Actualizada");

                    } else {
                        request.setAttribute("error", "Error al actualizar la categoría");
                    }
                    request.setAttribute("categorias", categoriasDAO.listar());
                    request.getRequestDispatcher("/Index/vistaCategorias.jsp").forward(request, response);
                    return;
                case "Eliminar":
                    String idEliminar = request.getParameter("id");
                    if (idEliminar != null && !idEliminar.trim().isEmpty()) {
                        try {
                            int codigo = Integer.parseInt(idEliminar);
                            int res = categoriasDAO.eliminar(codigo);
                            if (res > 0) {
                                request.setAttribute("mensaje", "Categoría eliminada exitosamente");
                            } else {
                                request.setAttribute("error", "Error al eliminar la categoría");
                            }
                        } catch (NumberFormatException e) {
                            request.setAttribute("error", "ID de categoría inválido");
                        }
                        request.setAttribute("categorias", categoriasDAO.listar());
                        response.sendRedirect("Controlador?menu=Categoria&accion=Listar");
                        return;
                    }
                    break;
                default:
                    request.setAttribute("error", "Acción no reconocida para Categoría");
            }
            request.getRequestDispatcher("/Index/vistaCategorias.jsp").forward(request, response);
        } else if (menu.equals("Producto")) {
            switch (accion) {
                case "Listar":
                    List<Productos> listaProductos = productosDAO.listar();
                    request.setAttribute("productos", listaProductos);
                    break;
                case "Buscar":
                    String codigoProducto = request.getParameter("txtBuscarId");
                    List<Productos> listaProductoBuscado = new ArrayList<>();
                    if (codigoProducto != null && !codigoProducto.trim().isEmpty()) {
                        try {
                            int codigoP = Integer.parseInt(codigoProducto);
                            Productos productoEncontrado = productosDAO.buscar(codigoP);
                            if (productoEncontrado != null) {
                                listaProductoBuscado.add(productoEncontrado);
                            } else {
                                request.setAttribute("error", "Producto no encontrado");
                            }
                        } catch (NumberFormatException e) {
                            request.setAttribute("error", "ID de producto inválido");
                        }
                    } else {
                        listaProductoBuscado = productosDAO.listar();
                    }
                    request.setAttribute("productos", listaProductoBuscado);
                    request.getRequestDispatcher("/Index/vistaProductos.jsp").forward(request, response);
                    break;
                case "Agregar":
                    String nombreProducto = request.getParameter("txtNombreProducto");
                    // Corrected parameter name
                    String descripcionProducto = request.getParameter("txtDescripcionProducto");
                    // Corrected parameter name
                    String precioProducto = request.getParameter("txtPrecioProducto");
                    // Corrected parameter name
                    String stockProducto = request.getParameter("txtStock");
                    String codigoCategoria = request.getParameter("txtCodigoCategoria");

                    try {
                        double precioProductoC = Double.parseDouble(precioProducto);
                        int stockProductoC = Integer.parseInt(stockProducto);
                        int codigoCategoriaC = Integer.parseInt(codigoCategoria);

                        Productos productos = new Productos();
                        productos.setNombreProducto(nombreProducto);
                        productos.setDescripcionProducto(descripcionProducto);
                        productos.setPrecioProducto(precioProductoC);
                        productos.setStock(stockProductoC);
                        productos.setCodigoCategoria(codigoCategoriaC);

                        int resultado = productosDAO.agregar(productos);
                        if (resultado > 0) {
                            request.setAttribute("mensaje", "Producto agregado exitosamente");
                        } else {
                            request.setAttribute("error", "Error al agregar el producto");
                        }
                    } catch (NumberFormatException e) {
                        request.setAttribute("error", "Datos inválidos para precio, stock o código de categoría");
                    }
                    request.getRequestDispatcher("/Index/vistaProductos.jsp").forward(request, response);
                    break;
                case "Editar":
                    int idEditar = Integer.parseInt(request.getParameter("id"));
                    Productos productoEditar = productosDAO.buscar(idEditar);
                    request.setAttribute("producto", productoEditar);
                    request.setAttribute("productos", productosDAO.listar());
                    request.getRequestDispatcher("/Index/vistaProductos.jsp").forward(request, response);
                    break;
                case "Actualizar":
                    int codigo = Integer.parseInt(request.getParameter("txtCodigoProducto"));
                    String nuevoNombre = request.getParameter("txtNombreProducto");
                    // Corrected parameter name
                    String nuevaDescripcion = request.getParameter("txtDescripcionProducto");

                    try {
                        // Corrected parameter names
                        double nuevoPrecio = Double.parseDouble(request.getParameter("txtPrecioProducto"));
                        int nuevoStock = Integer.parseInt(request.getParameter("txtStock"));
                        int nuevoCodCat = Integer.parseInt(request.getParameter("txtCodigoCategoria"));

                        Productos productos = new Productos();
                        productos.setCodigoProducto(codigo);
                        productos.setNombreProducto(nuevoNombre);
                        productos.setDescripcionProducto(nuevaDescripcion);
                        productos.setPrecioProducto(nuevoPrecio);
                        productos.setStock(nuevoStock);
                        productos.setCodigoCategoria(nuevoCodCat);

                        // Corrected method call: use actualizar() instead of agregar()
                        int resultado = productosDAO.actualizar(productos);
                        if (resultado > 0) {
                            request.setAttribute("mensaje", "Producto actualizado exitosamente");
                        } else {
                            request.setAttribute("error", "Error al actualizar el producto");
                        }
                    } catch (NumberFormatException e) {
                        request.setAttribute("error", "Datos inválidos para precio, stock o código de categoría");
                    }
                    request.setAttribute("productos", productosDAO.listar());
                    request.getRequestDispatcher("/Index/vistaProductos.jsp").forward(request, response);
                    break;

                case "Eliminar":
                    String idEliminar = request.getParameter("id");
                    if (idEliminar != null && !idEliminar.trim().isEmpty()) {
                        try {
                            int codigoEliminar = Integer.parseInt(idEliminar);
                            int resultado = productosDAO.eliminar(codigoEliminar);
                            if (resultado > 0) {
                                request.setAttribute("mensaje", "Producto eliminado exitosamente");
                            } else {
                                request.setAttribute("error", "Error al eliminar el producto");
                            }
                        } catch (NumberFormatException e) {
                            request.setAttribute("error", "ID de producto inválido");
                        }
                        response.sendRedirect("Controlador?menu=Producto&accion=Listar");
                        return;
                    }
                    break;
                default:
                    request.setAttribute("error", "Acción no reconocida para Producto");
            }
            request.getRequestDispatcher("/Index/vistaProductos.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "Menú no reconocido");
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Controlador para gestión de Categorías y Productos";
    }
}
