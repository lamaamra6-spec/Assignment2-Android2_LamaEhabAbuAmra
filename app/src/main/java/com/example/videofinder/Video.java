package com.example.videofinder;

public class Video {
    private String id;
    private String thumbnailUrl; //لينك صورة الفيديو
    private String title;
    private String channelTitle;
    private String publishedDate;
    private String description;

    public Video(String id, String thumbnailUrl, String title, String channelTitle, String publishedDate, String description) {
        this.id = id;
        this.thumbnailUrl = thumbnailUrl;
        this.title = title;
        this.channelTitle = channelTitle;
        this.publishedDate = publishedDate;
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getThumbnailUrl() {
        return thumbnailUrl;
    }

    public void setThumbnailUrl(String thumbnailUrl) {
        this.thumbnailUrl = thumbnailUrl;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getChannelTitle() {
        return channelTitle;
    }

    public void setChannelTitle(String channelTitle) {
        this.channelTitle = channelTitle;
    }

    public String getPublishedDate() {
        return publishedDate;
    }

    public void setPublishedDate(String publishedDate) {
        this.publishedDate = publishedDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}