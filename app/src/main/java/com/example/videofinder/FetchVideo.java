package com.example.videofinder;

import android.content.Context;
import android.os.AsyncTask;
import android.view.View;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.google.android.material.snackbar.Snackbar;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class FetchVideo extends AsyncTask<String, Void, String> {

    final String BASE_URL = "https://www.googleapis.com/youtube/v3/search?";
    final String PART = "part";
    final String TYPE = "type";
    final String QUERY = "q";
    final String MAX_RESULTS = "maxResults";
    final String KEY = "key";
    final String API_KEY = "AIzaSyAEk7F_bbhTFUWxwJXDn5fzxviwCJYk7EY";
    final String ORDER = "order";
    OkHttpClient client = new OkHttpClient();

    Context context = MainActivity.mainBinding.getRoot().getContext();

    @Override
    protected String doInBackground(String... strings) {

        HttpUrl.Builder builder = HttpUrl.parse(BASE_URL).newBuilder();
        builder.addQueryParameter(PART, "snippet")
                .addQueryParameter(TYPE, "video")
                .addQueryParameter(QUERY, strings[0])
                .addQueryParameter(MAX_RESULTS, "10")
                .addQueryParameter(ORDER, strings[1])
                .addQueryParameter(KEY, API_KEY);
        String url = builder.build().toString();

        Request request = new Request.Builder()
                .url(url)
                .build();

        try {
            Response response = client.newCall(request).execute();
            return response.body().string();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }


    @Override
    protected void onPostExecute(String string) {
        super.onPostExecute(string);

        try {
            JSONObject jsonObject = new JSONObject(string);
            JSONArray itemsArray = jsonObject.getJSONArray("items"); // الاري هاي فيها 10 عناصر

            List<Video> videoList = new ArrayList<>();

            for (int i = 0; i < itemsArray.length(); i++) {
                JSONObject video = itemsArray.getJSONObject(i);
                JSONObject id = video.getJSONObject("id");
                JSONObject snippet = video.getJSONObject("snippet");
                JSONObject thumbnails = snippet.getJSONObject("thumbnails");

                try {
                    videoList.add(new Video(
                            id.getString("videoId"),
                            thumbnails.getJSONObject("high").getString("url"),
                            snippet.getString("title"),
                            snippet.getString("channelTitle"),
                            snippet.getString("publishedAt"),
                            snippet.getString("description")
                    ));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            if (videoList.size() > 0) { // يعني لو كان فيها عناصر ابعتها للريسايكل
                MainActivity.mainBinding.progressBar.setVisibility(View.INVISIBLE);
                VideoListAdapter videoListAdapter = new VideoListAdapter(videoList);
                MainActivity.mainBinding.recyclerView.setAdapter(videoListAdapter);
                MainActivity.mainBinding.recyclerView.setLayoutManager(
                        new LinearLayoutManager(context));
            } else {
                MainActivity.mainBinding.progressBar.setVisibility(View.INVISIBLE);
                Snackbar.make(MainActivity.mainBinding.searchButton, "No Results Found!", Snackbar.LENGTH_SHORT).show();
            }

        } catch (Exception e) {
            MainActivity.mainBinding.progressBar.setVisibility(View.INVISIBLE);
            Snackbar.make(MainActivity.mainBinding.searchButton, "No Results Found!", Snackbar.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }



    @Override
    protected void onPreExecute() {
        super.onPreExecute();
        MainActivity.mainBinding.progressBar.setVisibility(View.VISIBLE);
    }
}
