#include<stdio.h>
#include<stdlib.h>

void insert();
void delete1();
void display();

int Queue[50],N,rear=-1,front=-1;
main()
{
	int choice;
	printf("Enter the size of queue");
	scanf("%d",&N);
	while(1)
	{
		printf("\n1.Insert\n2.Delete\n3.Display\n4.EXIT\n");
		printf("\nEnter your choice");
		scanf("%d",&choice);
		switch(choice)
		{
			case 1:
				insert();
				break;
			case 2:
				delete1();
				break;

                case 3:
				display();
				break;
			
			case 4:
				exit(0);
			default:
				printf("\nWrong choice\n");
		}
	}
}

void insert(){
int x;
if((rear+1)%N == front){
  printf("Queue is full");
 }
 else{
    printf("\nEnter the value to insert\n");
		scanf("%d",&x);
        if(front == -1 && rear == -1){
         front = rear = 0;
        
     }
     else{
        rear = (rear+1)%N;
     }
     Queue[rear] = x;
 }

}

void delete1(){
    if(front == -1 && rear == -1){
printf("Queue is already empty");
    }
    else if(front == rear){
        front = rear = -1;
    }
    else{
        printf("Deleted element is %d", Queue[front]);
        front = (front+1)%N;
    }
}


void display()
{
	int i = front;
	if(front == -1 && rear == -1)
	{
		printf("Queue is empty");
	}
	else{
		printf("Queue is:");
		while(i != rear )
		{
			printf("%d",Queue[i]);
			i=(i+1)%N;
			
		}
		printf("%d",Queue[rear]);
	}
}
