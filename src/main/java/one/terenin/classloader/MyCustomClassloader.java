package one.terenin.classloader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class MyCustomClassloader extends ClassLoader { // chain
    private final Path classDir;

    public MyCustomClassloader(Path classDir, ClassLoader parent) {
        super(parent);
        this.classDir = classDir;
    }

    @Override
    protected Class<?> findClass(String name) throws ClassNotFoundException {
        String fileName = name.replace(".", "/") + ".class";
        Path resolve = classDir.resolve(fileName);

        if (!Files.exists(resolve)) {
            throw new ClassNotFoundException(); // add some message
        }

        try {
            byte[] classBytes = Files.readAllBytes(resolve);
            return defineClass(name, classBytes, 0, classBytes.length);
        } catch (IOException e) {
            throw new ClassNotFoundException(); // entire message
        }
    }
}
