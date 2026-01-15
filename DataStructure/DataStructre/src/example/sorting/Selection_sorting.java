package example.sorting;

import java.util.Arrays;

public class Selection_sorting {
	static void Sectionsort(int a[]) {
		int i;
		int j;
		
		for(i=0;i<a.length-1;i++) {
			int min = Integer.MAX_VALUE;
			int position=-1;
			for(j=i+1;j<a.length;j++) {
				if(a[i]<a[j]) {
					min=a[j];
					position=j;
				}
			}
			a[position]=a[i];
			a[i]=min;
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]={44,22,99,88,33,66,55,11,77};
       
        System.out.println("\nStart before sorting:"+Arrays.toString(a));
        Sectionsort(a);
        System.out.println("\nAfter sorting:"+Arrays.toString(a));
	}

}
