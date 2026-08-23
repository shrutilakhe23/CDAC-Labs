import java.util.Scanner;

class AgeChecker{
	static void AgeChecker(int age){
		if(age<18){
			System.out.println("You are Minor");
		}
			else if(age>=18 && age<60){
				System.out.println("You are an Adult");
			}
			else{
				System.out.println("You are Senior citizen");
			}
		}
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter your age : ");
		int age=sc.nextInt();
		
		
		AgeChecker(age);
		
		
		
	}

}
