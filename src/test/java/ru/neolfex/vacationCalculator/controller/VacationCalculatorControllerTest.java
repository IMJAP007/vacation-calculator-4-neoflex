package ru.neolfex.vacationCalculator.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.time.LocalDate;

import ru.neolfex.vacationCalculator.objects.Request;
import ru.neolfex.vacationCalculator.repositories.HolidayRepository;
import tools.jackson.databind.ObjectMapper;

@WebMvcTest(VacationCalcularorController.class)
public class VacationCalculatorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private HolidayRepository holidayRepository;

    @Test
    public void test1() throws Exception{
        Request request = new Request();
        request.setSalary(60000);
        request.setVacationDays(2);

        mockMvc.perform(get("/calculate")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isOk())
        .andExpect(content().contentType(MediaType.APPLICATION_JSON))
        .andExpect(jsonPath("$.pay").value(341.3));
    }

    @Test
    public void test2() throws Exception{
        Request request = new Request();
        request.setSalary(60000);
        request.setVacationStart(LocalDate.of(2026, 1, 10));
        request.setVacationEnd(LocalDate.of(2026, 1, 13));

        mockMvc.perform(get("/calculate")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isOk())
        .andExpect(content().contentType(MediaType.APPLICATION_JSON))
        .andExpect(jsonPath("$.pay").value(341.3));
    }

}
