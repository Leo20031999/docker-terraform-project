package com.project.demo.controllers;

import com.project.demo.objects.Example;
import com.project.demo.service.ExampleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/examples")
@Tag(name = "Example", description = "Endpoints para gerenciamento de Example")
public class ExampleController {

    private final ExampleService exampleService;

    public ExampleController(ExampleService exampleService) {
        this.exampleService = exampleService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Criar um novo Example")
    public Example create(@RequestBody Example example) {
        return exampleService.create(example);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Buscar Example por ID")
    public Example getById(@PathVariable int id) {
        return exampleService.getById(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Listar todos os Examples")
    public List<Example> get() {
        return exampleService.get();
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Atualizar Example por ID")
    public Example update(
            @PathVariable int id,
            @RequestBody Example example) {
        return exampleService.update(id, example);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Remover Example por ID")
    public void delete(@PathVariable int id) {
        exampleService.delete(id);
    }
}
