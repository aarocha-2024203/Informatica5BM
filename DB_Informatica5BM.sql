Drop Database If Exists DB_Informatica5BM;
Create Database DB_Informatica5BM;
Use DB_Informatica5BM;

Create Table Categorias(
    codigoCategoria Int Auto_Increment,
    nombreCategoria Varchar(100),
    descripcionCategoria Varchar(200),
    Primary Key (CodigoCategoria)
);

Create Table Productos(
    codigoProducto Int Auto_Increment,
    nombreProducto Varchar(100),
    descripcionProducto Varchar(200),
    precioProducto decimal(7,2),
    stock Int,
    codigoCategoria Int ,
    Primary Key (codigoProducto),
    Constraint Fk_ProductoCategoria Foreign Key (codigoCategoria) References Categorias(codigoCategoria)
);

-- ==============================
-- CRUD PARA PRODUCTOS
-- ==============================

-- -------------------------------------------Crud Categorias ----------------------------------------------------------------------
Delimiter //
Create Procedure sp_agregarCategoria(
    In NombreCategoria Varchar(100),
    In DescripcionCategoria Varchar(200))
Begin
    Insert Into Categorias(nombreCategoria, descripcionCategoria)
    Values(nombreCategoria, descripcionCategoria);
End //
Delimiter ;

Call sp_agregarCategoria('Bebidas', 'Refrescos, jugos y aguas');
Call sp_agregarCategoria('Lácteos', 'Leche, quesos y yogurt');
Call sp_agregarCategoria('Abarrotes', 'Productos básicos de consumo diario');
Call sp_agregarCategoria('Carnes', 'Carne de res, pollo y cerdo');
Call sp_agregarCategoria('Panadería', 'Pan, pasteles y galletas');
Call sp_agregarCategoria('Frutas', 'Frutas frescas de temporada');
Call sp_agregarCategoria('Verduras', 'Vegetales frescos y orgánicos');
Call sp_agregarCategoria('Dulces', 'Chocolates, caramelos y confites');
Call sp_agregarCategoria('Limpieza', 'Productos de aseo para el hogar');
Call sp_agregarCategoria('Higiene', 'Artículos de higiene personal');

-- Listar Categoria
Delimiter //
	Create procedure sp_ListarCategoria()
		Begin
			Select codigoCategoria, nombreCategoria, descripcionCategoria from Categorias;
        End //
Delimiter ;
call sp_ListarCategoria();

-- Eliminar Categoria
Delimiter //
	Create procedure sp_EliminarCategoria(
    in _codigoCategoria int)
		Begin
			set foreign_key_checks = 0;
				Delete from Categorias
					where codigoCategoria = _codigoCategoria;
				Select row_count() as filasEliminadas;
			set foreign_key_checks = 1;
        End//
Delimiter ;
call sp_EliminarCategoria(7);

-- Buscar Categoria
Delimiter //
	Create procedure sp_BuscarCategoria(
    in _codigoCategoria int)
		Begin
			Select codigoCategoria, nombreCategoria, descripcionCategoria from Categorias
				where codigoCategoria = _codigoCategoria;
        End //
Delimiter ;
call sp_BuscarCategoria(1);

-- Editar Categoria
Delimiter //
	Create procedure sp_EditarCategoria(
    in _codigoCategoria int,
    in _nombreCategoria varchar(100), 
    in _descripcionCategoria varchar(200))
		Begin
			Update Categorias
				set nombreCategoria = _nombreCategoria,
                    descripcionCategoria = _descripcionCategoria
					where codigoCategoria = _codigoCategoria;
        End //
Delimiter ;

-- -----------------------------------------------Crud Productos ----------------------------------------------------
Delimiter //
Create Procedure sp_agregarProducto(
    In nombreProducto Varchar(100),
    In descripcionProducto Varchar(200),
    In precioProducto decimal(7,2),
    In stock Int,
    In codigoCategoria Int)
Begin
    Insert Into Productos(nombreProducto, descripcionProducto, precioProducto, stock, codigoCategoria)
    Values(nombreProducto, descripcionProducto, precioProducto, stock, codigoCategoria);
End //
Delimiter ;

CALL sp_agregarProducto('Coca Cola 1L', 'Refresco de cola', 10.50, 100, 1);
CALL sp_agregarProducto('Leche Entera', 'Leche de vaca pasteurizada', 8.75, 80, 2);
CALL sp_agregarProducto('Arroz 5kg', 'Arroz blanco grano largo', 25.00, 50, 3);
CALL sp_agregarProducto('Pollo Entero', 'Pollo fresco listo para cocinar', 50.00, 40, 4);
CALL sp_agregarProducto('Pan Frances', 'Pan fresco del día', 2.50, 200, 5);
CALL sp_agregarProducto('Manzana Roja', 'Manzana fresca de temporada', 3.00, 150, 6);
CALL sp_agregarProducto('Tomate', 'Tomate rojo fresco', 2.00, 120, 1);
CALL sp_agregarProducto('Chocolate', 'Chocolate con leche', 5.50, 90, 8);
CALL sp_agregarProducto('Detergente', 'Polvo para ropa 1kg', 15.00, 70, 9);
CALL sp_agregarProducto('Shampoo', 'Shampoo para todo tipo de cabello', 18.00, 60, 10);

Delimiter //
Create Procedure sp_ListarProductos()
Begin
    Select codigoProducto, nombreProducto, descripcionProducto, precioProducto, stock,codigoCategoria From Productos;
End //
Delimiter ;
call sp_ListarProductos();

-- Eliminar Producto
Delimiter //
	Create procedure sp_EliminarProducto(
    in _codigoProducto int)
		Begin
			set foreign_key_checks = 0;
				Delete from Productos
					where codigoProducto = _codigoProducto;
				Select row_count() as filasEliminadas;
			set foreign_key_checks = 1;
        End//
Delimiter ;
call sp_EliminarProducto(5);

-- Buscar Usuario
Delimiter //
	Create procedure sp_BuscarProducto(
    in _codigoProducto int)
		Begin
			Select codigoProducto, nombreProducto, descripcionProducto, precioProducto, stock, codigoCategoria from Productos
				where codigoProducto = _codigoProducto;
        End //
Delimiter ;
call sp_BuscarProducto(1);

-- Editar Producto
Delimiter //
	Create procedure sp_EditarProducto(
    in _codigoProducto int,
    in _nombreProducto varchar(100), 
    in _descripcionProducto varchar(100), 
    in _precioProducto decimal(7,2), 
    in _stock int, 
    in _codigoCategoria int)
		Begin
			Update Productos
				set nombreProducto = _nombreProducto,
					descripcionProducto = _descripcionProducto,
                    precioProducto = _precioProducto,
                    stock = _stock,
                    codigoCategoria = _codigoCategoria
					where codigoProducto = _codigoProducto;
        End //
Delimiter ;