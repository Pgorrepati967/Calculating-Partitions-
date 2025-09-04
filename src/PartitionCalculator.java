/////////////////////////////// FILE HEADER //////////////////////////////////
//
// Title: Class with code to create Partitions for a certain N value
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

/**
 * A class where we find all partitions or permutations of N
 *
 */
public class PartitionCalculator {
  /**
   * method to calculate how many partitions does the a number(N) have
   * 
   * @param int N where N represents a number
   * @return int size of ArrayList
   */
  public static int numOfPartitions(int N) {
    ArrayList<Partition> numOfPartitions = calculatePartitions(N);
    return numOfPartitions.size();
  }

  /**
   * method to calculate a partitions of a number(N)
   * 
   * @param int N where N represents a number
   * @return ArrayList of all partitions
   */

  public static ArrayList<Partition> calculatePartitions(int N) {
    ArrayList<Partition> calculatePartitions = new ArrayList<Partition>();
    calculatePartitions = recursePartitions(N, false);
    return calculatePartitions;
  }

  /**
   * a recursive method to calculate each Partition of a number(N)
   * 
   * @param int     N where N represents a number
   * @param boolean permutationsAllowed which sets if partitions with same values, but different
   *                order are allowed
   * @return ArrayList of all partitions
   */
  private static ArrayList<Partition> recursePartitions(int N, boolean permutatiosAllowed) {
    Partition.orderMatters = permutatiosAllowed; // check to see if partitions with the same numbers
                                                 // just not in same spot(permutations) are allowed
    ArrayList<Partition> partitions = new ArrayList<Partition>();
    if (N == 0) {
      return partitions; // returns blank arraylist to end the recursion
    }
    for (int i = 1; i <= N; i++) { // loop to make all partitions add up to equal N
      for (Partition partition2 : recursePartitions(N - i, permutatiosAllowed)) { // creates all
                                                                                  // partitions that
                                                                                  // sum to
        // N-i
        Partition partition3 = new Partition(N);
        partition3.addNumber(i); // start of a number i into partition
        for (int j = 0; j < partition2.getAllNums().size(); j++) {
          partition3.addNumber(partition2.getNumAt(j)); // add all partitions that sum up to equal
                                                        // N-i
        }
        if (partition3.getSum() == N) { // checks to make sure the sum equals N
          boolean alreadyIncluded = false;
          for (Partition partition4 : partitions) {
            if (partition3.equals(partition4)) { // makes sure the partition is not already included
              alreadyIncluded = true;
            }
          }
          if (!alreadyIncluded) {
            partitions.add(partition3); // adds any partitions into arraylist that were not already
                                        // inside of it
          }
        }
      }
    }
    Partition partition = new Partition(N); // always add the partition with only N
    partition.addNumber(N);
    partitions.add(partition);
    return partitions;
  }
  /**
   * method to calculate all permutations that can be added to arraylist of only partitions 
   * 
   * @param Arraylist with only the partitions where order does not matter
   * @return Arraylist with all Permutations
   */
  public static ArrayList<Partition> calculateAllPermutations(ArrayList<Partition> partitions) {
    ArrayList<Partition> calculatePermutations = new ArrayList<Partition>();
    for (Partition partition : partitions) {
      if (partition.getAllNums().size() == 1) {
        calculatePermutations = recursePartitions(partition.getNumAt(0), true);
        break;
      }
    }
    return calculatePermutations;

  }
}


