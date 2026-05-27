package com.graph.controller;

import com.graph.repository.GraphRepository;
import com.graph.response.GraphNodeResponse;
import com.graph.service.GraphService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/graph")
public class GraphController {

  private final GraphService graphService;
  private final GraphRepository repository;

  public GraphController(GraphService graphService, GraphRepository repository) {
    this.graphService = graphService;
    this.repository = repository;
  }

  @GetMapping("/")
  public String getTitle() {
    return "Hello World!";
  }

  @GetMapping("/test")
  public Object test() {
    return repository.getNodeById().keySet();
  }

  @GetMapping("/nodes/{id}")
  public GraphNodeResponse getNode(@PathVariable String id) {
    // System.out.println("NODE ID: " + id);
    return graphService.getNode(id);
  }
}
