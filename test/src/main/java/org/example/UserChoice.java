package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.*;
import java.util.regex.*;

public class UserChoice {
   private static Scanner scanner = new Scanner(System.in);

//   private static List<Student> students = new ArrayList<>();
//   private static List<Teacher> teachers = new ArrayList<>();
//   private static List<Course> courses = new ArrayList<>();

   public static void main(String[] args) {
      // I want this printing out first to prompt the user on what to do next
      System.out.println("Welcome to Advanced Inc \n");
      System.out.println("Choose the school name: ");
      //this method below is for the beginning of the sequence
      schoolName();
   }

   private static void schoolName() {
      //this while loop allows a checker for profanity or numbers to check the name before it stores it.
      while(true){
      // assigning the school a scanner
      String school = scanner.nextLine();
      //this is implementing the profanity checker
      if (containsProfanity(school) || containsNumbers(school)) {
         System.out.println("Uh oh, that is not allowed. Try again");
         //restarts the process to ask the name for the school
         schoolName();
      } else {
         //accepts the value and stores it. Initiates the next prompt
         TeacherQuantity();
         break;
      }
   }
}

   private static void TeacherQuantity() {
      System.out.println("How many teachers should be in this school?");
      int teacherQuantity = -1;
      while(true){
         try{
           teacherQuantity = scanner.nextInt();
            scanner.nextLine();
            if(teacherQuantity > 0) {
               break;
            }else {
               System.out.println("Enter a number above ZERO");
            }
         } catch (InputMismatchException e) {
            System.out.println("Uh oh, please enter a number. Try again");
            scanner.next();
         }
      }
      collectTeacherNames(teacherQuantity);
      courseQuantity();
   }

   public static String getTeacherName(int i){
      while(true){
         System.out.println("What should this teacher be called?");
         String teacherName = scanner.nextLine();
         if (containsProfanity(teacherName) || containsNumbers(teacherName)) {
            System.out.println("Uh oh, that is not allowed. Try again");
         }else {
            return teacherName;
         }
      }
   }

   //Create the course process

   private static void courseQuantity() {
      System.out.println("How many course should this school have?");
      int courseQuantity = -1;
      while(true){
         try{
            courseQuantity = scanner.nextInt();
            scanner.nextLine();
            if(courseQuantity > 0) {
               break;
            }else {
               System.out.println("Enter a number above ZERO");
            }
         } catch (InputMismatchException e) {
            System.out.println("Uh oh, please enter a number. Try again");
            scanner.next();
         }
      }
      collectCourseNames(courseQuantity);
   }

   private static void collectCourseNames(int CourseQuantity){
      String[] courseNames = new String[CourseQuantity];
      for(int i = 0; i < CourseQuantity; i++){
         courseNames[i] = getCourseName(i);
      }
      //For testing purpose
      System.out.println("course names:");
      for(String name : courseNames){
         System.out.println(name);
      }
   }

   public static String getCourseName(int i){
      while(true){
         System.out.println("What should this course be called?");
         String getCourseName = scanner.nextLine();
         if (containsProfanity(getCourseName) || containsNumbers(getCourseName)) {
            System.out.println("Uh oh, that is not allowed. Try again");
         }else {
            return getCourseName;
         }
      }
   }



   private static void collectTeacherNames(int TeacherQuantity){
      String[] teacherNames = new String[TeacherQuantity];
      for(int i = 0; i < TeacherQuantity; i++){
         teacherNames[i] = getTeacherName(i);
      }
      //For testing purpose
      System.out.println("Teacher names:");
      for(String name : teacherNames){
         System.out.println(name);
      }
   }

   //Begins the commands for the next course of action

   public static void commandMenu(){
      boolean exit = false;
      while(!exit){
         System.out.println("Please select from the following options");
         System.out.println("1. ENROLL");
         System.out.println("2. ASSIGN");
         System.out.println("3. SHOW COURSES");
         System.out.println("4. LOOKUP COURSE");
         System.out.println("5. SHOW STUDENTS");
         System.out.println("6. LOOKUP STUDENT");
         System.out.println("7. SHOW TEACHERS");
         System.out.println("8. LOOKUP TEACHER");
         System.out.println("9. SHOW PROFIT");
         System.out.println("0. EXIT");
         System.out.println("SELECT THE NUMBER: ");

         int selection = scanner.nextInt();
//         switch (selection){
//            case 1:
//               enroll();
//               break;
//            case 2:
//               assign();
//               break;
//            case 3:
//               showCourses();
//               break;
//            case 4:
//               lookupCourse();
//               break;
//            case 5:
//               showStudents();
//               break;
//            case 6:
//               lookupStudent();
//               break;
//            case 7:
//               lookupTeachers();
//               break;
//            case 8:
//               showTeachers();
//               break;
//            case 9:
//               showProfit();
//               break;
//            case 0:
//               exit = true;
//               break;
//         }
      }
   }


public static void moneySpent(int[] Salaries, int courseBookCost){
      int totalSalary = 0;

      for(int salary : salaries){
         totalSalary += salary;
      }
      int totalSpent = totalSalary + courseBookCost;
   System.out.println("Total cost : " + totalSpent);

}




   public static boolean containsProfanity(String input) {
      List<String> profanities = Arrays.asList("fuck", "bitch", "asshole", "cunt");
      for (String profanity : profanities) {
         if (input.toLowerCase().contains(profanity)) {
            return true;
         }
      }
      return false;
   }

   private static boolean containsNumbers(String input){
      Pattern pattern = Pattern.compile("\\d");
      Matcher matcher = pattern.matcher(input);
      return matcher.find();
   }
}
