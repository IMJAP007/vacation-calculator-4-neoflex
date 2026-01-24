package ru.neolfex.vacationCalculator.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ru.neolfex.vacationCalculator.objects.Request;
import ru.neolfex.vacationCalculator.objects.Response;

@RestController
@RequestMapping("/calculate")
public class VacationCalcularorController {

    @GetMapping
    public Response calculateSimple(@RequestBody Request request){
        double pay = (request.getSalary() / (12*29.3)) * request.getVacationDays();
        pay = Math.round(pay * 100.0) / 100.0;
        Response response = new Response();
        response.setPay(pay);
        
        return response;
    }
}
