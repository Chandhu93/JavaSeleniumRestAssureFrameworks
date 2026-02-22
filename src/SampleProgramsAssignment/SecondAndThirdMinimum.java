package SampleProgramsAssignment;

public class SecondAndThirdMinimum 
{
public static void main(String[] args) 
{
	int[] arr= {1,5,8,3,9,2,0,10,10,1};
	int min=Integer.MAX_VALUE;
	int smin=Integer.MAX_VALUE;
	int tmin=Integer.MAX_VALUE;
	for(int i=0;i<arr.length;i++)
	{
		if(arr[i]<min)
		{
			tmin=smin;
			smin=min;
			min=arr[i];
		}
		else if(arr[i]<smin && arr[i]!=min)
		{
			tmin=smin;
			smin=arr[i];
		}
		else if(arr[i]<tmin && arr[i]!=smin && arr[i]!=min)
		{
			tmin=arr[i];
		}
	}
	 System.out.println("First minimum"+"\t"+min);
	 System.out.println("Second minimum"+"\t"+smin);
	 System.out.println("Third minimum"+"\t"+tmin);
}
}
