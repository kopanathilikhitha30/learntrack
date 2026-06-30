# Setup Instructions

## JDK Version Used

This project was built and tested using **OpenJDK 21** (`openjdk version "21.0.11"`).

Any JDK version **17 or higher** should work, since the project uses only standard
language features (records/enums, switch expressions) supported from Java 14+ onward.

You can check your installed version with:

```bash
java -version
javac -version
```

## Installing the JDK

- **Windows / Mac**: Download from [Adoptium Temurin](https://adoptium.net/) and run the installer.
- **Linux (Debian/Ubuntu)**:
  ```bash
  sudo apt-get update
  sudo apt-get install openjdk-21-jdk-headless
  ```
- **Mac (Homebrew)**:
  ```bash
  brew install openjdk@21
  ```

After installation, confirm `JAVA_HOME` is set and `java`/`javac` are on your `PATH`.

## Running a "Hello World" Check

Before running LearnTrack itself, it's a good idea to confirm your JDK works:

```java
// HelloWorld.java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

Compile and run it:

```bash
javac HelloWorld.java
java HelloWorld
```

Expected output:

```
Hello, World!
```

If you see this output, your JDK is correctly installed and configured, and you're
ready to compile and run the LearnTrack project (see the main `README.md` for
build/run instructions specific to this project).
