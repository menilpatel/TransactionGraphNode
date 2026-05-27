package com.graph.model;

import java.util.List;

import lombok.Data;

@Data
public class GraphData {
	private List<GraphNode> nodes;

	public List<GraphNode> getNodes() {
		return nodes;
	}

	public void setNodes(List<GraphNode> nodes) {
		this.nodes = nodes;
	}

}
