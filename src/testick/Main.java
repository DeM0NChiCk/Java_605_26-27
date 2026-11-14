package testick;

import OOPExample.src.model.Student;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello testick");
        String[] nameStudent = {"Dima", "Cucumber", "Pomidor"};
        int[] age = {23, 32, 2};
        int[] index = {1, 2, 3};

        Student student1 = new Student("Toropov", "Dima", true, 23, 234234);
        Student student2 = new Student("Kunjutovic", "Cucumber", true, 32, 234234);
        Student student3 = new Student("Potato", "Pomidor", true, 5, 234234);

        System.out.println( index[0] + nameStudent[2] + age[1]);
        System.out.println( student1.getName() + student1.getAge());
//        student1.age = 823508325;
//        System.out.println( student1.name + student1.age);
        student1.setEditAge(true, 111);
        student1.setAge(23);
        System.out.println( student1.getName() + student1.getAge());


    }
}
