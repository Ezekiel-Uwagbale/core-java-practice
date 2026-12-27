import java.util.Arrays;
import java.util.Scanner;
public class MethodJaggedStudentsScoresAnalyser{
	public static void main(String[]args){
  Scanner input = new Scanner(System.in);
  
  int[][] collect = collectScores(input);
  
  System.out.println(Arrays.deepToString(collect));
  System.out.println(Arrays.deepToString(doubleScores(collect)));
  System.out.println();
  
  System.out.println(Arrays.deepToString(addTenScores(collect)));
  System.out.println();
  
  System.out.println(Arrays.toString(columnTotals(collect)));
  System.out.println(Arrays.toString(columnAverages(collect)));
  System.out.println(Arrays.toString(findHighestInColumn(collect)));
  System.out.println(Arrays.toString(findLowestInColumn(collect)));
  System.out.println("Total of longest row = " + totalOfLongestRow(collect));
  System.out.println(Arrays.toString(countMissingPerColumn(collect)));
}

  public static int[][] collectScores(Scanner input){
    int rows = 0;
    while(true) {
      System.out.print("Enter number of rows: ");
      String numberOfRows = input.nextLine();
      
      try{
        rows = Integer.parseInt(numberOfRows);
        
        if(rows > 0){
          break;
        }
        else{
          System.out.println("Number of rows must be greater than 0.");
        }
      }
      catch(NumberFormatException e){
        System.out.println("Invalid input. Enter a valid number of rows.");
      }
    }
    
    int[][] scores = new int [rows][];
    
    for(int row = 0; row < rows; row++){
      int columns = 0;
      while(true) {
        System.out.print("Enter number of columns for student " + (row+1) 
        + ": ");
        String numberOfColumns = input.nextLine();
        
        try{
          columns = Integer.parseInt(numberOfColumns);
        
          if(columns > 0){
            break;
          }
          else{
            System.out.println("Number of columns must be greater than 0.");
          }
        }
        
        catch(NumberFormatException e){
          System.out.println("Invalid input. Enter a valid number of " 
          + "columns.");
        }
      }
      
      scores[row] = new int [columns];
      
      for(int column = 0; column < columns; column++){
        while(true){
          System.out.print("Enter score for student " + (row+1) + ", subject " 
          + (column+1) + ": ");
          String userInput = input.nextLine();
          
          try{
            int score = Integer.parseInt(userInput);
            
            if(score >= 0 && score <= 100){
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
	
	
	public static int[][] addTenScores(int[][] numbers){
	  int[][] addScores = new int [numbers.length][];
     
    for(int row = 0; row < numbers.length; row++){
      addScores[row] = new int [numbers[row].length];
      
      for(int column = 0; column < numbers[row].length; column++){
        int add = numbers[row][column] + 10;
        
        addScores[row][column] = add;
      }
    }
    return addScores;
  }

  public static int maxColumns(int[][] numbers){      
    int maxColumn = 0;
    
    for(int row = 0; row < numbers.length; row++){
        if (numbers[row].length > maxColumn){
          maxColumn = numbers[row].length;
        }
    }
    return maxColumn;
  }
  
  
  public static int[] columnTotals(int[][] numbers){
    int result = maxColumns(numbers);
    
    int[] columnTotal = new int[result];
    
    for (int column = 0;  column < result; column++){
      int total = 0;
      
			for(int row = 0; row < numbers.length; row++){
				if(column <  numbers[row].length){
			    total += numbers[row][column];
			  }
			}
      columnTotal[column] = total;
    }
    return columnTotal;
  }
  
  
  public static double[] columnAverages(int[][] numbers){
    int result = maxColumns(numbers);
    double[] columnAverage = new double[result];
    
    for (int column = 0;  column < result; column++){
      int total = 0;
      int count = 0;
      
			for(int row = 0; row < numbers.length; row++){
				if(column <  numbers[row].length){
			    total += numbers[row][column];
			    count++;
			  }
			}
			double average = (double) total / count;
      columnAverage[column] = average;
    }
    return columnAverage;
  }
  
  public static int[] findHighestInColumn(int[][] numbers){
    int result = maxColumns(numbers);
    int[] highestInColumn = new int [result];
    
    for (int column = 0;  column < result; column++){
      int highest = Integer.MIN_VALUE;
      
      for(int row = 0; row < numbers.length; row++){
				if(column <  numbers[row].length){
				  if (numbers[row][column] > highest){
				    highest = numbers[row][column];
				  }
				}
			}
			highestInColumn[column] = highest;
		}
		return highestInColumn;
	}
	
	public static int[] findLowestInColumn(int[][] numbers){
    int result = maxColumns(numbers);
    int[] lowestInColumn = new int [result];
    
    for (int column = 0;  column < result; column++){
      int lowest = Integer.MAX_VALUE;
      
      for(int row = 0; row < numbers.length; row++){
				if(column <  numbers[row].length){
				  if (numbers[row][column] < lowest){
				    lowest = numbers[row][column];
				  }
				}
			}
			lowestInColumn[column] = lowest;
		}
		return lowestInColumn;
	}
	

  public static int totalOfLongestRow(int[][] numbers){
    int result = maxColumns(numbers);
    int total = 0;
  
    for(int row = 0; row < numbers.length; row++){
      if (numbers[row].length == result){
        for (int column = 0;  column < numbers[row].length; column++){
          total += numbers[row][column];
        }
        break;
      }
    }
    return total; 
  }
  
  
  public static int[] countMissingPerColumn(int[][] numbers){
    int result = maxColumns(numbers);
    int[] missingPerColumn = new int [result];
    
    for(int column = 0;  column < result; column++){
      int missing = 0;
      //int count = 0;
      
      for(int row = 0; row < numbers.length; row++){
        if(column >=  numbers[row].length){
          missing++;
        //if(column <  numbers[row].length){
          //count++;
        }
      }
      /*if(count != numbers.length ){
        missing = numbers.length - count;
      }*/
      missingPerColumn[column] = missing;
    }
    return missingPerColumn;
  }
}
