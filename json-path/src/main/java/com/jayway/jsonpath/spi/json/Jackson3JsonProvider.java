/*
 * Copyright 2011 the original author or authors.
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *       http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.jayway.jsonpath.spi.json;

import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.ObjectReader;

public class Jackson3JsonProvider extends JacksonJsonProvider {

    /**
     * Initialize the JacksonProvider with the default ObjectMapper and ObjectReader
     */
    public Jackson3JsonProvider() {
        super();
    }

    /**
     * Initialize the JacksonProvider with a custom ObjectMapper.
     *
     * @param objectMapper the ObjectMapper to use
     */
    public Jackson3JsonProvider(ObjectMapper objectMapper) {
        super(objectMapper);
    }

    /**
     * Initialize the JacksonProvider with a custom ObjectMapper and ObjectReader.
     *
     * @param objectMapper the ObjectMapper to use
     * @param objectReader the ObjectReader to use
     */
    public Jackson3JsonProvider(ObjectMapper objectMapper, ObjectReader objectReader) {
        super(objectMapper, objectReader);
    }
}
