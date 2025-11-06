
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {

    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/sports";
        String usuari = "oussama";
        String contrasenya = "123456789";

        try (Connection con = DriverManager.getConnection(url, usuari, contrasenya)) {
            System.out.println("Connexió correcta!\n");

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM deportistas");

            System.out.println("COD | NOM");
            System.out.println("------------");

            while (rs.next()) {
                int cod = rs.getInt("cod");
                String nom = rs.getString("nombre");
                System.out.println(cod + " | " + nom);
            }

        } catch (SQLException e) {
            System.out.println("Error de connexió o consulta:");
            e.printStackTrace();
        }
    }
}
