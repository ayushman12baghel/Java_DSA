//Approach Using Stack and Recursion O(n) time and O(n) space 
class Solution {
    int i=0;

    public int calculate(String s) {
        return solve(s);
    }

    public int solve(String s){
        Stack<Integer> stack=new Stack<>();
        int number=0;
        char sign='+';

        while(i<s.length()){
            char c=s.charAt(i);

            if(Character.isDigit(c)){
                number=(number*10)+(c-'0');
            }else if(c=='('){
                i++;
                number=solve(s);
            }else if(c!=' '){
                if(sign=='+'){
                    stack.push(number);
                }else if(sign=='-'){
                    stack.push(-number);
                }else if(sign=='*'){
                    stack.push(stack.pop()*number);
                }else if(sign=='/'){
                    stack.push(stack.pop()/number);
                }

                sign=c;
                number=0;
            }
            
            if(c==')'){
                break;
            }

            i++;
        }

        if(sign=='+'){
            stack.push(number);
        }else if(sign=='-'){
            stack.push(-number);
        }else if(sign=='*'){
            stack.push(stack.pop()*number);
        }else if(sign=='/'){
            stack.push(stack.pop()/number);
        }  

        int result=0;

        while(!stack.isEmpty()){
            result+=stack.pop();
        }  

        return result;    
    }
}

//Approach 2 Not using Stack 
class Solution {
    int i=0;

    public int calculate(String s) {
        return solve(s);
    }

    public int solve(String s){
        int last=0;
        int result=0;
        int number=0;
        char sign='+';

        while(i<s.length()){
            char c=s.charAt(i);

            if(Character.isDigit(c)){
                number=(number*10)+(c-'0');
            }else if(c=='('){
                i++;
                number=solve(s);
            }else if(c!=' '){
                if(sign=='+'){
                    result+=last;
                    last=number;
                }else if(sign=='-'){
                    result+=last;
                    last=-number;
                }else if(sign=='*'){
                    last=last*number;
                }else if(sign=='/'){
                    last=last/number;
                }

                sign=c;
                number=0;
            }
            
            if(c==')'){
                break;
            }

            i++;
        }

        if(sign=='+'){
           result+=last;
           last=number;
        }else if(sign=='-'){
           result+=last;
           last=-number;
        }else if(sign=='*'){
           last=last*number;
        }else if(sign=='/'){
           last=last/number;
        }

        return result+last;    
    }
}
//Approach 2 
