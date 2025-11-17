import java.util.*;

class Queue{
    static int front;
    static int rear;
    static int size;
    static int[] arr ;
    Queue(int size){
        this.size=size;
        int[] arr = new int[size];
        front=-1;
        rear=-1;
    }

    static void enqueue(int data){
        if(front ==-1 && rear==-1){
            System.out.println("QUEUE CREATED");
            rear= 0;
            arr[rear]=data;
            front=0;
        }
        else{
            rear = (rear+1)%size;
            if(rear==front){
                System.out.println("OVERFLOW");
                rear = (rear-1+size)%size;
                return;
            }
            else{
                arr[rear]=data;
            }
        }
    }

    public static void dequeue(){
        if(front==-1 && rear==-1){
            System.out.println("EMPTY QUEUE");
            return;
        }
        else{
            
        }
    }
}

public class CircularQueue {
    

}
