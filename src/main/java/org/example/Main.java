package org.example;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static final String BASE = "https://jsonmock.hackerrank.com/api/";
    private static final HttpClient CLIENT = HttpClient.newHttpClient();

    public static void main(String[] args) throws Exception {
            List<String> history = getAuthorHistory("epaga");
            System.out.println("Total items: " + history.size());

            for (String item : history) {
                System.out.println(item);
            }




    }

    public static List<String> getAuthorHistory(String author) throws Exception{
        List<String> history = new ArrayList<>();

        String name = URLEncoder.encode(author, StandardCharsets.UTF_8);

        // authors : about
        JsonObject userRes = fetch(BASE+ "article_users?username=" + name);
        JsonArray users = userRes.getAsJsonArray("data");

        if (users.size() > 0){
            String about  = getText(users.get(0).getAsJsonObject(),"about");
            if (about != null){
                history.add(about);
            }
        }

        // all article pages : step 4 to 6
        int page = 1;

        int totalPages;
        do {
            JsonObject res = fetch(BASE+ "articles?author="+name+ "&page="+page);
            totalPages= res.get("total_pages").getAsInt();

            // iterate over it .

            for (JsonElement el : res.getAsJsonArray("data")) {

                JsonObject article = el.getAsJsonObject();
                String title = getText(article,"title");

                if (title == null){
                    title = getText(article,"story_title");
                }

                if (title != null){
                    history.add(title);
                }
            }
            page++;
        } while (page <= totalPages);

        return history;

    }

    private static String getText(JsonObject obj, String key) {
        JsonElement el = obj.get(key);
        if (el == null || el.isJsonNull()){
            return null;
        }

        String value = el.getAsString();
        return value.trim().isEmpty() ? null : value;
    }

    private static JsonObject fetch(String url) throws Exception {
        HttpRequest request = HttpRequest.newBuilder(URI.create(url)).GET().build();
        HttpResponse<String> response = CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("HTTP Response: " + response.statusCode());
        return JsonParser.parseString(response.body()).getAsJsonObject();
    }
}