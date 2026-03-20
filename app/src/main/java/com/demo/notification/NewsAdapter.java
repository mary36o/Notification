package com.demo.notification;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class NewsAdapter extends RecyclerView.Adapter<NewsAdapter.NewsViewHolder>{

    Context context;
    List<Article> articleList;

    public NewsAdapter(Context context, List<Article> articleList){
        this.context = context;
        this.articleList = articleList;
    }

    @Override
    public NewsViewHolder onCreateViewHolder(ViewGroup parent, int viewType){

        View view = LayoutInflater.from(context)
                .inflate(R.layout.news,parent,false);

        return new NewsViewHolder(view);
    }

    @Override
    public void onBindViewHolder(NewsViewHolder holder, int position){

        Article article = articleList.get(position);

        holder.title.setText(article.getTitle());
        holder.description.setText(article.getDescription());

        Glide.with(context)
                .load(article.getUrlToImage())
                .into(holder.image);
    }

    @Override
    public int getItemCount(){
        return articleList.size();
    }

    public static class NewsViewHolder extends RecyclerView.ViewHolder{

        ImageView image;
        TextView title,description;

        public NewsViewHolder(View itemView){
            super(itemView);

            image = itemView.findViewById(R.id.newsImage);
            title = itemView.findViewById(R.id.newsTitle);
            description = itemView.findViewById(R.id.newsDescription);
        }
    }
}