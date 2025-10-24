#include<stdio.h>
#include<conio.h>
#include<stdlib.h>

struct node
{
    int data;
    struct node *next;
}
*head=NULL,*temp,*newNode;
 
int main()
{
    int ch;
    void insert_beg();
    void insert_end();
    int insert_pos();
    void display();
    void getlength();
 
    while(1)
    {
                    printf("\n---- Insertion Menu ----");
                    printf("\n1.Insert at beginning\n2.Insert at end\n3.Insert at specified position\n 4. display\n 5.getlength\n 6.exit");
                    printf("\n\nEnter your choice(1-5):");
                    scanf("%d",&ch);
 
                    switch(ch)
                    {
                        case 1: insert_beg();
                                break;
                        case 2: insert_end();
                                break;
                        case 3: insert_pos();
                                break;
                        case 4: display();
                                break;
                        case 5: getlength();
                                break;
                        case 6: exit(0);
                        default: printf("Wrong Choice!!");
                    }
 
    }
}
 
void insert_beg()
{
    int num;
     //this will allocate the memory so node will be created
    newNode=(struct node*)malloc(sizeof(struct node));
    printf("Enter data:");
    scanf("%d",&num);
    newNode ->data=num;
 
    if(head==NULL)        //If list is empty
    {
       newNode ->next=NULL;
        head= newNode;
    }
    else
    {
        newNode->next=head;
        head= newNode;
    }
}
 
void insert_end()
{
    int num;
    newNode=(struct node*)malloc(sizeof(struct node));
    printf("Enter data:");
    scanf("%d",&num);
    newNode ->data=num;
    newNode ->next=NULL;
 
    if(head==NULL)        //If list is empty
    {
        head= newNode;
    }
    else
    {
        temp =head;
        while(temp ->next!=NULL)
        temp =temp->next;
        temp ->next=newNode;
    }
}
 
int insert_pos()
{
    int pos,i,num;
    if(head==NULL)
    {
        printf("List is empty!!");
        return 0;
    }
 
    newNode=(struct node*)malloc(sizeof(struct node));
    printf("Enter data:");
    scanf("%d",&num);
    printf("Enter position to insert:");
    scanf("%d",&pos);
    newNode ->data=num;
    temp =head;
    for(i=1;i<pos-1;i++)
    {
        if(temp ->next==NULL)
        {
            printf("There are less elements!!");
            return 0;
        }
 
        temp = temp ->next;
    }
 
    newNode->next= temp ->next;
    temp ->next= newNode;
    return 0;
}
 
void display()
{
    if(head==NULL)
    {
        printf("List is empty!!");
    }
    else
    {
        temp=head;
        printf("The linked list is:\n");
        while(temp!=NULL)
        {
            printf("%d->", temp ->data);
            temp = temp ->next;
        }
    }
}

void getlength()
{
    int count = 0;
    struct node * temp;
    temp = head; //temp will start from head
    while(temp!=0){
        count++;
        temp = temp->next;
    }
    printf("Length is %d", count);
}