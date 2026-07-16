package com.crimsonlogic.listexamples;
import java.util.ArrayList;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
public class ArrayListExamples {
    List<Integer> numberList = new ArrayList<>();
    Scanner sc = new Scanner(System.in);
    public void addElementsInArrayList(){
        System.out.println("Enter the number of elements you want to" +
                " add in the ArrayList");
        // size is a method to the length of the Arraylist
        // before java 8 initial size was 10, after java 8 initial size is 0
        int sizeOfList = sc.nextInt();
        for(int i=0;i< sizeOfList;i++){
            System.out.println("Enter the elements to add in the List ");
            int element = sc.nextInt();
            numberList.add(element);

        }
        System.out.println("element");
        // to print the elements stored in the arraylist
        System.out.println("Elements added in the arraylist : " + numberList);
        // to check the size of the arraylist
        System.out.println(numberList.size());

    }
}
