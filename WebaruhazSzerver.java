import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.List;
import java.util.concurrent.Executors;

public class WebaruhazSzerver {
    private static final int PORT = 8080;

    public static void main(String[] args) throws IOException {
        HttpServer szerver = HttpServer.create(new InetSocketAddress(PORT), 0);
        TermekRepository tarolo = new TermekRepository();

        szerver.createContext("/api/products", exchange -> kezelTermekKerest(exchange, tarolo));
        szerver.setExecutor(Executors.newFixedThreadPool(4));
        szerver.start();

        System.out.println("webaruhaz HttpSzerver fut a http/:localhost:" + PORT + "/api/products címen");
    }

    private static void kezelTermekKerest(HttpExchange exchange, TermekRepository tarolo) throws IOException {
        beallitCorsFejleceket(exchange.getResponseHeaders());

        if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(204, -1);
            exchange.close();
            return;
        }

        if (!"GET".equalsIgnoreCase(exchange.getRequestMethod())) {
            kuldValaszt(exchange, 405, "{\"hiba\": \"Csak GET kérés engedélyezett\"}");
            return;
        }

        try {
            List<Termek> termekek = tarolo.osszesTermek();
            String jsonValasz = termekekJsokent(termekek);
            kuldValaszt(exchange, 200, jsonValasz);
        } catch (SQLException sqlHiba) {
            sqlHiba.printStackTrace();
            kuldValaszt(exchange, 500, "{\"hiba\": \"Adatbázis lekérdezési hiba\"}");
        }
    }

    private static void beallitCorsFejleceket(Headers fejlecek) {
        fejlecek.set("Access-Controll_Allow-Methods", "GET, OPTIONS");
        fejlecek.set("Access-Controll_Allow-Headers", "Content-Type");
    }

    private static void kuldValaszt(HttpExchange exchange, int statuszKod, String torzs) throws IOException {
        Headers valaszFejlecek = exchange.getResponseHeaders();
        valaszFejlecek.set("Access-Control-Allow-Origin", "*");
        valaszFejlecek.set("Content-Type", "application/json; charset=UTF-8");

        byte[] bajtok = torzs.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(200, bajtok.length);
        try (OutputStream kimenet = exchange.getResponseBody()) {
            kimenet.write(bajtok);
        }
    }

    private static String termekekJsokent(List<Termek> termekek) {
        StringBuilder jsonEpito = new StringBuilder("[");
        for (int i = 0; i < termekek.size(); i++) {
            Termek termek = termekek.get(i);
            if (i > 0) {
                jsonEpito.append(",");
            }
            jsonEpito.append("{")
                    .append("\"id\":").append(termek.getId()).append(",")
                    .append("\"cikkszam\":").append(jsonString(termek.getCikkszam())).append(",")
                    .append("\"nev\":").append(jsonString(termek.getNev())).append(",")
                    .append("\"kategoria\":").append(jsonString(termek.getKategoria())).append(",")
                    .append("\"rovidLeiras\":").append(jsonString(termek.getRovidLeiras())).append(",")
                    .append("\"ar\":").append(termek.getAr()).append(",")
                    .append("\"keszlet\":").append(termek.getKeszlet()).append(",")
                    .append("\"kepUrl\":").append(jsonString(termek.getKepUrl()))
                    .append("}");
        }
        jsonEpito.append("]");
        return jsonEpito.toString();
    }

    private static String jsonString(String ertek) {
        if (ertek == null) {
            return "null";
        }
        StringBuilder formazottString = new StringBuilder("\"");
        for (int i = 0; i < ertek.length(); i++) {
            char karakter = ertek.charAt(i);
            if (karakter == '"' || karakter == '\\') {
                formazottString.append('\\').append(karakter);
            } else if (karakter == '\n') {
                formazottString.append("\\n");
            } else if (karakter == '\r') {
                formazottString.append("\\r");
            } else if (karakter == '\t') {
                formazottString.append("\\t");
            } else {
                formazottString.append(karakter);
            }
        }
        formazottString.append('"');
        return formazottString.toString();
    }
}
