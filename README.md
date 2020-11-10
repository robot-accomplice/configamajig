# configamajig
A flexible XML, YAML, and JSON configuration to/from POJO library that can be leveraged in a wide variety of projects

# Description
Configamajig is the product of my own need to create simply structured, but richly featured configuration files in a reliable and consistent way from project to project. Configuration files can be structured in a way that makes them easily read and understood by people of varying technical ability without compromising support for complex Java objects. Admittedly, Jackson does all of the heavy lifting here, but Configamajig has reduced or obviated the need for a lot of implementation-specific configuration coding in my projects.

# Features
- Apache 2.0 licensed
- Simple and flexible API
- Consistent marshalling and unmarshalling of Java objects to and from XML, JSON, and YAML through Jackson with few to no annotations
- Real-time configuration file monitoring
- Minimizal external dependencies

# Authors/Contributors
Jon Machen (@vermicious and @jmachen)

# Maven:
```
<dependency>
    <groupId>com.robotaccomplice</groupId>
    <artifactId>configamajig</artifactId>
    <version>1.1.2</version>
</dependency>
```
# Examples
The unit test(s) act as examples of working implementations.  You can review the [code here](https://gitlab.com/robot_accomplice/configamajig/-/tree/master/src/test/java/com/robotaccomplice/configamajig) and example output [files here](https://gitlab.com/robot_accomplice/configamajig/-/tree/master/src/examples)

# Included Dependencies

- <dependency><groupId>com.fasterxml.jackson.dataformat</groupId> <artifactId>jackson-dataformat-yaml</artifactId>  <version>2.9.8</version></dependency>
- <dependency><groupId>com.fasterxml.jackson.dataformat</groupId> <artifactId>jackson-dataformat-xml</artifactId> <version>2.9.8</version></dependency>
- <dependency><groupId>com.fasterxml.jackson.core</groupId> <artifactId>jackson-databind</artifactId> <version>2.9.8</version></dependency>
