package ru.neolfex.vacationCalculator.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ru.neolfex.vacationCalculator.objects.Holiday;
import ru.neolfex.vacationCalculator.objects.Request;
import ru.neolfex.vacationCalculator.objects.Response;
import ru.neolfex.vacationCalculator.repositories.HolidayRepository;

@RestController
@RequestMapping("/calculate")
public class VacationCalcularorController {

    @Autowired
    private HolidayRepository holidayRepository;

    public List<LocalDate> getVacationDays(){
        return holidayRepository.findAll().stream().map(Holiday::getDate).collect(Collectors.toList());
    }

    @GetMapping
    public Response calculateSimple(@RequestBody Request request){
        List<LocalDate> holidays = getVacationDays();

        double pay = (request.getSalary() / (12*29.3)) * request.getVacationDays();
        pay = Math.round(pay * 100.0) / 100.0;
        Response response = new Response();
        response.setPay(pay);
        
        return response;
    }
}
