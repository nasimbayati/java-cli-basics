# Java CLI Basics

Beginner-friendly Java command-line tool with multiple subcommands.

## Features
- **banner**: Prints a certification message and greets the user.
- **sum**: Calculates the sum of integers provided via CLI.

## Usage
Compile:

```bash
javac src/**/*.java
```

Run banner:

```bash
java -cp . src.App banner "Nasim Bayati"

```

Run sum:

```bash
java -cp . src.App sum 10 20 30
```

Create JAR:

```bash
jar cfe app.jar src.App src/**/*.class
```

### stats

```bash
# compile (Unix/macOS)
javac -d . src/App.java src/cli/ArgsParser.java src/commands/*.java

# or on Windows (CMD/PowerShell)
javac -d . src\App.java src\cli\ArgsParser.java src\commands\*.java

# run
java -cp . src.App stats 5 2 9 2 4
# → count=5 min=2 max=9 avg=4.40
```

## License

MIT
