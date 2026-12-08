package lab.studyvault;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Pruebas funcionales del estado inicial. Describen lo que la boveda DEBE seguir
 * haciendo: mostrar y guardar notas. Deben seguir pasando despues de cifrar,
 * porque el cifrado en reposo tiene que ser transparente para el usuario.
 */
@SpringBootTest
@AutoConfigureMockMvc
class StudyVaultBaselineTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    @DisplayName("El listado muestra las notas sembradas")
    void elListadoCarga() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Guia examen Redes")));
    }

    @Test
    @DisplayName("Una nota guardada se lee de vuelta tal como se escribio")
    void unaNotaSeGuardaYSeLee() throws Exception {
        String location = mockMvc.perform(post("/notes")
                        .param("title", "Prueba")
                        .param("ownerName", "Dana")
                        .param("ownerPhone", "644-000-0199")
                        .param("body", "Contenido privado de prueba"))
                .andExpect(status().is3xxRedirection())
                .andReturn().getResponse().getRedirectedUrl();

        mockMvc.perform(get(location))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Contenido privado de prueba")))
                .andExpect(content().string(containsString("644-000-0199")));
    }
}
