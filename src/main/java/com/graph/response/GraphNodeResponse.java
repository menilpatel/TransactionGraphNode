package com.graph.response;

import com.graph.model.NodeTransaction;
import java.util.List;

public class GraphNodeResponse {
  private String id;
  private String parentId;
  private String name;
  private String accountNumber;
  private int level;
  private boolean isRoot;
  private boolean isLeaf;
  private List<ChildNodeResponse> parentChain;
  private List<ChildNodeResponse> children;
  private List<NodeTransaction> transactions;
  private List<NodeTransaction> nextLevelTransactions;

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public String getParentId() {
    return parentId;
  }

  public void setParentId(String parentId) {
    this.parentId = parentId;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getAccountNumber() {
    return accountNumber;
  }

  public void setAccountNumber(String accountNumber) {
    this.accountNumber = accountNumber;
  }

  public int getLevel() {
    return level;
  }

  public void setLevel(int level) {
    this.level = level;
  }

  public boolean isRoot() {
    return isRoot;
  }

  public void setRoot(boolean isRoot) {
    this.isRoot = isRoot;
  }

  public boolean isLeaf() {
    return isLeaf;
  }

  public void setLeaf(boolean isLeaf) {
    this.isLeaf = isLeaf;
  }

  public List<ChildNodeResponse> getParentChain() {
    return parentChain;
  }

  public void setParentChain(List<ChildNodeResponse> parentChain) {
    this.parentChain = parentChain;
  }

  public List<ChildNodeResponse> getChildren() {
    return children;
  }

  public void setChildren(List<ChildNodeResponse> children) {
    this.children = children;
  }

  public List<NodeTransaction> getTransactions() {
    return transactions;
  }

  public void setTransactions(List<NodeTransaction> transactions) {
    this.transactions = transactions;
  }

  public List<NodeTransaction> getNextLevelTransactions() {
    return nextLevelTransactions;
  }

  public void setNextLevelTransactions(List<NodeTransaction> nextLevelTransactions) {
    this.nextLevelTransactions = nextLevelTransactions;
  }
}
