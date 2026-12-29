package com.medihospital.knowledge.rag;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class RagIngestionService {

    private final VectorStore vectorStore;

    public RagIngestionService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @PostConstruct
    public void ingestDocuments() throws IOException {
        var resolver = new PathMatchingResourcePatternResolver();
        List<Document> documents = new ArrayList<>();
        for (Resource r : resolver.getResources("classpath:docs/*.txt")) {
            documents.addAll(new TextReader(r).read());
        }
        for (Resource r : resolver.getResources("classpath:docs/*.pdf")) {
            documents.addAll(new PagePdfDocumentReader(r).read());
        }
        var splitter = TokenTextSplitter.builder().withChunkSize(200).build();
        List<Document> chunks = splitter.apply(documents);
        vectorStore.add(chunks);
        System.out.println("Chunks generated: " + chunks.size());
    }
}
