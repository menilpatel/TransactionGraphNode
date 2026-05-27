package com.graph.service;

import com.graph.exception.CycleDetectedException;
import com.graph.exception.NodeNotFoundException;
import com.graph.model.GraphNode;
import com.graph.model.NodeTransaction;
import com.graph.repository.GraphRepository;
import com.graph.response.ChildNodeResponse;
import com.graph.response.GraphNodeResponse;
import com.graph.response.TransactionResponse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GraphService {
  @Autowired GraphRepository repository;

  public GraphNodeResponse getNode(String id) {
    GraphNode node = repository.getNodeById().get(id);

    if (node == null) {
      throw new NodeNotFoundException("Graph node " + id + " does not exist");
    }

    int level = calculateLevel(id, new HashSet<>());

    List<GraphNode> children = repository.getChildrenByParentId().getOrDefault(id, List.of());

    List<NodeTransaction> nextLevelTransactions =
        children.stream().flatMap(c -> c.getTransactions().stream()).collect(Collectors.toList());

    boolean parentExists =
        node.getParentId() != null && repository.getNodeById().containsKey(node.getParentId());

    GraphNodeResponse response = new GraphNodeResponse();

    response.setId(node.getId());

    response.setParentId(node.getParentId());

    response.setName(node.getName());

    response.setAccountNumber(node.getAccountNumber());

    response.setLevel(level);

    response.setRoot(!parentExists);

    response.setLeaf(children.isEmpty());

    response.setParentChain(buildParentChain(node));

    response.setChildren(mapChildren(children));

    response.setTransactions(node.getTransactions());

    response.setNextLevelTransactions(nextLevelTransactions);

    return response;
  }

  private int calculateLevel(String nodeId, Set<String> visited) {

    if (visited.contains(nodeId)) {

      throw new CycleDetectedException("Cycle detected in hierarchy");
    }

    visited.add(nodeId);

    GraphNode node = repository.getNodeById().get(nodeId);

    if (node == null
        || node.getParentId() == null
        || !repository.getNodeById().containsKey(node.getParentId())) {

      return 0;
    }

    return 1 + calculateLevel(node.getParentId(), visited);
  }

  private List<ChildNodeResponse> buildParentChain(GraphNode node) {

    List<ChildNodeResponse> parents = new ArrayList<>();

    Set<String> visited = new HashSet<>();

    String parentId = node.getParentId();

    while (parentId != null) {

      if (visited.contains(parentId)) {

        throw new CycleDetectedException("Cycle detected while building parent chain");
      }

      visited.add(parentId);

      GraphNode parent = repository.getNodeById().get(parentId);

      if (parent == null) {
        break;
      }

      parents.add(mapNode(parent));

      parentId = parent.getParentId();
    }

    Collections.reverse(parents);

    return parents;
  }

  private List<ChildNodeResponse> mapChildren(List<GraphNode> children) {

    return children.stream().map(this::mapNode).collect(Collectors.toList());
  }

  private ChildNodeResponse mapNode(GraphNode node) {

    ChildNodeResponse response = new ChildNodeResponse();

    response.setId(node.getId());

    response.setParentId(node.getParentId());

    response.setName(node.getName());

    response.setAccountNumber(node.getAccountNumber());

    return response;
  }

  public List<TransactionResponse> getFilteredTransactions(
      String id, Double minAmount, Double maxAmount, String txnType) {

    List<GraphNode> children = repository.getChildrenByParentId().getOrDefault(id, List.of());

    List<TransactionResponse> result = new ArrayList<>();

    for (GraphNode child : children) {

      List<NodeTransaction> filtered =
          child.getTransactions().stream()
              .filter(t -> minAmount == null || t.getAmount() >= minAmount)
              .filter(t -> maxAmount == null || t.getAmount() <= maxAmount)
              .filter(t -> txnType == null || t.getTxnType().equalsIgnoreCase(txnType))
              .toList();

      TransactionResponse response = new TransactionResponse();
      response.setNodeId(child.getId());
      response.setNodeName(child.getName());
      response.setTransactions(filtered);
      result.add(response);
    }

    return result;
  }
}
