package main;

import java.sql.SQLException;

import dao.ProductoDAO;
import modelo.producto;

public class conexionJDBC {

	public static void main(String[] args) {
		
		producto prod = new producto(
				1,
				"Juan Perez",
				"Camisa",
				"394KJFD",
				"Negra",
				20,
				20000.0,
				500000.0
				);
		
		producto actualizacionProducto = new producto(
				5,
				"Juan",
				"Pantalon",
				10
				);
		
		ProductoDAO producto = new ProductoDAO();
		
		try {
			//producto.insertar(prod);
			producto.actualizar(actualizacionProducto);
			System.out.print("Operacion exitosa");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
