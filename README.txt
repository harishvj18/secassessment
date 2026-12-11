SIMPLE CALCULATOR - ECLIPSE MAVEN PROJECT

Import into Eclipse:
1. Extract the ZIP file.
2. Open Eclipse.
3. Select File > Import > Existing Maven Projects.
4. Browse to the extracted SimpleCalculator folder.
5. Select the pom.xml and click Finish.
6. Right-click the project > Maven > Update Project.

Run tests:
- Right-click the project > Run As > Maven test
- Or open a terminal in this folder and run: mvn clean test

Important:
- Java source file: src/main/java/calci.java
- JUnit test file: src/test/java/calcitest.java
- Java 17 is configured in pom.xml.
- The Jenkinsfile expects Jenkins tools named Maven and JDK,
  and a SonarQube server configuration named SonarQube-Local.
- Configure the SonarQube token as a Jenkins credential/server
  configuration. Do not put your token in this project or GitHub.
- Set your GitHub repository URL in the Jenkins Pipeline job.
