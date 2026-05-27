package com.graph.response;

import java.util.List;

public class ChildTreeResponse {
  private String id;
  private String name;
  private int level;

  private List<ChildTreeResponse> children;

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public int getLevel() {
    return level;
  }

  public void setLevel(int level) {
    this.level = level;
  }

  public List<ChildTreeResponse> getChildren() {
    return children;
  }

  public void setChildren(List<ChildTreeResponse> children) {
    this.children = children;
  }
}
