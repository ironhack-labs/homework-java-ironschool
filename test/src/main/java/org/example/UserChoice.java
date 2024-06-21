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
      System.out.println("Welcome to Advanced Inc \n");
      System.out.println("Choose the school name: ");
      schoolName();
   }

   private static void schoolName() {
      while(true){

      String school = scanner.nextLine();
      if (containsProfanity(school) || containsNumbers(school)) {
         System.out.println("Uh oh, that is not allowed. Try again");
         schoolName();
      } else {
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
