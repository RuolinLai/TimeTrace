package TimeTrace;

import java.io.File;

// Entry point for the packaged jar/exe. A fat jar cannot start directly from a
// class that extends javafx.application.Application, so this plain class does.
public class Launcher {
    public static void main(String[] args) {
        new File(tool.DATA_DIR).mkdirs();
        main.main(args);
    }
}
