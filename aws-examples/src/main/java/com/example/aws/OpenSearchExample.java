package com.example.aws;

import org.apache.http.client.methods.*;
import org.apache.http.impl.client.*;
import org.apache.http.entity.StringEntity;
import org.apache.http.util.EntityUtils;

public class OpenSearchExample {
    public static void main(String[] args) throws Exception {
        String host = "http://localhost:4566";
        String index = "tipo_app_index";
        String domainHost = "my-domain.us-east-1.opensearch.localhost.localstack.cloud";

        try (CloseableHttpClient client = HttpClients.createDefault()) {

            // Create index
            HttpPut createIndex = new HttpPut(host + "/" + index);
            createIndex.setHeader("Host", domainHost);
            createIndex.setHeader("Content-Type", "application/json");
            createIndex.setEntity(new StringEntity(
                "{\"settings\":{\"number_of_shards\":1},\"mappings\":{\"properties\":{\"name\":{\"type\":\"text\"}}}}"
            ));

            CloseableHttpResponse response = client.execute(createIndex);
            System.out.println("Create Index: " + EntityUtils.toString(response.getEntity()));

            // Add document
            HttpPost addDoc = new HttpPost(host + "/" + index + "/_doc/1");
            addDoc.setHeader("Host", domainHost);
            addDoc.setHeader("Content-Type", "application/json");
            addDoc.setEntity(new StringEntity("{\"name\": \"Naeem\"}"));

            response = client.execute(addDoc);
            System.out.println("Add Doc: " + EntityUtils.toString(response.getEntity()));

            // Search
            HttpPost search = new HttpPost(host + "/" + index + "/_search");
            search.setHeader("Host", domainHost);
            search.setHeader("Content-Type", "application/json");
            search.setEntity(new StringEntity("{\"query\":{\"match\":{\"name\":\"Naeem\"}}}"));

            response = client.execute(search);
            System.out.println("Search: " + EntityUtils.toString(response.getEntity()));
        }
    }
}
