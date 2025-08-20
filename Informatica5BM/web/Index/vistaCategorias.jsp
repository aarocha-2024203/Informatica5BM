<%-- 
    Document   : vistacategoria
    Created on : 20/08/2025
    Author     : ESTUARDO AROCHA
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Dispositivos Perifericos - Gestión de Categorías</title>
        <link rel="icon" type="image/x-icon" href="Images/teclado.png">
        <link rel="stylesheet" href="Styles/index.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.6.0/css/all.min.css">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">
    </head>
    <body>
        <nav class="navbar navbar-expand-lg navbar-light bg-light">
            <div class="container">
                <a class="navbar-brand" href="index.html">Dispositivos Perifericos</a>
                <div class="collapse navbar-collapse">
                    <ul class="navbar-nav ms-auto">
                        <li class="nav-item">
                            <a class="nav-link" href="Controlador?menu=Producto&accion=Listar">Productos</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="Controlador?menu=Categoria&accion=Listar">Categorías</a>
                        </li>
                    </ul>
                </div>
            </div>
        </nav>

        <section class="container mt-4">
            <h2>Gestión de Categorías</h2>

            <!-- Mensajes de éxito o error -->
            <c:if test="${not empty mensaje}">
                <div class="alert alert-success">${mensaje}</div>
            </c:if>
            <c:if test="${not empty error}">
                <div class="alert alert-danger">${error}</div>
            </c:if>

            <!-- Formulario de búsqueda -->
            <form action="Controlador?menu=Categoria&accion=Buscar" method="post" class="mb-4">
                <div class="input-group">
                    <input type="text" name="txtBuscarId" class="form-control" placeholder="Buscar por código de categoría">
                    <button type="submit" class="btn btn-primary"><i class="fas fa-search"></i> Buscar</button>
                </div>
            </form>
            
            
                <!-- Tabla de categorías -->
                <table class="table table-striped">
                    <thead>
                        <tr>
                            <th>Código</th>
                            <th>Nombre</th>
                            <th>Descripción</th>
                            <th>Acciones</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="categoria" items="${categorias}">
                            <tr>
                                <td>${categoria.codigoCategoria}</td>
                                <td>${categoria.nombreCategoria}</td>
                                <td>${categoria.descripcionCategoria}</td>
                                <td>
                                    <a href="Controlador?menu=Categoria&accion=Editar&id=${categoria.codigoCategoria}" class="btn btn-warning btn-sm"><i class="fas fa-edit"></i> Editar</a>
                                    <a href="Controlador?menu=Categoria&accion=Eliminar&id=${categoria.codigoCategoria}" class="btn btn-danger btn-sm"><i class="fas fa-trash"></i> Eliminar</a>
                                </td>
                            </tr>
                        </c:forEach>
                        
                    </tbody>
                </table>

            <!-- Formularios para agregar/editar -->
            <div class="row">
                <!-- Formulario para agregar categoría -->
                <div class="col-md-6">
                    <h3>Agregar Categoría</h3>
                    <form action="Controlador?menu=Categoria&accion=Agregar" method="post">
                        <div class="mb-3">
                            <label class="form-label">Nombre</label>
                            <input type="text" name="txtNombreCategoria" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Descripción</label>
                            <textarea name="txtDescripcionCategoria" class="form-control" required></textarea>
                        </div>
                        <button type="submit" name="accion" value="Agregar" class="btn btn-primary"><i class="fas fa-plus"></i> Agregar</button>
                    </form>
                </div>

                <!-- Formulario para editar categoría -->
                <div class="col-md-6">
                    <h3>Editar Categoría</h3>
                    <form action="Controlador?menu=Categoria&accion=Actualizar" method="post">
                        <div class="mb-3">
                            <label class="form-label">Código</label>
                            <input type="number" name="txtCodigoCategoria" class="form-control" value="${categoria.codigoCategoria}" readonly>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Nombre</label>
                            <input type="text" name="txtNombreCategoria" class="form-control" value="${categoria.nombreCategoria}" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Descripción</label>
                            <textarea name="txtDescripcionCategoria" class="form-control" required>${categoria.descripcionCategoria}</textarea>
                        </div>
                        <button type="submit" class="btn btn-primary"><i class="fas fa-save"></i> Actualizar</button>
                    </form>
                </div>
            </div>
        </section>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js" integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz" crossorigin="anonymous"></script>
    </body>
</html>
