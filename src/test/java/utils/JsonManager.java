package com.demo.framework.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;

public class JsonManager {

    public static String getData(String fileName, String key)
            throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        JsonNode node = mapper.readTree(
                new File("src/main/resources/testdata/" + fileName + ".json")
        );

        String[] keys = key.split("\.");

        JsonNode currentNode = node;

        for (String k : keys) {
            currentNode = currentNode.get(k);
        }
        return currentNode.asText();
    }
}