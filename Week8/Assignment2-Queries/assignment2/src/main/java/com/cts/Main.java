package com.cts;

import java.math.BigDecimal;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

import com.cts.entity.Employee;

public class Main {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("assignment2");

        try (EntityManager em = emf.createEntityManager()) {
            seedEmployees(em);

            runHqlQueries(em);
            runNativeSqlQueries(em);
            runJpqlQueries(em);
            runCriteriaQueries(em);
        } finally {
            emf.close();
        }
    }

    private static void seedEmployees(EntityManager em) {
        em.getTransaction().begin();

        try {
            String jpql = "SELECT COUNT(e) FROM Employee e";
            Long employeeCount = em.createQuery(jpql, Long.class).getSingleResult();

            if (employeeCount == 0) {
                em.persist(new Employee("Rahul", "Sharma", new BigDecimal("45000")));
                em.persist(new Employee("Priya", "Patel", new BigDecimal("55000")));
                em.persist(new Employee("Amit", "Verma", new BigDecimal("30000")));
                em.persist(new Employee("Ananya", "Sharma", new BigDecimal("60000")));
                em.persist(new Employee("Rahul", "Gupta", new BigDecimal("75000")));
                em.persist(new Employee("Neha", "Singh", new BigDecimal("40000")));
            }

            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        }
    }

    private static void runHqlQueries(EntityManager em) {
        System.out.println("\n=== Assignment 1: HQL ===");

        String hql = "FROM Employee";
        TypedQuery<Employee> query = em.createQuery(hql, Employee.class);
        List<Employee> employees = query.getResultList();
        printEmployees("All employees", employees);

        hql = "FROM Employee e WHERE e.salary > 40000";
        query = em.createQuery(hql, Employee.class);
        employees = query.getResultList();
        printEmployees("Salary greater than 40000", employees);

        hql = "FROM Employee e WHERE e.firstName = 'Rahul'";
        query = em.createQuery(hql, Employee.class);
        employees = query.getResultList();
        printEmployees("First name Rahul", employees);

        hql = "FROM Employee e ORDER BY e.salary DESC";
        query = em.createQuery(hql, Employee.class);
        employees = query.getResultList();
        printEmployees("Ordered by salary descending", employees);

        hql = "SELECT MAX(e.salary), MIN(e.salary), AVG(e.salary) FROM Employee e";
        Object[] aggregation = em.createQuery(hql, Object[].class).getSingleResult();
        System.out.printf("Salary aggregation (max, min, avg): %s, %s, %s%n",
                aggregation[0], aggregation[1], aggregation[2]);
    }

    private static void runNativeSqlQueries(EntityManager em) {
        System.out.println("\n=== Assignment 2: Native SQL ===");

        String sql = "SELECT * FROM Employee_JPA1";
        Query query = em.createNativeQuery(sql, Employee.class);
        List<Employee> employees = query.getResultList();
        printEmployees("All employees", employees);

        sql = "SELECT * FROM Employee_JPA1 WHERE salary > 50000";
        query = em.createNativeQuery(sql, Employee.class);
        employees = query.getResultList();
        printEmployees("Salary greater than 50000", employees);

        sql = "SELECT * FROM Employee_JPA1 WHERE lastName = 'Sharma'";
        query = em.createNativeQuery(sql, Employee.class);
        employees = query.getResultList();
        printEmployees("Last name Sharma", employees);

        sql = "SELECT * FROM Employee_JPA1 ORDER BY salary ASC";
        query = em.createNativeQuery(sql, Employee.class);
        employees = query.getResultList();
        printEmployees("Ordered by salary ascending", employees);

        sql = "SELECT SUM(salary), AVG(salary) FROM Employee_JPA1";
        Object[] aggregation = (Object[]) em.createNativeQuery(sql).getSingleResult();
        System.out.printf("Salary aggregation (total, average): %s, %s%n",
                aggregation[0], aggregation[1]);
    }

    private static void runJpqlQueries(EntityManager em) {
        System.out.println("\n=== Assignment 3: JPQL ===");

        String jpql = "SELECT e FROM Employee e";
        TypedQuery<Employee> query = em.createQuery(jpql, Employee.class);
        List<Employee> employees = query.getResultList();
        printEmployees("All employees", employees);

        jpql = "SELECT e FROM Employee e WHERE e.salary BETWEEN 30000 AND 60000";
        query = em.createQuery(jpql, Employee.class);
        employees = query.getResultList();
        printEmployees("Salary between 30000 and 60000", employees);

        jpql = "SELECT e FROM Employee e WHERE e.firstName LIKE 'A%'";
        query = em.createQuery(jpql, Employee.class);
        employees = query.getResultList();
        printEmployees("First name starting with A", employees);

        jpql = "SELECT COUNT(e) FROM Employee e";
        Long employeeCount = em.createQuery(jpql, Long.class).getSingleResult();
        System.out.println("Employee count: " + employeeCount);

        jpql = "SELECT e.firstName, e.salary FROM Employee e";
        List<Object[]> namesAndSalaries =
                em.createQuery(jpql, Object[].class).getResultList();
        System.out.println("First name and salary:");
        namesAndSalaries.stream()
                .forEach(row -> System.out.printf("  %s, %s%n", row[0], row[1]));
    }

    private static void runCriteriaQueries(EntityManager em) {
        System.out.println("\n=== Assignment 4: Criteria API ===");

        CriteriaBuilder cb = em.getCriteriaBuilder();

        CriteriaQuery<Employee> cq = cb.createQuery(Employee.class);
        Root<Employee> root = cq.from(Employee.class);
        cq.select(root);
        List<Employee> employees = em.createQuery(cq).getResultList();
        printEmployees("All employees", employees);

        CriteriaQuery<Employee> cq1 = cb.createQuery(Employee.class);
        Root<Employee> root1 = cq1.from(Employee.class);
        cq1.select(root1)
                .where(cb.gt(root1.get("salary"), new BigDecimal("50000")));
        List<Employee> highPaidEmployees = em.createQuery(cq1).getResultList();
        printEmployees("Salary greater than 50000", highPaidEmployees);

        CriteriaQuery<Employee> cq2 = cb.createQuery(Employee.class);
        Root<Employee> root2 = cq2.from(Employee.class);
        cq2.select(root2)
                .where(cb.equal(root2.get("firstName"), "Priya"));
        List<Employee> priyaEmployees = em.createQuery(cq2).getResultList();
        printEmployees("First name Priya", priyaEmployees);

        CriteriaQuery<Employee> cq3 = cb.createQuery(Employee.class);
        Root<Employee> root3 = cq3.from(Employee.class);
        cq3.select(root3)
                .orderBy(cb.desc(root3.get("salary")));
        List<Employee> sortedEmployees = em.createQuery(cq3).getResultList();
        printEmployees("Ordered by salary descending", sortedEmployees);

        CriteriaQuery<Double> cq4 = cb.createQuery(Double.class);
        Root<Employee> root4 = cq4.from(Employee.class);
        cq4.select(cb.avg(root4.get("salary")));
        Double averageSalary = em.createQuery(cq4).getSingleResult();
        System.out.println("Average salary: " + averageSalary);
    }

    private static void printEmployees(String label, List<Employee> employees) {
        System.out.println(label + ":");
        employees.stream().forEach(employee ->
                System.out.printf("  %s%n", employee));
    }
}
