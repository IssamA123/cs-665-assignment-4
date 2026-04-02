
| CS-665       | Software Design & Patterns |
|--------------|----------------------------|
| Name         | Issam Alaga                |
| Date         | 04/02/26                   |
| Course       | Spring                     |
| Assignment # | 4                          |

# Assignment Overview
The objective of this assignment is to design and implement a software system that integrates two incompatible customer
data systems using the Adapter design pattern. One system is a legacy system that retrieves customer data via a USB
connection to external disks, while the other is a modern system that accesses customer data through
a secure HTTPS connection and a REST API. The goal is to bridge these two systems so that the new system's interface
can work with the old system's API without modifying either system.

# GitHub Repository Link:
https://github.com/IssamA123/cs-665-assignment-4

# Implementation Description 

For each assignment, please answer the following:

**- Explain the level of flexibility in your implementation, including how new object types can
be easily added or removed in the future.**

    - The implementation is flexible due to its use of interfaces. New customer data systems can be added in the future
    by simply creating a new class that implements either the CustomerDataViaUsb or CustomerDataViaHttps interace,
    without modifying any existing code. New adapters can also be created to bridge any future incompatible systems by
    following the same Object Adapter pattern used in this implementation.

**- Discuss the simplicity and understandability of your implementation, ensuring that it is
easy for others to read and maintain.**
    
    - The implementation is kept simple and straightforward by separating each responsibility into its own clearly named
    class. The two interfaces define the contracts for each system, the UsbCustomerDataImpl class handles the legacy
    system logic, and the CustomerDataAdapter class handles the bridging between the two systems. Each class and method
    is documented with Javadoc comments (following the class template) to make it easy for others to read and maintain
    each component. The use of the Object Adapter pattern also makes the code easier to maintain, as changes to one
    system do not affect the other.

**- Describe how you have avoided duplicated code and why it is important.**

    - Duplicated code is avoided by defining the shared behavior in interfaces rather than repeating it across multiple
    classes. Both interfaces define a printCustomer method, but each implementation handles it in its own way without 
    duplicating logic. The CustomerDataAdapter delegates directly to the legacy USB system rather than re-implementing 
    the same logic, ensuring that there is a single source for each behavior. Avoiding duplicate code is important
    because it makes the code easier to maintain, reduces the risk of bugs, and ensures that changles only need to be
    made in one place.

**- If applicable, mention any design patterns you have used and explain why they were
chosen.**

    - The implementation uses the Object Adapter design pattern. This pattern was chosen because the legacy USB system
    and the new HTTPS system have incompatible interfaces that need to work together without modifying either system.
    The Object Adapter pattern uses composition, where the CustomerDataAdapter class wraps the legacy UsbCustomerDataImpl
    and implements the new CustomerDataViaHttps interface, delegating calls to the legacy system internally. This pattern 
    was chosen over the Class Adapter design pattern because it provides a cleaner separation of concerns for this implementation,
    and does not rely on inheritance which could lead to tight coupling between classes.
# Maven Commands

We'll use Apache Maven to compile and run this project. You'll need to install Apache Maven (https://maven.apache.org/) on your system. 

Apache Maven is a build automation tool and a project management tool for Java-based projects. Maven provides a standardized way to build, package, and deploy Java applications.

Maven uses a Project Object Model (POM) file to manage the build process and its dependencies. The POM file contains information about the project, such as its dependencies, the build configuration, and the plugins used for building and packaging the project.

Maven provides a centralized repository for storing and accessing dependencies, which makes it easier to manage the dependencies of a project. It also provides a standardized way to build and deploy projects, which helps to ensure that builds are consistent and repeatable.

Maven also integrates with other development tools, such as IDEs and continuous integration systems, making it easier to use as part of a development workflow.

Maven provides a large number of plugins for various tasks, such as compiling code, running tests, generating reports, and creating JAR files. This makes it a versatile tool that can be used for many different types of Java projects.

## Compile
Type on the command line: 

```bash
mvn clean compile
```



## JUnit Tests
JUnit is a popular testing framework for Java. JUnit tests are automated tests that are written to verify that the behavior of a piece of code is as expected.

In JUnit, tests are written as methods within a test class. Each test method tests a specific aspect of the code and is annotated with the @Test annotation. JUnit provides a range of assertions that can be used to verify the behavior of the code being tested.

JUnit tests are executed automatically and the results of the tests are reported. This allows developers to quickly and easily check if their code is working as expected, and make any necessary changes to fix any issues that are found.

The use of JUnit tests is an important part of Test-Driven Development (TDD), where tests are written before the code they are testing is written. This helps to ensure that the code is written in a way that is easily testable and that all required functionality is covered by tests.

JUnit tests can be run as part of a continuous integration pipeline, where tests are automatically run every time changes are made to the code. This helps to catch any issues as soon as they are introduced, reducing the need for manual testing and making it easier to ensure that the code is always in a releasable state.

To run, use the following command:
```bash
mvn clean test
```


## Spotbugs 

SpotBugs is a static code analysis tool for Java that detects potential bugs in your code. It is an open-source tool that can be used as a standalone application or integrated into development tools such as Eclipse, IntelliJ, and Gradle.

SpotBugs performs an analysis of the bytecode generated from your Java source code and reports on any potential problems or issues that it finds. This includes things like null pointer exceptions, resource leaks, misused collections, and other common bugs.

The tool uses data flow analysis to examine the behavior of the code and detect issues that might not be immediately obvious from just reading the source code. SpotBugs is able to identify a wide range of issues and can be customized to meet the needs of your specific project.

Using SpotBugs can help to improve the quality and reliability of your code by catching potential bugs early in the development process. This can save time and effort in the long run by reducing the need for debugging and fixing issues later in the development cycle. SpotBugs can also help to ensure that your code is secure by identifying potential security vulnerabilities.

Use the following command:

```bash
mvn spotbugs:gui 
```

For more info see 
https://spotbugs.readthedocs.io/en/latest/maven.html

SpotBugs https://spotbugs.github.io/ is the spiritual successor of FindBugs.


## Checkstyle 

Checkstyle is a development tool for checking Java source code against a set of coding standards. It is an open-source tool that can be integrated into various integrated development environments (IDEs), such as Eclipse and IntelliJ, as well as build tools like Maven and Gradle.

Checkstyle performs static code analysis, which means it examines the source code without executing it, and reports on any issues or violations of the coding standards defined in its configuration. This includes issues like code style, code indentation, naming conventions, code structure, and many others.

By using Checkstyle, developers can ensure that their code adheres to a consistent style and follows best practices, making it easier for other developers to read and maintain. It can also help to identify potential issues before the code is actually run, reducing the risk of runtime errors or unexpected behavior.

Checkstyle is highly configurable and can be customized to fit the needs of your team or organization. It supports a wide range of coding standards and can be integrated with other tools, such as code coverage and automated testing tools, to create a comprehensive and automated software development process.

The following command will generate a report in HTML format that you can open in a web browser. 

```bash
mvn checkstyle:checkstyle
```

The HTML page will be found at the following location:
`target/site/checkstyle.html`




