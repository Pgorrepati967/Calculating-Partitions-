/////////////////////////////// FILE HEADER //////////////////////////////////
//
// Title: tester Code to check Partition Calculator is working properly)
// Course: CS 300 Fall 2024
//
// Author: Praneeth Gorrepati
// Email: pgorrepati@wisc.edu
// Lecturer: Blerina Gkotse
//
//////////////////////// ASSISTANCE/HELP CITATIONS ////////////////////////////
//
// Persons: none
// Online Sources: docs.oracle.com and javapoint.com to check to find certain methods and understand
/////////////////////////////// what some methods did
//
//
///////////////////////////////////////////////////////////////////////////////
import java.util.ArrayList;
import java.util.Random;
/**
 * A tester class for the PartitionCalculator. It contains various tests to check the
 * correctness of the methods numOfPartitions, calculatePartitions, calculateAllPermutations
 *
 */
public class PartitionCalculatorTester {

  /**
   * Tests the correctness of PartitionCalculator.numOfPartitions method for base cases n = 1 and n
   * = 2. This should also account for unexpected exceptions that MAY occur.
   * 
   * @return true if it passes all test cases, false otherwise
   */
  public static boolean testNumOfPartitionsBase() {
    try {
      int num1 = PartitionCalculator.numOfPartitions(1);
      int num2 = PartitionCalculator.numOfPartitions(2);
      if (num1 != TesterUtility.getPartitionCount(1)) {
        return false;
      }
      if (num2 != TesterUtility.getPartitionCount(2)) {
        return false;
      }
    } catch (Exception e) {
      return false;
    }
    return true;
  }

  /**
   * Tests the correctness of PartitionCalculator.numOfPartitions method for recursive cases with n
   * >= 3. There must be a total of 3 test cases. This should also account for unexpected exceptions
   * that MAY occur.
   * 
   * @return true if it passes all test cases, false otherwise
   */
  public static boolean testNumOfPartitionsRecursive() {
    try {
      int num1 = PartitionCalculator.numOfPartitions(3);
      int num2 = PartitionCalculator.numOfPartitions(4);
      int num3 = PartitionCalculator.numOfPartitions(5);
      if (num1 != TesterUtility.getPartitionCount(3)) {
        return false;
      }
      if (num2 != TesterUtility.getPartitionCount(4)) {
        return false;
      }
      if (num3 != TesterUtility.getPartitionCount(5)) {
        return false;
      }
    } catch (Exception e) {
      return false;
    }
    return true;
  }

  /**
   * Tests the correctness of PartitionCalculator.numOfPartitions method for multiple random cases
   * of N. (See write-up for more details). This should also account for unexpected exceptions that
   * MAY occur.
   * 
   * @return true if it passes all test cases, false otherwise
   */
  public static boolean testNumOfPartitionsFuzz() {
    int numTests = (int) (Math.random() * 100) + 100;
    try {
      for (int i = 0; i < numTests; i++) {
        int random = (int) (Math.random() * 50) + 1;
        int num = PartitionCalculator.numOfPartitions(random);
        if (num != TesterUtility.getPartitionCount(random)) {
          return false;
        }
      }
    } catch (Exception e) {
      System.out.println(e);
      return false;
    }
    return true;
  }

  /**
   * Tests the correctness of PartitionCalculator.calculatePartitions method for base cases n = 1
   * and n = 2. This should also account for unexpected exceptions that MAY occur.
   * 
   * @return true if it passes all test cases, false otherwise
   */
  public static boolean testCalcPartitionsBase() {
    try {
      ArrayList<Partition> calc1 = PartitionCalculator.calculatePartitions(1);
      ArrayList<Partition> calc2 = PartitionCalculator.calculatePartitions(2);
      if (!TesterUtility.comparePartitionLists(calc1, TesterUtility.getPartitions(1, false),
          false)) {
        return false;
      }
      if (!TesterUtility.comparePartitionLists(calc2, TesterUtility.getPartitions(2, false),
          false)) {
        return false;
      }
    } catch (Exception e) {
      return false;
    }
    return true;
  }


  /**
   * Tests the correctness of PartitionCalculator.calculatePartitions method for recursive cases
   * with n >= 3. There must be a total of 3 test cases. This should also account for unexpected
   * exceptions that MAY occur.
   * 
   * @return true if it passes all test cases, false otherwise
   */
  public static boolean testCalcPartitionsRecursive() {
    try {
      ArrayList<Partition> calc1 = PartitionCalculator.calculatePartitions(3);
      ArrayList<Partition> calc2 = PartitionCalculator.calculatePartitions(4);
      ArrayList<Partition> calc3 = PartitionCalculator.calculatePartitions(5);
      if (!TesterUtility.comparePartitionLists(calc1, TesterUtility.getPartitions(3, false),
          false)) {
        return false;
      }
      if (!TesterUtility.comparePartitionLists(calc2, TesterUtility.getPartitions(4, false),
          false)) {
        return false;
      }
      if (!TesterUtility.comparePartitionLists(calc3, TesterUtility.getPartitions(5, false),
          false)) {
        return false;
      }
    } catch (Exception e) {
      return false;
    }
    return true;
  }

  /**
   * Tests the correctness of PartitionCalculator.calculatePartitions method for multiple random
   * cases of N. (See write-up for more details). This should also account for unexpected exceptions
   * that MAY occur.
   * 
   * @return true if it passes all test cases, false otherwise
   */
  public static boolean testCalcPartitionsFuzz() {
    int numTests = (int) (Math.random() * 20) + 1;
    try {
      for (int i = 0; i < numTests; i++) {
        int random = (int) (Math.random() * 35) + 1;
        ArrayList<Partition> calc1 = PartitionCalculator.calculatePartitions(random);
        if (!TesterUtility.comparePartitionLists(calc1, TesterUtility.getPartitions(random, false),
            false)) {
          return false;
        }
      }
    } catch (Exception e) {
      return false;
    }
    return true;
  }

  /**
   * Tests the correctness of PartitionCalculator.calculateAllPermuations method for base cases n =
   * 1 and n = 2. This should also account for unexpected exceptions that MAY occur.
   * 
   * @return true if it passes all test cases, false otherwise
   */
  public static boolean testCalculateAllPermutationsBase() {
    try {
      ArrayList<Partition> calc1 = PartitionCalculator.calculatePartitions(1);
      ArrayList<Partition> permu1 = PartitionCalculator.calculateAllPermutations(calc1);
      ArrayList<Partition> calc2 = PartitionCalculator.calculatePartitions(2);
      ArrayList<Partition> permu2 = PartitionCalculator.calculateAllPermutations(calc2);
      if (!TesterUtility.comparePartitionLists(permu1, TesterUtility.getPartitions(1, true),
          true)) {
        return false;
      }
      if (!TesterUtility.comparePartitionLists(permu2, TesterUtility.getPartitions(2, true),
          true)) {
        return false;
      }
    } catch (Exception e) {
      return false;
    }
    return true;
  }

  /**
   * Tests the correctness of PartitionCalculator.calculateAllPermutations method for recursive
   * cases with n >= 3. There must be a total of 3 test cases. This should also account for
   * unexpected exceptions that MAY occur.
   * 
   * @return true if it passes all test cases, false otherwise
   */
  public static boolean testCalculateAllPermutationsRecursive() {
    try {
      ArrayList<Partition> calc1 = PartitionCalculator.calculatePartitions(20);
      ArrayList<Partition> permu1 = PartitionCalculator.calculateAllPermutations(calc1);
      ArrayList<Partition> calc2 = PartitionCalculator.calculatePartitions(4);
      ArrayList<Partition> permu2 = PartitionCalculator.calculateAllPermutations(calc2);
      ArrayList<Partition> calc3 = PartitionCalculator.calculatePartitions(5);
      ArrayList<Partition> permu3 = PartitionCalculator.calculateAllPermutations(calc3);
      if (!TesterUtility.comparePartitionLists(permu1, TesterUtility.getPartitions(20, true),
          true)) {
        return false;
      }
      if (!TesterUtility.comparePartitionLists(permu2, TesterUtility.getPartitions(4, true),
          true)) {
        return false;
      }
      if (!TesterUtility.comparePartitionLists(permu3, TesterUtility.getPartitions(5, true),
          true)) {
        return false;
      }
    } catch (Exception e) {
      return false;
    }
    return true;
  }

  /**
   * Runs and outputs the results of all tester methods.
   * 
   * @return true if all tests return true, false otherwise
   * @author Michelle Jensen
   */
  public static boolean runAllTests() {
    boolean test1 = testNumOfPartitionsBase();
    System.out.println("testNumOfPartitionsBase(): " + (test1 ? "PASS" : "FAIL"));

    boolean test2 = testNumOfPartitionsRecursive();
    System.out.println("testNumOfPartitionsRecursive(): " + (test2 ? "PASS" : "FAIL"));

    boolean test3 = testCalcPartitionsBase();
    System.out.println("testUniquePartitionsBase(): " + (test3 ? "PASS" : "FAIL"));

    boolean test4 = testCalcPartitionsRecursive();
    System.out.println("testUniquePartitionsRecursive(): " + (test4 ? "PASS" : "FAIL"));

    boolean test5 = testCalculateAllPermutationsBase();
    System.out.println("testCalculateAllPermutationsBase(): " + (test5 ? "PASS" : "FAIL"));

    boolean test6 = testCalculateAllPermutationsRecursive();
    System.out.println("testCalculateAllPermutationsRecursive(): " + (test6 ? "PASS" : "FAIL"));

    boolean test7 = testNumOfPartitionsFuzz();
    System.out.println("testNumOfPartitionsFuzz(): " + (test7 ? "PASS" : "FAIL"));

    boolean test8 = testCalcPartitionsFuzz();
    System.out.println("testUniquePartitionsFuzz(): " + (test8 ? "PASS" : "FAIL"));

    return test1 && test2 && test3 && test4 && test5 && test6 && test7 && test8;
  }

  public static void main(String[] args) {
    System.out.println("runAllTest(): " + (runAllTests() ? "PASS" : "FAIL"));
  }
}
