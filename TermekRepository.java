import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TermekRepository {
    private static final String URL =
            "jdbc:mysql://localhost:3306/yoran_webaruhaz?useSSL=false&serverTimezone=UTC&characterEncoding=UTF-8";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public List<Termek> osszesTermek() throws SQLException {
        String sql = "SELECT id, cikkszam, nev, kategoria, rovid_leiras, ar, keszlet, kep_url FROM webaruhaz";
        List<Termek> termekek = new ArrayList<>();

        try (
                Connection kapcsolat = DriverManager.getConnection(URL, USER, PASSWORD);
                PreparedStatement lekerdezes = kapcsolat.prepareStatement(sql);
                ResultSet talalatok = lekerdezes.executeQuery()
                ){
            while (talalatok.next()) {
                Termek termek = new Termek(
                        talalatok.getInt("id"),
                        talalatok.getString("cikkszam"),
                        talalatok.getString("nev"),
                        talalatok.getString("kategoria"),
                        talalatok.getString("rovid_leiras"),
                        talalatok.getInt("ar"),
                        talalatok.getInt("keszlet"),
                        talalatok.getString("kep_url")
                );
                termekek.add(termek);
            }
        }

        return termekek;
    }
}
