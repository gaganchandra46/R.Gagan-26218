import java.util.Scanner;
public class Lab2B {   
    public static void main(String[] args) {      
        Scanner input = new Scanner(System.in);        
        // Taking Student's Roll Number        
        System.out.print("Enter Student's Roll Number:");       
        int Rnum = input.nextInt();         
        // taking Student's Full Name       
        System.out.print("Enter Student's Full Name:");        
        String name = input.next();        
        // Taking marks in 3 subjects       
        System.out.print("Enter Student's marks in Maths(/100):");        
        int marks1 = input.nextInt();        
        System.out.print("Enter Student's marks in Physics(/100):");        
        int marks2 = input.nextInt();        
        System.out.print("Enter Student's marks in Java(/100):");       
        int marks3 = input.nextInt();         
        // calculating percentage        
        int Total_marks = marks1+marks2+marks3;        
        int percentage = (int)((Total_marks / 300.0) * 100);        
        // Printing Report Card        
        System.out.println("Roll Number:"+Rnum);        
        System.out.println("Full Name  :"+name);         
        System.out.println("Total Marks:"+Total_marks);         
        System.out.println("Percentage :"+percentage);        
        // Pass or fail status        
        if(percentage>=35)           
        {            
        System.out.println("Status: Pass");         
        }         
        else         
        {             
        System.out.println("Status: Fail");         
        }         
        input.close();     
    } 
}