package com.shop.catalog;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
@AutoConfigureMockMvc
public class ProductApiTest {

    @Autowired
    MockMvc mvc;

    @Test
    void showOnlyTheChosenCategory() throws Exception {
        mvc.perform(get("/api/v1/products").param("category", "trail"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(2));
    }

    @Test
    void secondPageShowsOtherShoes() throws Exception {
        mvc.perform(get("/api/v1/products").param("size", "2").param("page", "1"))
                .andExpect(jsonPath("$.content[0].name").value("Cairn Mid"));
    }

    @Test
    void unknownProductGives404() throws Exception {
        mvc.perform(get("/api/v1/products/999"))
                .andExpect(status().isNotFound());
    }
}
