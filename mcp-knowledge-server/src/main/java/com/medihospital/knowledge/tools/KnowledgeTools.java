package com.medihospital.knowledge.tools;

import org.springframework.ai.document.Document;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class KnowledgeTools {

    private final VectorStore vectorStore;

    public KnowledgeTools(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @McpTool(name = "searchHospitalDocuments",
            description = "Searches hospital documents: admission and discharge procedures, bed management, "
                    + "indicator definitions, staff roles. Does NOT contain current bed counts or live figures.")
    public String searchHospitalDocuments(
            @McpToolParam(description = "Question or keywords in English", required = true) String query) {

        System.out.println("searchHospitalDocuments: " + query);
        List<Document> docs = vectorStore.similaritySearch(
                SearchRequest.builder().query(query).topK(3).similarityThreshold(0.5).build());
        if (docs.isEmpty()) return "No relevant document found.";

        return docs.stream()
                .map(d -> "[Source: " + source(d) + "]\n" + d.getText())
                .collect(Collectors.joining("\n---\n"));
    }

    private String source(Document d) {
        Object page = d.getMetadata().get("page_number");
        if (page != null) return d.getMetadata().get("file_name") + ", page " + page;
        return String.valueOf(d.getMetadata().get("source"));
    }
}
