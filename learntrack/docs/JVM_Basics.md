# JVM Basics

## What is the JDK, JRE, and JVM?

- **JVM (Java Virtual Machine)**: The engine that actually runs Java programs. It takes
  compiled Java bytecode (`.class` files) and executes it on your specific operating
  system and hardware. Every platform (Windows, Mac, Linux) has its own JVM
  implementation, but they all understand the same bytecode format.

- **JRE (Java Runtime Environment)**: The JVM plus the standard library classes
  (`java.lang`, `java.util`, `java.io`, etc.) needed to actually *run* Java
  applications. If you only want to run Java programs (not develop them), the JRE
  is enough.

- **JDK (Java Development Kit)**: The JRE plus development tools — most importantly
  `javac` (the compiler), but also tools like `jar`, `javadoc`, and debuggers. If you
  want to *write and compile* Java code (like this project), you need the JDK.

In short: **JDK ⊃ JRE ⊃ JVM** — the JDK includes everything in the JRE, and the JRE
includes the JVM.

## What is Bytecode?

When you compile a `.java` file with `javac`, it doesn't produce machine code
specific to your CPU. Instead, it produces **bytecode** — an intermediate,
platform-independent set of instructions stored in a `.class` file.

The JVM then reads this bytecode and either interprets it line-by-line or
compiles "hot" parts of it to native machine code on the fly (this is called
**JIT — Just-In-Time compilation**) for better performance.

```
MyClass.java  --(javac)-->  MyClass.class (bytecode)  --(JVM)-->  runs on your OS/CPU
```

## What Does "Write Once, Run Anywhere" Mean?

Because Java compiles to bytecode rather than directly to machine code, the same
`.class` file can run unmodified on any machine that has a compatible JVM installed —
whether that machine runs Windows, macOS, or Linux. The JVM is the layer that
translates the platform-independent bytecode into instructions the underlying
operating system and CPU understand.

This is different from languages like C, where you typically need to recompile
your source code separately for each target operating system/architecture. With
Java, you compile once, and as long as a JVM exists for the target platform, your
compiled program will run there — hence "write once, run anywhere."
