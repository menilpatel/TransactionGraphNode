package com.graph.response;

import com.graph.model.NodeTransaction;
import java.util.List;

public class TransactionResponse {
  private String nodeId;
  private String nodeName;
  private List<NodeTransaction> transactions;

  public String getNodeId() {
    return nodeId;
  }

  public void setNodeId(String nodeId) {
    this.nodeId = nodeId;
  }

  public String getNodeName() {
    return nodeName;
  }

  public void setNodeName(String nodeName) {
    this.nodeName = nodeName;
  }

  public List<NodeTransaction> getTransactions() {
    return transactions;
  }

  public void setTransactions(List<NodeTransaction> transactions) {
    this.transactions = transactions;
  }
}
