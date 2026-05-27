package com.graph.controller;

import com.graph.repository.GraphRepository;
import com.graph.response.GraphNodeResponse;
import com.graph.response.TransactionResponse;
import com.graph.service.GraphService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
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
    return graphService.getNode(id);
  }

  @GetMapping("/{id}/children-transactions")
  public List<TransactionResponse> getFilteredTransactions(
      @PathVariable String id,
      @RequestParam(required = false) Double minAmount,
      @RequestParam(required = false) Double maxAmount,
      @RequestParam(required = false) String txnType) {

    return graphService.getFilteredTransactions(id, minAmount, maxAmount, txnType);
  }
}
