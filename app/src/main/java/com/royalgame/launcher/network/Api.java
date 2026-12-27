package com.royalgame.launcher.network;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.http.GET;

public interface Api {

    @GET("/royalgame/api.json")
    Call<Links> getLinks();

    @GET("/royalgame/servers.json")
    Call<ArrayList<Server>> getServers();

    @GET("/royalgame/news.json")
    Call<ArrayList<Story>> getStories();
}

