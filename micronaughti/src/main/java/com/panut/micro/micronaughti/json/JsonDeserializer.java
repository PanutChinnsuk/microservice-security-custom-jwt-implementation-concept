package com.panut.micro.micronaughti.json;


import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.serialization.Deserializer;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Slf4j
public class JsonDeserializer<T> implements Deserializer<T> {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private Class<T> tClass;

    public JsonDeserializer() {

    }

    public JsonDeserializer(Class<T> tClass) {
        this.tClass = tClass;
    }


    @Override
    public T deserialize(String s, byte[] bytes) {
        if (bytes == null) {
            return null;
        }

        try {

            return objectMapper.readValue(bytes, tClass);
        }catch (JacksonException e) {
            log.error("Failed to deserialize json kafka. {}", e.getLocalizedMessage());
            throw e;
        }
    }
}
