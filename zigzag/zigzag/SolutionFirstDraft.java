package zigzag;

import java.util.Arrays;
class SolutionFirstDraft {
    public String convert(String s, int numRows) {
        int n = s.length();

        if(numRows == 1) return s;
        if(s.length() <= numRows) return s;
        log("n:"+n+" numRows:"+numRows+" \n");
        char[][] arr = new char[numRows][n];
        //int[][] arr = new int[numRows][n];
         for(int o =0;o< numRows;o++)
             Arrays.fill(arr[o], '*');
       
       char nullCharacter = arr[0][0];
       int i =0;
     
        int d = numRows-1;
     
       int col =0;
       while(i<n){
            log("col:"+col+" i:"+i+" d:"+d+" \n");
             
            i =  goDown(arr,i,col,numRows,s);
            log("after goDown col:"+col+" i:"+i+" d:"+d+" \n");
            if(i>=n) break;
            i =  goBackUp(arr,i,col,numRows,s);
            log("after goBackUp col:"+col+" i:"+i+" d:"+d+" \n");
            col+=d;
       }
      
        StringBuilder sb = new StringBuilder();
        for(int j =0; j< numRows;j++)
        {
            for(int k =0 ; k < n; k++)
            {
                if(arr[j][k] == nullCharacter) continue;

                sb.append(arr[j][k]);
            }
        }
        String result =  sb.toString();
        print(arr);
        System.out.println("========:");
        return result;
    }

    int goDown(char[][] arr, int i,int col, int rowCount,String s)
    { 
        log("goDown col:"+col+" i:"+i+" rowCount:"+rowCount+" \n");
        int r = 0;
        int n = s.length();
        while(r <rowCount && i<n)
        {
            
            char c =  s.charAt(i);
            arr[r][col] = c;
            r++;
            i++;
        }
        return i;         
    }

    int goBackUp(char[][] arr, int i,int col, int rowCount,String s)
    {
        log("goBackUp col:"+col+" i:"+i+" rowCount:"+rowCount+" \n");
       int n = s.length();
        int r = rowCount-1;
        int nextCol = col +r;

        do
        {
            r--;
            col++;
            arr[r][col] =  s.charAt(i);
            log("col:"+col+" i:"+i+" r:"+r+" nextCol:"+nextCol+" \n");
            i++;
        }
        while(col<nextCol && r>0 && i<n );
   
        if(r==0 && i>0) i--;
        log(" leaving goBackUp col:"+col+" i:"+i+" r:"+r+" nextCol:"+nextCol+" \n");
        return i;
    }
    void log(String str)
    {
        System.out.print(str);
    }
    void print(char[][] arr)
    {
        for(int i =0; i< arr.length;i++)
        {
            for(int j =0 ; j < arr[0].length; j++)
            {
                
                    System.out.print(arr[i][j]+"");
            }
            System.out.println();
        }
    }
}