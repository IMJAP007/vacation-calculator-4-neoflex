package ru.neolfex.vacationCalculator;

import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import ru.neolfex.vacationCalculator.objects.Holiday;
import ru.neolfex.vacationCalculator.repositories.HolidayRepository;


@Component
@AllArgsConstructor
public class InsertData implements CommandLineRunner {
    private HolidayRepository holidayRepository;

    @Override
    public void run(String... args) throws Exception {
        holidayRepository.save(new Holiday(LocalDate.of(2026, 1, 1)));
        holidayRepository.save(new Holiday(LocalDate.of(2026, 1, 2)));
        holidayRepository.save(new Holiday(LocalDate.of(2026, 1, 5)));
        holidayRepository.save(new Holiday(LocalDate.of(2026, 1, 6)));
        holidayRepository.save(new Holiday(LocalDate.of(2026, 1, 7)));
        holidayRepository.save(new Holiday(LocalDate.of(2026, 1, 8)));
        holidayRepository.save(new Holiday(LocalDate.of(2026, 1, 9)));

        holidayRepository.save(new Holiday(LocalDate.of(2026, 2, 23)));

        holidayRepository.save(new Holiday(LocalDate.of(2026, 3, 9)));

        holidayRepository.save(new Holiday(LocalDate.of(2026, 5, 1)));
        holidayRepository.save(new Holiday(LocalDate.of(2026, 5, 2)));

        holidayRepository.save(new Holiday(LocalDate.of(2026, 6, 12)));

        holidayRepository.save(new Holiday(LocalDate.of(2026, 10, 4)));

        holidayRepository.save(new Holiday(LocalDate.of(2026, 12, 31)));
    }

}
