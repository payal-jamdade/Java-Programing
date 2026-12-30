public class DecisionMaking{
public static void main(String[] args)
{
System.out.println("*****If Statement*****\n");
int age = 19;
if (age>20){
System.out.println("Eligible for voting");
}
else
{
System.out.println("Not Eligible for voting");
}

System.out.println("*****Even Odd*****\n");
if (10% 2 == 0){
System.out.println("Even");
}
else
{
System.out.println("Odd");
}
System.out.println("*****Grade*****\n");
int marks = 107;
if (marks < 0 || marks > 100)
{
System.out.println("Invalid Marks");
}
else if (marks>=90)
{
System.out.println("Student has Grade 'A+' ");
}
else if (marks>=80)
{
System.out.println("Student has Grade 'A' ");
}
else if (marks>=70)
{
System.out.println("Student has Grade 'B' ");
}
else 
{
System.out.println("Student has Grade 'Fail' ");
}
}
}