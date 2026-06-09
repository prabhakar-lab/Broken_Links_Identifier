package utils;

import java.net.HttpURLConnection;
import java.net.URL;

public class LinkValidator {

    public static int getStatusCode(String url){
        try{
            HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
            connection.setRequestMethod("GET");
            connection.connect();
            return connection.getResponseCode();
        }
        catch(Exception e){
            return 999;
        }
    }
}
