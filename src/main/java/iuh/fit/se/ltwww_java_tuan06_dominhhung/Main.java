package iuh.fit.se.ltwww_java_tuan06_dominhhung;


import org.springframework.context.ApplicationContext;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    private static ApplicationContext context;
    public static void main(String[] args) {
        context = new ClassPathXmlApplicationContext("beans.xml");

        // Nhớ import class Student đúng (đã import ở dòng đầu tiên)
        Student student1 = context.getBean("student2", Student.class);
        System.out.println(student1);
    }
}