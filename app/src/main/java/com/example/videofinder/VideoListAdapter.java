package com.example.videofinder;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.videofinder.databinding.ItemVideoBinding;

import java.util.List;

public class VideoListAdapter extends RecyclerView.Adapter<VideoListAdapter.ViewHolder> {

    private List<Video> videoList;

    public VideoListAdapter(List<Video> videoList) {
        this.videoList = videoList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemVideoBinding binding = ItemVideoBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Video currentVideo = videoList.get(position);

        holder.binding.videoTitle.setText(currentVideo.getTitle());
        holder.binding.videoChannelTitle.setText(currentVideo.getChannelTitle());
        holder.binding.videoPublishedDate.setText(currentVideo.getPublishedDate());
        holder.binding.videoDescription.setText(currentVideo.getDescription());

        Glide.with(holder.itemView.getContext())
                .load(currentVideo.getThumbnailUrl())
                .placeholder(R.drawable.default_video_thumbnail)
                .error(R.drawable.default_video_thumbnail)
                .into(holder.binding.videoThumbnail);

        holder.binding.getRoot().setOnClickListener(view -> {
            String videoUrl = "https://www.youtube.com/watch?v=" + currentVideo.getId();
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(videoUrl));
            view.getContext().startActivity(intent);
        });

//        new LoadImage(holder.binding.videoThumbnail).execute(currentVideo.getThumbnailUrl());
    }

    @Override
    public int getItemCount() {
        return videoList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ItemVideoBinding binding;

        public ViewHolder(ItemVideoBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
