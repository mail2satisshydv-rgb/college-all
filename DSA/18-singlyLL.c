//create and display linked list

#include <stdio.h>
#include <stdlib.h>

// a structure to create a linked list
typedef struct node{
    int data;
    struct node * next;
}node;
// we used typedef so we can call it by name node when we want to use

// we need to write a function to create a linked list
//this function will return starting address of linked list
//so return type will be node*

node * createLinkedList(int n);
void displayList(node * head);//it will rqr starting address

int main() {
    int n = 0;
    node * HEAD = NULL; //how do we call this function we need to collect head address
    printf("\n How many nodes:");
    scanf("%d",&n);
    HEAD = createLinkedList(n);
    displayList(HEAD);


return 0;
}

node * createLinkedList(int n)
{
    int i = 0;
    node * head = NULL;  //will be used to store addr. of first node
    node * temp = NULL;//to create individual node
    node * p = NULL;// to add node at correct position

    for(i=0;i<n;i++)
    {
        //code to create individual node ie not linked

        temp = (node*)malloc(sizeof(node));
        //this will allocate the memory so node will be created now we will add data
        printf("Enter the data for node number:%d ",i+1);
        scanf("%d",&(temp->data));
        temp->next = NULL; 

        //code to link
if(head == NULL){
    //if creating first node
    head = temp;
}
else{
    p = head; //so that p get the address of head and we can start iteration
    while(p->next !=NULL)
    p = p->next;
    p->next = temp;
}
    }
    return head;

}

void displayList(node * head){
node * p = head;
while(p != NULL){
    printf("\t%d->",p->data);
    p = p->next;
}
}



// 23->67->82->NULL     95->NULL