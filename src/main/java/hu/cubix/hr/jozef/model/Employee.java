package hu.cubix.hr.jozef.model;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

public class Employee {


    public Long id;
    public String name;
    public String job;
    public int salary;
    public LocalDateTime startOfWork;

    public Employee() {

    }

    public Employee(Long id, String name, String job, int salary, LocalDateTime startOfWork) {
        this.id = id;
        this.name = name;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
