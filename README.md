# CS320-Software-Test-Automation

CS 320 Software Testing, Automation, and QA Portfolio

Artifacts

Contact.java – Contact data model with field validation
ContactService.java – Service class for adding, deleting, and updating contacts
ContactTest.java – JUnit 5 unit tests for the Contact class
ContactServiceTest.java – JUnit 5 unit tests for the ContactService class
Project Two Summary and Reflections Report – Analysis of software testing approaches and strategies


Reflection

How can I ensure that my code, program, or software is functional and secure?

To ensure functionality and security, I wrote JUnit 5 unit tests for each class and method, covering both valid inputs and edge cases like null values, empty strings, and fields that exceed length limits. I used EclEmma in Eclipse to measure code coverage and confirmed that my tests covered over 80% of the codebase. On the security side, I built validation logic directly into the model classes so that invalid data could never be stored in the first place. This defensive approach — rejecting bad input at the point of entry — is more reliable than catching problems later.

How do I interpret user needs and incorporate them into a program?

In these projects, user needs were expressed as requirements. For example, a contact ID must be non-null, unique, and no longer than 10 characters. I treated each requirement as a contract the code had to fulfill, and then wrote tests to verify the contract was upheld. This process taught me that understanding what a program is supposed to do is just as important as writing the code itself. Before writing any implementation, I made sure I understood the expected behavior, which made both the code and the tests more purposeful.

How do I approach designing software?

I approach software design by clearly separating responsibilities. In this project, the Contact class was only responsible for holding and validating data, while ContactService handled all the logic for managing a collection of contacts. Keeping those concerns separate made each class easier to test in isolation and easier to maintain. I also think about edge cases during the design phase rather than after, which helps me write cleaner code from the start. Writing tests alongside the implementation, rather than after, pushed me to think through the design more carefully before committing to it.
