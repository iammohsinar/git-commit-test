package com.my.util;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

  public static void main(String[] args) {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    System.out.printf("Hello and welcome!");
    hi();
   newFeature();
   goodBye();
  }

  private static void newFeature() {
    int i = 1;
    while (i <= 15) {
      if(i == 7) {
        System.out.println("value : " + i);
        break;
      }
        System.out.println("Else value : " + i);
      i++;
    }
  }

  private static void goodBye() {
    System.out.println("SIT");
    System.out.println("good bye..!");
  }

  private static void hi() {
    System.out.println("hi..!");
    System.out.println("this is for SIT feature");
  }


  private static void newUpdatedFeature() {
    System.out.println("new feature method added");
  }

  private static void aNewMethod() {
    System.out.println("A new feature method added");
  }
  
private void myNewMergeConflictMethod(){
  System.out.println("this is test merge conflict method");
}

private void myNewMergeMethod() {
    System.out.println("new method trying.....!");
}

}
