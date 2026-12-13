package com.finanzafamiliar.validado;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class MovimientoControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void debeCrearMovimientoValido() throws Exception {
        String json = "{\"descripcion\":\"Pago de internet\",\"tipo\":\"Gasto\",\"monto\":120000,\"responsable\":\"Raul Gomez\"}";
        mockMvc.perform(post("/api/movimientos").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.id").exists());
    }

    @Test
    void debeRechazarMontoNegativoOCero() throws Exception {
        String json = "{\"descripcion\":\"Prueba monto\",\"tipo\":\"Gasto\",\"monto\":-500,\"responsable\":\"Raul Gomez\"}";
        mockMvc.perform(post("/api/movimientos").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.monto").value("El monto debe ser mayor a cero"));
    }

    @Test
    void debeRechazarCamposVaciosYTipoInvalido() throws Exception {
        String json = "{\"descripcion\":\"\",\"tipo\":\"Prestamo\",\"monto\":1000,\"responsable\":\"\"}";
        mockMvc.perform(post("/api/movimientos").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.tipo").value("El tipo debe ser Ingreso o Gasto"));
    }

    @Test
    void debeListarMovimientosCorrectamente() throws Exception {
        mockMvc.perform(get("/api/movimientos?tipo=Todos")).andExpect(status().isOk());
    }
}