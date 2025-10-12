package iuh.fit.se.ltwww_java_tuan06_dominhhung;


import org.springframework.context.ApplicationContext;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    private static ApplicationContext context;
    public static void main(String[] args) {
        context = new ClassPathXmlApplicationContext("beans.xml");
//
//        Student student1 = context.getBean("student2", Student.class);
//        System.out.println(student1);

        Student student2 = context.getBean("student2", Student.class);
        System.out.println("Student 2 (Setter): " + student2);

        Student student3 = context.getBean("student3", Student.class);
        System.out.println("Student 3 (Constructor): " + student3);
    }
}