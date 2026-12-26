package one.terenin.classloader;

import one.terenin.oop.example.Triangle;

import java.lang.reflect.InvocationTargetException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {

    static {
        for (int k = 0; k < 200; k++) {
            try {
                loder(); // hot method
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e);
            } catch (InstantiationException e) {
                throw new RuntimeException(e);
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void loder() throws ClassNotFoundException, InvocationTargetException, InstantiationException, IllegalAccessException {
        Path pathToClasses = Paths.get("/Users/danilaterenin/funny_stuff/itis_info_fall_l1/itisinfofall/build/classes/java/main");

        MyCustomClassloader myCustomClassloader = new MyCustomClassloader(pathToClasses, ClassLoader.getSystemClassLoader());
        Class<?> aClass = myCustomClassloader.loadClass("one.terenin.oop.example.Triangle");

        Triangle triangle = (Triangle) aClass.getDeclaredConstructors()[0].newInstance();
    } // -> 100 JVM bytecode lines
        // if we have no hot marking -> each other line -> asm block -> asm execution
        // if we have hot marking -> all 100 lines -> by one step -> big asm block,
        // graal-vm -> compling to asm
        //
}
