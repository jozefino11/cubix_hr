package hu.cubix.hr.jozef.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

public class EmployeeDto {

    public Long id;

    @NotEmpty
    public String job;

    @Positive
    public int salary;

    @PastOrPresent
    public LocalDateTime startOfWork;

    public EmployeeDto(){
    }

    public EmployeeDto(Long id, String job, int salary, LocalDateTime startOfWork) {
        this.id = id;
        this.job = job;
        this.salary = salary;
        this.startOfWork = startOfWork;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public LocalDateTime getStartOfWork() {
        return startOfWork;
    }

    public void setStartOfWork(LocalDateTime startOfWork) {
        this.startOfWork = startOfWork;
    }
}
