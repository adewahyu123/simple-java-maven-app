package com.mycompany.app;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.hamcrest.Matchers.containsString;


@ExtendWith(SpringExtension.class)
@SpringBootTest
@AutoConfigureMockMvc
public class ApplicationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testGetCustomer() throws Exception {
        // First request should be slow
        long startTime = System.currentTimeMillis();
        mockMvc.perform(get("/customers/1"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Jack")));
        long endTime = System.currentTimeMillis();
        long duration1 = endTime - startTime;

        // Second request should be fast
        startTime = System.currentTimeMillis();
        mockMvc.perform(get("/customers/1"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Jack")));
        endTime = System.currentTimeMillis();
        long duration2 = endTime - startTime;

        System.out.println("First request duration: " + duration1 + "ms");
        System.out.println("Second request duration: " + duration2 + "ms");

        assert(duration1 > 2000);
        assert(duration2 < 1000);
    }
}
