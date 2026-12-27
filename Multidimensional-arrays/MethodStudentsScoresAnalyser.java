import java.util.Arrays;
import java.util.Scanner;
public class MethodStudentsScoresAnalyser{
	public static void main(String[]args){
	Scanner input = new Scanner(System.in);
	
	int[][] collect = collectScores(input);
	
	System.out.println(Arrays.deepToString(doubleScores(collect)));
	
	boolean result = searchNumber(collect, 10);
	  if(result){ 
	    System.out.println("Number Found");
	  }
	  else {
	   System.out.println("Number not Found!");
	  }
    
    
  System.out.println(countOccurrences(collect, 10));
  System.out.println("Count = " + findPosition(collect, 50));
    
  int[] result1 = rowTotals(collect);
  for(int index = 0; index < result1.length; index++){
    System.out.println("Total score for student " + (index+1) + " = " + result1[index]);
  }
  System.out.println();
  
  double[] result2 = rowAverages(collect);
  for(int index = 0; index < result2.length; index++){
    System.out.println("Average score for student " + (index+1) + " = " + result2[index]);
  }
  System.out.println();
  
  int[] result3 = columnTotals(collect);
  for(int index = 0; index < result3.length; index++){
    System.out.println("Total score for subject " + (index+1) + " = " + result3[index]);
  }
  System.out.println();
  
  double[] result4 = columnAverages(collect);
  for(int index = 0; index < result4.length; index++){
    System.out.println("Average score for subject " + (index+1) + " = " + result4[index]);
  }
  System.out.println();
  
  int[] result5 = findHighestInRow(collect);
  for(int index = 0; index < result5.length; index++){
    System.out.println("Highest score in Row " + (index+1) + " = " + result5[index]);
  }
  System.out.println();
  
  int[] result6 = findLowestInRow(collect);
  for(int index = 0; index < result6.length; index++){
    System.out.println("Lowest score in Row " + (index+1) + " = " + result6[index]);
  }
  System.out.println();
  
    int[] result7 = findHighestInColumn(collect);
  for(int index = 0; index < result7.length; index++){
    System.out.println("Highest score in Column " + (index+1) + " = " + result7[index]);
  }
  System.out.println();
  
  int[] result8 = findLowestInColumn(collect);
  for(int index = 0; index < result8.length; index++){
    System.out.println("Lowest score in Column " + (index+1) + " = " + result8[index]);
  }
  System.out.println();

//  System.out.println(Arrays.toString(findLowestInColumn(numbers)));
	}
	public static int[][] collectScores(Scanner input){
	  int rows = 0;
	  int columns = 0;
	  
	  while(true){
	    System.out.print("Enter number of rows: ");
	    String numberOfRows = input.nextLine();
	    
	    try{
	      rows = Integer.parseInt(numberOfRows);
	      if (rows > 0){
	        break;
	      }
	      else{
	        System.out.println("Number of rows must be greater than 0.");
	      }
	    }
	    
	    catch (NumberFormatException e){
	    System.out.println("Invalid input. Enter a valid number of rows.");
	    }
	  }
	  
	  while(true){
	    System.out.print("Enter number of columns: ");
	    String numberOfColumns = input.nextLine();
	    
	    try{
	      columns = Integer.parseInt(numberOfColumns);
	      if (columns > 0){
	      break;
	      }
	    
	      else{
	        System.out.println("Number of columns must be greater than 0.");
	      }
	    }
	    
	    catch (NumberFormatException e){
	      System.out.println("Invalid input. Enter a valid number of columns.");
	    }
	  }
	  
	  int[][] scores = new int [rows][columns];
	    
	  for(int row = 0; row < rows; row++){
	    for (int column = 0; column < columns; column++){
	      while(true){
	        System.out.print("Enter score for student " + (row + 1) 
	        + ", subject " + (column + 1) + ": ");
	        String userInput = input.nextLine();
	          
	        try{
	          int score = Integer.parseInt(userInput);
	          
	          if (score >= 0 && score <= 100){
	            scores[row][column] = score;
	            break;
	          }
	          else{
	            System.out.println("Score must be in the range of 0 to 100.");
	          }
	        }
	            
	        catch (NumberFormatException e){
	          System.out.println("Invalid input. Enter a valid score.");
	        }
	      }
	    }
	  }
	  return scores;
  }
  
  
  public static int[][] doubleScores(int[][] numbers){
    int[][] doubleScores = new int [numbers.length][];
     
    for(int row = 0; row < numbers.length; row++){
      doubleScores[row] = new int [numbers[row].length];
      
      for(int column = 0; column < numbers[row].length; column++){
        int product = numbers[row][column] * 2;
        
        doubleScores[row][column] = product;
      }
    }
    return doubleScores;
  }
        
	
	public static boolean searchNumber(int[][] numbers, int search){
		boolean found = false;
		
		for (int row = 0;  row < numbers.length; row++){
			for(int column = 0; column < numbers[row].length; column++){
				if(numbers[row][column] == search){
					found = true;
					break;
				}
			}
		  if(found){
		    break;
		  }
		}
		return found;
	}

  public static int countOccurrences(int[][] numbers, int search){
    int count = 0;
    
    for (int row = 0;  row < numbers.length; row++){
			for(int column = 0; column < numbers[row].length; column++){
				if(numbers[row][column] == search){
				  count++;
				}
			}
		}
		return count;
	}

  public static int findPosition(int[][] numbers, int search){
   // boolean found = false;
    int count = 0;
    
    for (int row = 0;  row < numbers.length; row++){
			for(int column = 0; column < numbers[row].length; column++){
				if(numbers[row][column] == search){
				 // found = true;
				  count++;
				  
				  System.out.println("Number Found!");
		      System.out.println("Row: " + row);
		      System.out.println("Column " + column);
		      System.out.println();
		      /*break;*/
				}
			}
		  /*if(found){
		    break;
		  }*/
		}
		//if(found == false){ 
		if(count == 0){
				 System.out.println("Number not Found!"); 
		}
		return count;
	}

  public static int[] rowTotals(int[][] numbers){
    int[] rowTotal = new int[numbers.length];
    
    for (int row = 0;  row < numbers.length; row++){
      int total = 0;
      
			for(int column = 0; column < numbers[row].length; column++){
			  total += numbers[row][column];
			}
        rowTotal[row] = total;
    }
    return rowTotal;
  }
  
  public static double[] rowAverages(int[][] numbers){
    double[] rowAverage = new double[numbers.length];
    
    
    for (int row = 0;  row < numbers.length; row++){
      int total = 0;
      int count = 0;
      
			for(int column = 0; column < numbers[row].length; column++){
			  total += numbers[row][column];
			  count++;
			}
        double average = (double) total / count;
      
        rowAverage[row] = average;
    }
    return rowAverage;
  }
  
    public static int[] columnTotals(int[][] numbers){
    int[] columnTotal = new int[numbers[0].length];
    
    for (int column = 0;  column < numbers[0].length; column++){
      int total = 0;
      
			for(int row = 0; row < numbers.length; row++){
			  total += numbers[row][column];
			}
        columnTotal[column] = total;
    }
    return columnTotal;
  }
  
  public static double[] columnAverages(int[][] numbers){
    double[] columnAverage = new double[numbers[0].length];
    
    for (int column = 0;  column < numbers[0].length; column++){
      int total = 0;
      int count = 0;
      
			for(int row = 0; row < numbers.length; row++){
			  total += numbers[row][column];
			  count++;
			}
        double average = (double) total / count;
      
        columnAverage[column] = average;
    }
    return columnAverage;
  }

  public static int[] findHighestInRow(int[][] numbers){
    int[] rowHighest = new int[numbers.length];
    
    for (int row = 0;  row < numbers.length; row++){
      int highest = numbers[row][0];
      
			for(int column = 0; column < numbers[row].length; column++){
			  if(numbers[row][column] > highest){
			    highest = numbers[row][column];
			  }
			}
			rowHighest[row] = highest; 
		}
		return rowHighest;
	}

  public static int[] findLowestInRow(int[][] numbers){
    int[] rowLowest = new int[numbers.length];
    
    for (int row = 0;  row < numbers.length; row++){
      int lowest = numbers[row][0];
      
			for(int column = 0; column < numbers[row].length; column++){
			  if(numbers[row][column] < lowest){
			    lowest = numbers[row][column];
			  }
			}
			rowLowest[row] = lowest; 
		}
		return rowLowest;
	}
	
  public static int[] findHighestInColumn(int[][] numbers){
    int[] columnHighest = new int[numbers[0].length];
    
    for(int column = 0; column < numbers[0].length; column++){
      int highest = numbers[0][column];
      
      for (int row = 0;  row < numbers.length; row++){
			  if(numbers[row][column] > highest){
			    highest = numbers[row][column];
			  }
			}
			columnHighest[column] = highest; 
		}
		return columnHighest;
	}
	
	  public static int[] findLowestInColumn(int[][] numbers){
    int[] columnLowest = new int[numbers[0].length];
    
    for(int column = 0; column < numbers[0].length; column++){
      int lowest = numbers[0][column];
      
      for (int row = 0;  row < numbers.length; row++){
			  if(numbers[row][column] < lowest){
			    lowest = numbers[row][column];
			  }
			}
			columnLowest[column] = lowest; 
		}
		return columnLowest;
	}
}
