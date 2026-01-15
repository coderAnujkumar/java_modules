package example.stack;

public class Stack_example {
	int tos,maxSize,stack[];
    void create_stack(int size){
        maxSize=size;
        tos=-1;
        stack=new int[maxSize];
    }
    void push(int data){
        tos++;
        stack[tos]=data;
        //stack[++tos]=data;
    }
    boolean is_full(){
        if(tos==maxSize-1){
            return true;
        }
        else{
            return false;
        }
       // return (tos==maxSize -1);
    }
    int pop(){
        //int temp=stack[tos];
        //tos--; //reducexs
        //return(temp);
        return stack[tos--];
    }
    boolean is_empty(){
        if(tos==-1){
            return true;
        }
        else{
            return false;
        }
       // return (tos==-1);
    }
    
    int peek(){
        return stack[tos];
    }

    void print_stack(){
        //print stack in lifo manner from top to bottum;
        for(int i=tos;i>=0;i--){
            System.out.println(stack[i]);
        }
    }
}
