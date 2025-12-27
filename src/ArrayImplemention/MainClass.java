package ArrayImplemention;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		int val,pos;
		ArrayDynamic list=new ArrayDynamic();
		Scanner scan=new Scanner(System.in);
		
		while(true) {
			System.out.println("----------------List Menu------------------");
			System.out.println("1)Insert at end.");
			System.out.println("2)Display the list");
			System.out.println("3)Insert at specified position");
			System.out.println("4)Delete at specified position");
			System.out.println("5)Exit");
			System.out.println("----------------------------------------------");
			
			System.out.print("Enter the chose:");
			int chose=scan.nextInt();
			switch(chose) {
			case 1: System.out.print("Enter the data:");
			        val=scan.nextInt();
			        list.add(val);
			        break;
			        
			case 2: list.dispayl();
			        break;
			        
			case 3: System.out.print("Enter the position(start at 0)");
			        pos=scan.nextInt();
			        if(pos<0) {
			        	System.out.println("invalid.....");
			        	break;
			        }
			        System.out.print("Enter the value");
			        val=scan.nextInt();
			        list.insert(pos,val);
			        break;
			        
			case 4: System.out.println("Enter the position(start at 0)");
	                pos=scan.nextInt();
	                if(pos<0) {
	        	    System.out.println("invalid.....");
	        	    break;
	                }
	                list.delete(pos);
	                break;
	                
			case 5: System.exit(0);
			
			default : System.out.println("Invalid chose ...c ");
			
			
			}    
		}
	}
}
