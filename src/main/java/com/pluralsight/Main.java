package com.pluralsight;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Person> family = new ArrayList<>();

        family.add( new Person("Dana", "Wyatt", 63) );
        family.add( new Person("Zachary", "Westly", 31) );
        family.add( new Person("Elisha", "Aslan", 14) );
        family.add( new Person("Ian", "Auston", 16) );
        family.add( new Person("Zephaniah", "Hughes", 9) );
        family.add( new Person("Ezra", "Aiden", 17) );

        Collections.sort(family);

        System.out.println("===================List Separator=================");

        for(Person p:family){
            System.out.printf("First name: %s Last name: %s Age: %d \n",p.getFirstName(),p.getLastName(),p.getAge());
        }




    }
}
