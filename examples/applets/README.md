# Java Applet Examples

These are small examples using the legacy AWT `java.applet.Applet` API:

| Applet | Concepts |
| --- | --- |
| `WelcomeApplet` | `init()` and custom painting |
| `ColorMixerApplet` | AWT controls, action listeners, and changing the background |
| `DrawingBoardApplet` | Mouse events, repainting, and drawing with `Graphics` |

## Important compatibility note

Java applets are obsolete and are not supported by modern web browsers. The applet API was removed from the JDK in JDK 26, and `appletviewer` was already removed in JDK 11. Use a JDK 8 installation for these examples; do not deploy applets on the public web.

Compile and open an example with JDK 8:

```sh
cd examples/applets
javac *.java
appletviewer welcome.html
```

Open `color-mixer.html` or `drawing-board.html` in `appletviewer` to try the other examples.
