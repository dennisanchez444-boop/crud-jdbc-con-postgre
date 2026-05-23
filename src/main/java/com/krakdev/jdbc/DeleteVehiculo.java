package com.krakdev.jdbc;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DeleteVehiculo {
	private static final Logger log = LogManager.getLogger(DeleteVehiculo.class);

	public static void main(String[] args) {
		Connection con = null;
		PreparedStatement ps = null;
		
		String sql = "DELETE FROM vehiculos WHERE placa = ?";

		try {
			con = ConexionSQL.getConnection();
			ps = con.prepareStatement(sql);
			ps.setString(1, "PBX-3242");

			int filasAfectadas = ps.executeUpdate();
			
			if (filasAfectadas > 0) {
				log.info("Vehículo eliminado de forma exitosa. Filas afectadas: " + filasAfectadas);
			} else {
				log.warn("No se encontró ningún vehículo con la placa especificada para eliminar.");
			}

		} catch (SQLException e) {
			log.error("Error al intentar eliminar el vehículo de la base de datos: " + e.getMessage());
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