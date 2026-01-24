package ru.neolfex.vacationCalculator.controller;

import java.time.DayOfWeek;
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
        int workingDaysCount = 0;
        int totalWorkingDays;

        if (request.getVacationStart() != null && request.getVacationEnd() != null) {
            
            LocalDate dateIterator = request.getVacationStart();
            while (dateIterator.isBefore(request.getVacationEnd().plusDays(1))) {
                if (isWorkingDay(dateIterator, holidays)) {
                    workingDaysCount++;
                }
                dateIterator = dateIterator.plusDays(1);
            }

            totalWorkingDays = workingDaysCount;
        }
        else {
            totalWorkingDays = request.getVacationDays();
        }

        double pay = (request.getSalary() / (12*29.3)) * totalWorkingDays;
        pay = Math.round(pay * 100.0) / 100.0;
        Response response = new Response();
        
        response.setPay(pay);
        
        return response;
    }

    private boolean isWorkingDay(LocalDate date, List<LocalDate> holydays){
        DayOfWeek dayOfWeek = date.getDayOfWeek();

        if (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY || holydays.contains(date)) {
            return false;
        }
        else return true;
    }
}
