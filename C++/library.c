/* ============================================================================
 * File:        library.cpp
 * Module:      Application Layer (Structured / Vectors & Matrices)
 * Author:      Ronny Almeida <stevenalmeida162@gmail.com>
 * Date:        2026-12-23
 * Description: 
 *   Entry point for managing library loans, overdue fees, and basic reports
 *   using console input (Scanner) and object-oriented structures
 * ============================================================================ */

#include<conio.h>
#include<stdio.h>

//Organizational Cape: library area
//MLN: Student, loan, report.
//Problem: Calculate mults by late devolution without hand work 

//variable definition 
int id = 0;
char name[30] = "";
int bookCode = 0;
int loadDays = 0;
int mult = 0;
int delayDays = 0;
int totalLoads = 0;
int totalLates = 0;
int totalMults = 0;

//Funtion definition
void studentFuntion();
void loadFuntion();
    void entranceLoad();
    void processLoad();
    void exitLoad();
void report(int value );
void exitReport();

//Main module 
int main(){
    int continuer = 0;

    do{
        studentFuntion();
        loadFuntion();
        printf("Register another load? 1(Yes) 2(No)\n");
        scanf("%d",  &continuer);
    }while(continuer == 1);

    exitReport();
    getch();
}

//Funtion Localization
void studentFuntion(){
    //entrance
    printf("Enter your ID: \n");
    scanf("%d", &id);
    printf("Enter your name: \n");
    scanf("%s", &name);
}
void loadFuntion(){
    entranceLoad();
    processLoad();
    exitLoad();
}

void entranceLoad(){
    printf("Enter the book code:\n");
    scanf("%d", &bookCode);
    printf("How many days you got the book?\n");
    scanf("%d", &loadDays);
    while (loadDays < 0) {
        printf("The days can not be negative. Try it again!:\n");
        scanf("%d", &loadDays);
    }
}

void processLoad(){
    mult = 0;
    delayDays = 0;
    if (loadDays > 8) {
        delayDays = loadDays - 8;
        // first 5 delay days: 1000. about the 6 day: 2000
        for (int i = 1; i <= delayDays; i++) {
            if (i > 5) {
                mult = mult + 2000;
            } else {
                mult = mult + 1000;
            }
        }
    }
    report(mult);
}

void exitLoad(){
    printf("Student: %s - CC %d\n", name, id);
    printf("Book: %d\n", bookCode);
    printf("Delay Days: %d\n", delayDays);
    printf("Mult: $%d\n", mult);
}

void report(int value){
    totalLoads = totalLoads + 1;
    totalMults = totalMults + value;
    if (value > 0) {
        totalLates = totalLates + 1;
    }
}

void exitReport(){
    printf("------ Day Report ------\n");
    printf("Load registered: %d\n", totalLoads);
    printf("Delay devolutions: %d\n", totalLates);
    printf("Total mults: $%d\n", totalMults);
    printf("Delay percent: %d%%\n", totalLates * 100 / totalLoads);
}