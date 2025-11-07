
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Axioo
 */
public class WeatherAPI {

    private static final String API_KEY = "c846b747982e25fb3b1675e2c381eb7c";

    public static WeatherData getWeather(String kota) {
        try {
            // 🔹 Encode nama kota agar spasi jadi %20
            String encodedCity = URLEncoder.encode(kota, StandardCharsets.UTF_8.toString());

            // 🔹 Buat URL API dengan city dan API key
            String urlString = "https://api.openweathermap.org/data/2.5/weather?q="
                    + encodedCity + "&units=metric&appid=" + API_KEY;

            // 🔹 Buka koneksi HTTP
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            // 🔹 Cek apakah respon sukses
            if (conn.getResponseCode() != 200) {
                System.out.println("HTTP Error: " + conn.getResponseCode());
                return null;
            }

            // 🔹 Baca respons dari API
            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                response.append(line);
            }
            br.close();

            // 🔹 Ubah respons ke JSON
            JSONObject obj = new JSONObject(response.toString());

            // 🔹 Jika API mengembalikan error (mis. city not found)
            if (obj.has("cod") && !obj.get("cod").toString().equals("200")) {
                System.out.println("API Error: " + obj.getString("message"));
                return null;
            }

            // 🔹 Ambil data cuaca
            String namaKota = obj.getString("name");
            String kondisi = obj.getJSONArray("weather").getJSONObject(0).getString("main");
            double suhu = obj.getJSONObject("main").getDouble("temp");
            int kelembapan = obj.getJSONObject("main").getInt("humidity");
            double kecepatanAngin = obj.getJSONObject("wind").getDouble("speed");
            String icon = obj.getJSONArray("weather").getJSONObject(0).getString("icon");

            // 🔹 Kembalikan data ke aplikasi
            return new WeatherData(namaKota, kondisi, suhu, kelembapan, kecepatanAngin, icon);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
