import java.util.Scanner;
public class L9A1{

public static void main (String [] args){

Scanner input = new Scanner (System.in);
int[] arr = new int [10];
System.out.println ("Enter array elements ... ");

for(int i=0;i<10;i++)
{

arr[i]=input.nextInt ();
}
int largest=arr[0];
for(int i=0;i<10;i++)
{
if(arr[i]>largest)
largest=arr[i];
}
int largest2;
if (arr[0] == largest)
largest2=arr[1];
else
largest2=arr[0];
for(int i=0;i<10;i++)
{
if(arr[i] != largest)
if(arr[i]>largest2)
largest2=arr[i];
}
System.out.println ("Largest="+largest);
System.out.println ("2nd Largest="+largest2);
input.close();
}
}
