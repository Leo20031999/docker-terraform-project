package com.project.demo.implementations;

import com.project.demo.objects.Example;

import java.util.List;

public interface IExampleService {
    Example getById(int id);
    List<Example> get();
    Example update(int id, Example example);
    void delete(int id);
    Example create(Example example);
}
