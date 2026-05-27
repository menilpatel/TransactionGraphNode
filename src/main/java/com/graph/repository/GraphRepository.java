package com.graph.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.graph.model.GraphNode;

@Component
public class GraphRepository {
	private final Map<String, GraphNode> nodeById = new HashMap<>();

	private final Map<String, List<GraphNode>> childrenByParentId = new HashMap<>();

	public Map<String, GraphNode> getNodeById() {
		return nodeById;
	}

	public Map<String, List<GraphNode>> getChildrenByParentId() {
		return childrenByParentId;
	}
}
