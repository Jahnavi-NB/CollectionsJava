package com.crimsonlogic.setexamples;

import com.crimsonlogic.listexamples.userdefinedobjectscollectins.ElementsNotFoundException;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;

public class HashSetExample {
    HashSet<String> departmentDetailsSet = new HashSet<>();
    Scanner sc = new Scanner(System.in);
    public HashSet<String> addElementsInHashSet(){
        System.out.println("Enter the no. of Departments in the company : ");
        int noOfDepartments = sc.nextInt();
        System.out.println("Enter the Department names in the company to store in HashSet : ");
        for(int i =0;i < noOfDepartments ;i++){
            System.out.println("Enter the Department name to add in the HashSet : ");
            String departmentName = sc.next();
            departmentDetailsSet.add(departmentName);
        }
        System.out.println("Department: " + departmentDetailsSet);
        return departmentDetailsSet;
    }


    public void displayDepartmentDetailsUsingIterator() {
        // iterator() method is used to get the iterator object from the HshSet
        // iterator is used to traverse the elements in the HashSet
        // for each loop is not used to traverse the elements in the HashSet
        // because it does not guarantee the order of the elements
        //
        Iterator<String> departmentDetailsIteratorToRemove = departmentDetailsSet.iterator();
        System.out.println("Departments in the company: ");
        // hasNext() method is used to check if there are more elements in HashSet
        while (departmentDetailsIteratorToRemove.hasNext()) {
            // next() method is used to get the next element in the HashSet
            String departmentName = departmentDetailsIteratorToRemove.next();
            System.out.println(departmentName);
        }
    }
    public void traverseAndRemoveElementFromHashSetUsingIterator() {
        Iterator<String> iterator = departmentDetailsSet.iterator();

        System.out.println("Enter the department name to remove: ");
        String departmentName = sc.next();
        boolean found = false;
        while (iterator.hasNext()) {
            String department = iterator.next();
            if (department.equalsIgnoreCase(departmentName)) {
                iterator.remove();   // Safe removal while traversing
                found = true;
                System.out.println("Department removed successfully.");
                break;
            }
        }
        if (!found) {
            System.out.println("Department not found.");
        }
        System.out.println("Departments after removal: " + departmentDetailsSet);
    }
    public void traverseAndRemoveElement() {
        Iterator<String> departmentIterator = departmentDetailsSet.iterator();
        System.out.println("Enter the department name you want to remove:");
        String departmentNameToRemove = sc.nextLine();
        while (departmentIterator.hasNext()) {
            String currentDepartment = departmentIterator.next();
            if (currentDepartment.equalsIgnoreCase(departmentNameToRemove)) {
                departmentIterator.remove();
                System.out.println("Department removed successfully.");
                break;
            }
        }

    }

    public void removeDepartmentDetailsFromHashSet(){
        System.out.println("Enter the Department name to remove from the HashSet");
        String departmentToRemove = sc.next();
    }
    public void searchDepartmentDetailsfromHashSetWithException(){
        Iterator<String> departmentIteratorToRemove = departmentDetailsSet.iterator();
        System.out.println("Enter the department name to remove from the HashSet");
        String departmentNameToSearch = sc.next();
        boolean flag = true;
        String found = null;
        try{
            while(departmentIteratorToRemove.hasNext()){
                if(departmentNameToSearch.equals(departmentIteratorToRemove.next())){
                    found = departmentNameToSearch;
                    break;
                }else{
                    flag = false;
                }
            }
            if(flag){
                throw new ElementsNotFoundException("Department name " + departmentNameToSearch +" not found in the HshSet");
            }

        } catch(ElementsNotFoundException ef){
            System.out.println(ef.getMessage());
        }
    }
}

