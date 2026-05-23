package com.krakdev.jdbc;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
public class UpdateVehiculo {
	private static final Logger log = LogManager.getLogger(UpdateVehiculo.class);

	public static void main(String[] args) {
		Connection con = null;
		PreparedStatement ps = null;
		
		String sql = """
				UPDATE vehiculos 
				SET precio = ?, disponible = ? , kilometraje = ?
				WHERE placa = ?
				""";

		try {
			con = ConexionSQL.getConnection();

			ps = con.prepareStatement(sql);
			
			ps.setDouble(1, 17200.00);
			ps.setBoolean(2, false); 
			ps.setInt(3, 10000);
			ps.setString(4, "PBX-3242");

			int filasAfectadas = ps.executeUpdate();
			
			log.info("Vehículo actualizado. Cantidad de filas afectadas: " + filasAfectadas);

		} catch (SQLException e) {
			log.error("Error al actualizar el vehículo: " + e.getMessage());
		} finally {
			try {
				con.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}