//4 pillars
// Encapsulation
// inheritance
// polymorphism
// interferance

import java.util.Scanner;

class School{
    void Display()
    {
        System.out.println("Welcome to school");
        
    }
    void Display(int a)
    {
        System.out.println("Hello World");
    }

    void Display(int a, int b){
        System.out.println("hi");
    }

    public static void main(String[] args){
        School obj = new School();
        obj.Display(10,20);

    }
}