package com.jayway.jsonpath.spi.json;

import tools.jackson.databind.ObjectMapper;

public class Jackson3JsonNodeJsonProvider extends JacksonJsonNodeJsonProvider {

    /**
     * Initialize the JacksonJsonNodeJsonProvider with the default ObjectMapper
     */
    public Jackson3JsonNodeJsonProvider() {
        super();
    }

    /**
     * Initialize the JacksonJsonNodeJsonProvider with a custom ObjectMapper.
     *
     * @param objectMapper the ObjectMapper to use
     */
    public Jackson3JsonNodeJsonProvider(ObjectMapper objectMapper) {
        super(objectMapper);
    }
}
