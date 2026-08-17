package practices;

public class BubbleSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int[] b= {1,4,5,2,6,1,0};
       
       int temp=0;
       System.out.print("Before sorting:");
       for(int a:b) {
          System.out.print(a + " ");  
       }
       
       for(int i=0;i<b.length;i++) {
    	   for(int j=i+1;j<b.length;j++) {
    		   if(b[i]>b[j]) {
    			   temp=b[i];
    			   b[i]=b[j];
    			   b[j]=temp;
    		   }
    	   }
       }
    	   
     
      System.out.print(" \n After sorting:");
      for(int c:b) {
    	  System.out.print(c + " ");
      }
    	   
    	   
    	   
       
	}

}
