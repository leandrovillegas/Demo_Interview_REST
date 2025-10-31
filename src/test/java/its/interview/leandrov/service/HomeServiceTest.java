package its.interview.leandrov.service;

import its.interview.leandrov.service.impl.HomeServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class HomeServiceTest {
    private HomeServiceImpl homeService;

    @BeforeEach
    void setUp() {
        homeService = new HomeServiceImpl();
    }

    @Test
    void testGenerateWelcomeMessage() {
        String message = homeService.generateWelcomeMessage();
        assertEquals("Here are the available endpoints:", message);
    }

    @Test
    void testGetAllEndpoints() {
        List<Map<String, Object>> endpoints = homeService.getAllEndpoints();
        assertNotNull(endpoints);
        assertFalse(endpoints.isEmpty());
        // Verifica que al menos uno de los endpoints tenga los campos esperados
        Map<String, Object> endpoint = endpoints.get(0);
        assertTrue(endpoint.containsKey("title"));
        assertTrue(endpoint.containsKey("method"));
        assertTrue(endpoint.containsKey("url"));
    }
}
