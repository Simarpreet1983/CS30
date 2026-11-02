package SkillBuilders;
import java.util.Scanner;
 import java.io.*;
import java.text.NumberFormat;
 public class ReadFile 
 {
	 public static void main(String[] args) 
	 {
		 File datafile = new File("../Chapter11/src/SkillBuilders/Test1.txt/wonder.txt");
		 FileReader in;
		 BufferedReader readFile;
		 String lineOfText;
		 
		 double scoreValue;
		 double lowScore = 100;
		 double highScore = 0;
		 double avgScore;
		 double totalScores = 0;
		 
		 int numScore = 0;

		Numberformat percent = NumberFormat.getPercentInstance()
		 try 
		 {
			
			 in = new FileReader(datafile);
			readFile = new BufferedReader(in);
			 
			 while((stuName = readFile.readLine()) != null)
			 {
			
				score = readFile.readLine();
				System.out.printIn(stuName + " "+ score)
				
				numScores = numScore +1; 
				
				scoreValue = Double.parseDouble(score)
				
				totalScore = totalScores + scoreValue; 
				
				if(scoreValue < lowScore)
				{ lowScore = (scoreValue)
				
				if(scoreValue > highScore)
				}
				highScore = scoreValue;
			 }
		 }//ends while
		 
		 avgScore = totalScore / numScore;
		
		
		 readFile.close();
		 in.close();
		 } catch (FileNotFoundException e) {
		 System.out.println("File does not exist or could not be found.");
		 System.err.println("FileNotFoundException: "
		 + e.getMessage());
		 } catch (IOException e) {
		 System.out.println("Problem reading file.");
		 System.err.println("IOException: " + e.getMessage());
		 }
	 }
 }
 