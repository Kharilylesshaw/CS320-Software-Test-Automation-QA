# CS320-Software-Test-Automation-QA

# Project Reflections

## How can I ensure that my code, program, or software is functional and secure?
To ensure that my code is functional, I rely heavily on unit testing, as demonstrated in my use of JUnit for testing the Contact and ContactService classes. By writing comprehensive test cases that cover various scenarios, including edge cases and invalid inputs, I can validate that the code behaves as expected. Moreover, security is addressed by implementing input validation within the constructors and setter methods of the Contact class, which prevents undesirable or harmful data from being processed. This approach mitigates risks such as injection attacks or data corruption, thereby enhancing the overall security of the software.

## How do I interpret user needs and incorporate them into a program?
Interpreting user needs involves gathering requirements through discussions, surveys, or feedback loops. In my projects, I identified key functionalities required by users, such as adding, updating, and deleting contacts. I then translated these requirements into specific features of the ContactService class. By ensuring that the methods in my code align with user expectations (e.g., throwing exceptions for invalid input), I was able to create a program that meets user needs effectively. User testing and feedback during development also play a critical role in refining the software.

## How do I approach designing software?
My approach to designing software starts with understanding the problem domain and defining clear requirements. I then focus on creating a modular design, which allows for separation of concerns and enhances maintainability. For instance, the Contact class encapsulates contact-related data and validation logic, while the ContactService class handles business logic related to contact management. This separation allows for easier testing and updates in the future. Additionally, I emphasize code readability and documentation to ensure that others (or I in the future) can easily understand and work with the code.
