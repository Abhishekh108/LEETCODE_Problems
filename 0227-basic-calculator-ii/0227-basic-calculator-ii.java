class Solution {
    public int calculate(String s) {
        s=s.replaceAll(" ","");
        Stack<Integer> stack= new Stack<>();
        char sign= '+';

        for(int i=0;i<s.length();i++){
            char ch= s.charAt(i);

            if(Character.isDigit(ch)){
                int num=0;

                while(i<s.length() && Character.isDigit(s.charAt(i))){
                    num=num*10+(s.charAt(i)-'0');
                    i++;
                }
                i--;

                if(sign=='+'){
                    stack.push(num);
                }
                else if(sign=='-'){
                    stack.push(-num);
                }
                else if(sign=='*'){
                    stack.push(stack.pop()*num);
                }
                else if(sign=='/'){
                    stack.push(stack.pop()/num);
                }
            }
            else{
                sign=ch;
            }
        }

        int sum=0;
        while(!stack.isEmpty()){
            sum+=stack.pop();
        }

        return sum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna