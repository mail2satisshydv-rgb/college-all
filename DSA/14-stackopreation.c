#include<stdio.h>
#include<stdlib.h>
#define SIZE 5

int top = -1, stack[SIZE];
void push();
void pop();
void show();
void peek();
// bool isFull();
// bool isEmpty();

int main()
{
    int choice;
    while(1){
        printf("\n Perform operation on the stack");

        printf("\n 1.Push the element\n 2.Pop the element\n 3.Show\n 4.peek\n 5.Check if the stack is empty\n 5: Check if the stack is full 4.End");
        printf("\n\n Enter the choice");
        scanf("%d, &choice ");

        switch(choice)
        {
            case 1:
            push();
            break;

            case 2:
            pop();
            break;

            case 3:
            show();
            break;

            case 4:
            peek();
            break;

            // case 5:
            // isEmpty();
            // break;

            // case 6:
            // isfull();
            // break;

            case 5:
            exit(0);

            default:
            printf("\n invalid choice!!");

        }
    }
}

void push()
{
    int x;
    if(top == SIZE){
printf("\n Stack is overflow state");
    }
    else
    {
        printf("Enter the element to be added on the satck");
        scanf("%d", &x);
        top = top+1;
        stack[top] = x;
    }
}
void pop(){
    int item;
    if(top == -1){
        printf("\n Stack is underflow");
    }
    else{
       item = stack[top];
       top--;
       printf("\n %d is popped element", item);
    }
}
void peek()
{
    if(top == -1){
        printf("Stack is empty");
    }
    else{
printf("\n %d is topmost element", stack[top]);
    }
}

void show()
{
    int i;
    for(i=top;i>=0;i--)
    {
        printf("%d", stack[i]);
    }
}

