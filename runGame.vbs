Set WshShell = CreateObject("WScript.Shell")

WshShell.CurrentDirectory = "E:\Do not open this file\Year 3\Tearm 1\Programming 2\Lab\mavenproject1"

WshShell.Run "cmd /c mvnw.cmd -q javafx:run", 0, False