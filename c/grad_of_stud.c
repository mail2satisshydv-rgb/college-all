#include <stdio.h>

// Function to calculate grade based on marks
char calculateGrade(float marks) {
    if (marks >= 90) {
        return 'A';
    } else if (marks >= 80) {
        return 'B';
    } else if (marks >= 70) {
        return 'C';
    } else if (marks >= 60) {
        return 'D';
    } else if (marks >= 50) {
        return 'E';
    } else {
        return 'F';
    }
}

int main() {
    int numStudents;
    printf("Enter the number of students: ");
    scanf("%d", &numStudents);

    float studentMarks[numStudents];
    char studentGrades[numStudents];

    // Input marks for each student
    for (int i = 0; i < numStudents; ++i) {
        printf("Enter marks for student %d: ", i + 1);
        scanf("%f", &studentMarks[i]);

        // Calculate grade for each student
        studentGrades[i] = calculateGrade(studentMarks[i]);
    }

    // Displaying grades for each student
    printf("\n--- Student Grades ---\n");
    for (int i = 0; i < numStudents; ++i) {
        printf("Student %d - Marks: %.2f, Grade: %c\n", i + 1, studentMarks[i], studentGrades[i]);
    }

    return 0;
}