package co.edu.sena.adso.efashion;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest
class EFashionApplicationTests {

    @Autowired
    private WebApplicationContext context;

    @Test
    void contextLoads() {
    }

    @Test
    void homePageMuestraCatalogoYFiltraPorTipo() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.webAppContextSetup(context).build();

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("E-FASHION")))
                .andExpect(content().string(containsString("Camisa Oxford Slim Blanca")));

        mockMvc.perform(get("/").param("tipo", "FALDA"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Falda Midi Plisada Negra")))
                .andExpect(content().string(not(containsString("Camisa Oxford Slim Blanca"))));
    }
}
