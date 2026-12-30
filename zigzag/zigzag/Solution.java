package zigzag;

public class Solution {
     public String convert(String s, int numRows) {
        if(numRows == 1) return s;
        if(s.length() <= numRows) return s; 

        StringBuilder[] sb = new StringBuilder[numRows];

        for(int i = 0; i < numRows; i++) {
            sb[i] = new StringBuilder();
        }

        int n = s.length();

        int row=0;
        boolean goDown = true;

        for(int i=0;i<n;i++)
        {
         
           sb[row].append(s.charAt(i));
           
            if(row==0)
           {goDown = true;}

           if(row==numRows-1)
           { goDown = false;}

           if(goDown)
            row++;
          else 
            row--;
        }

        StringBuilder resultBuilder = new StringBuilder();
        for(int i = 0; i < numRows; i++) {
            resultBuilder.append(sb[i]); 
        }

        String result = resultBuilder.toString();
        return result;

     }
}
