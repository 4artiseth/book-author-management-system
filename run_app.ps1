$env:JAVA_HOME = "C:\Users\aarti\AppData\Local\Programs\Eclipse Adoptium\jdk-17.0.16.8-hotspot"
$env:PATH = "$PWD\tools\apache-maven-3.9.6\bin;$env:JAVA_HOME\bin;$env:PATH"
mvn spring-boot:run
