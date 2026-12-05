# Thomas-1
#include <stdio.h>

#if defined(_WIN32) || defined(_WIN64)
    #include <windows.h>
    #define sleep_ms(ms) Sleep(ms)
#else
    #include <unistd.h>
    #define sleep_ms(ms) usleep((ms) * 1000)
#endif

void print_full_heart() {
    printf("\n");
    printf("   *****       *****   \n");
    printf(" ********     ********  \n");
    printf("**********   ********** \n");
    printf("*********************** \n");
    printf(" *********************  \n");
    printf("  *******************   \n");
    printf("    ***************     \n");
    printf("      ***********       \n");
    printf("        *******         \n");
    printf("          ***           \n");
    printf("           *            \n");
    printf("❤️ I Love You! ❤️\n");
    printf("\n");
}

void print_broken_heart() {
    printf("\n");
    printf("   ***  **     **  ***   \n");
    printf("  ****   **   **   ****  \n");
    printf(" *****    ** **    ***** \n");
    printf("  *****    ***    *****  \n");
    printf("   *****   * *   *****   \n");
    printf("    ****  *   *  ****    \n");
    printf("      ** *     * **      \n");
    printf("        *       *        \n");
    printf("💔 I Love You still! 💔\n");
    printf("\n");
}

int main() {
    char name[50];
    char choice;

    printf("========================================\n");
    printf("       INITIALIZING CONNECTION...      \n");
    printf("========================================\n\n");
    sleep_ms(1000);

    printf("Enter your name: ");
    scanf("%49s", name);
    printf("\nProcessing core feelings for %s...", name);
    sleep_ms(1500);
    printf("\n\n");

    printf("Hey %s, I have a confession to make...\n", name);
    sleep_ms(1000);
    printf("You are my today and all of my tomorrows.\n");
    sleep_ms(1000);
    printf("From the moment I met you, I knew you were my forever.\n");
    sleep_ms(1500);

    printf(">>> WILL YOU BE MY PARTNER? (Y/N): ");
    scanf(" %c", &choice);

    if (choice == 'Y' || choice == 'y') {
        print_full_heart();
        printf("========================================\n");
        printf("         SUCCESS: STATUS 200 OK         \n");
        printf("========================================\n");
        printf("  I Love You! :) Together forever.      \n");
        printf("========================================\n");
    } else {
        print_broken_heart();
        printf("========================================\n");
        printf("       ERROR 404: HEART NOT FOUND       \n");
        printf("========================================\n");
        printf("  Segmentation Fault: My heart crashed.  \n");
        printf("  Retrying love algorithm in background...\n");
        printf("========================================\n");
    }

    return 0;
}
