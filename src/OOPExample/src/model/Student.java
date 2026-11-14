package OOPExample.src.model;

public class Student {
    private String surname;
    private String name;
    private boolean gender;
    private int age;
    private int studBilet;
    private boolean editAge;

    {
        gender = true;
    }

    public Student(String surname, String name, boolean gender, int age, int studBilet) {
        this.surname = surname;
        this.name = name;
        this.age = age;
        this.studBilet = studBilet;
        this.gender = gender;
    }

    public Student(int age, int studBilet){
        this.age = age;
        this.studBilet = studBilet;
    }

    public String getSurname() {
        return surname;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getStudBilet() {
        return studBilet;
    }

    public boolean isGender() {
        return gender;
    }

    public void setAge(int age){
        if (!editAge) {
            throw new IllegalArgumentException("У пользователя нет прав на изменение возраста");
        }
        if (age == this.age) {
            System.out.println("Возраст остался прежним");
        }
        if (age > 0 && age < 99) {
            this.age = age;
        } else {
            throw new IllegalArgumentException("Возраст не может превышать 99 и быть ниже 0");
        }
    }

    public void setStudBilet(int studBilet){
        this.studBilet = studBilet;
    }

    public void setGender(boolean gender){
        this.gender = gender;
    }

    public void setEditAge(boolean editAge, int pass) {
        if (pass == 111) {
            this.editAge = editAge;
        } else {
            throw new IllegalArgumentException("У пользователя нет прав");
        }
    }
}
