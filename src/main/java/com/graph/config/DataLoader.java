package com.graph.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.graph.model.GraphData;
import com.graph.model.GraphNode;
import com.graph.repository.GraphRepository;
import jakarta.annotation.PostConstruct;
import java.io.InputStream;
import java.util.ArrayList;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

@Component
public class DataLoader {
  private final GraphRepository repository;

  public DataLoader(GraphRepository repository) {
    this.repository = repository;
  }

  @PostConstruct
  public void loadData() {

    try {

      ObjectMapper mapper = new ObjectMapper();

      InputStream inputStream =
          new ClassPathResource("transactions-graph-nodes.json").getInputStream();
      GraphData graphData = mapper.readValue(inputStream, GraphData.class);

      for (GraphNode node : graphData.getNodes()) {

        repository.getNodeById().put(node.getId(), node);

        repository
            .getChildrenByParentId()
            .computeIfAbsent(node.getParentId(), k -> new ArrayList<>())
            .add(node);
        // System.out.println("Loaded Node: " + node.getId() + ", Parent ID: " +
        // node.getParentId());
      }

      System.out.println("Data Loaded Successfully");

    } catch (Exception e) {

      throw new RuntimeException("Failed to load JSON", e);
    }
  }
}
