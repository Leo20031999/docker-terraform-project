package com.project.demo.service;

import com.project.demo.implementations.IExampleService;
import com.project.demo.objects.Example;
import com.project.demo.repository.ExampleRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExampleService implements IExampleService {

    private final ExampleRepository exampleRepository;

    @Override
    public Example getById(int id) {
        return exampleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Example não encontrado"));
    }

    @Override
    public List<Example> get() {
        return exampleRepository.findAll();
    }

    @Override
    public Example update(int id, Example example) {
        Example exampleToUpdate = exampleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Example não encontrado"));
        exampleToUpdate.setDescription(example.getDescription());
        return exampleRepository.save(exampleToUpdate);
    }

    @Override
    public void delete(int id) {
        exampleRepository.deleteById(id);
    }

    @Override
    public Example create(Example example) {
        return exampleRepository.save(example);
    }


}
