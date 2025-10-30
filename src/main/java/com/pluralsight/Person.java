package com.pluralsight;

public class Person implements Comparable<Person>{
    private String firstName;
    private String lastName;
    private int age;

    public Person(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    @Override
    public int compareTo(Person person) {
        int last = this.lastName.compareTo(person.lastName);
        int first = this.firstName.compareTo(person.firstName);
        int ageCompare = Math.max(this.age, person.age);
        if (last == 0) {
            if (first == 0) {
                if(this.age== person.age)
                    return 0;
                else if(this.age>person.age)
                    return 1;
                else
                    return -1;
            } else return first;
        } else return last;
    }

    @Override
    public String toString() {
        return "Person{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", age=" + age +
                '}';
    }
}
