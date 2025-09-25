package lab3;

public class Stack{
    private int arr[];
    private int capacity;
    private int top;
    
   public Stack (int size){
       arr = new int[size];
       capacity = size;
       top = -1;
    }
    
    public int size(){
        return top + 1;
    }
    
    public Boolean isEmpty(){
        return top == -1;
    }

        public Boolean isFull(){
            return top == capacity - 1;
        }

    public void push(int x) {
        if (isFull()){
            System.out.println("OverFlow\nProgram Terminated\n");
            System.exit(1);
        }
        System.out.println("Inserting "+ x);
        arr[++top] = x;
    }
    
        public int pop(){
            if (isEmpty()){
                System.out.println("STACK EMPTY");
                System.exit(1);
            }
            return arr[top--];
        }
    
    public void printStack(){
        for (int i = 0; i <= top; i++){
            System.out.println(arr[i]);
        }
    }
    
    public String getElements(){
        StringBuilder convertString = new StringBuilder();
        for(int i = top; i >= 0; i--){
            convertString.append(arr[i]).append("\n");
        }
        return convertString.toString();
    }
    
    public static void main(String[] args) {
    }
    
}
