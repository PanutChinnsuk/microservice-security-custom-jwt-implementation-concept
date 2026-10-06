package com.panut.micro.micronaughti.json;



import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.serialization.Serializer;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.OutputStream;


@Slf4j
public class JsonSerializer<T> implements Serializer<T> {
    private final ObjectMapper objectMapper = new ObjectMapper();



    @Override
    public byte[] serialize(String s, T t) {
        if (t == null) {
            return null;
        }

        try {
            return objectMapper.writeValueAsBytes(t);
        }catch (JacksonException e) {
            log.error("Failed to serializer json kafka. {}", e.getLocalizedMessage());
            throw e;
        }


    }
}
