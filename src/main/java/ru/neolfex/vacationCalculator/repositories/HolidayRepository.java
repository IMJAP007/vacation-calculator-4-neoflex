package ru.neolfex.vacationCalculator.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import ru.neolfex.vacationCalculator.objects.Holiday;

public interface HolidayRepository extends JpaRepository<Holiday, Long> {

}
