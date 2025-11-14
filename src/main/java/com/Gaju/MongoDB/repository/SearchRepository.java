package com.Gaju.MongoDB.repository;

import java.util.List;

import com.Gaju.MongoDB.model.Post;

public interface SearchRepository {
List<Post> findByText(String text);

}
