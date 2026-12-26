package one.terenin.exam;

public class Main {
    public static void main(String[] args) {
        // Bank application (core logic)

        // single thread env
        // Main entity (Account)
        // Service Layer (Business Logic)
        // Repository Layer (Data access level)

        // extra (nice to have) multithreaded env
        // Where we have a conflict operations
        // Where we can provide immutability
        // * Optimisations
        // synchronized on operation at all (make our code serialized)
        // thin lock synchronized block, lock will exist not on operation at all, but on part-of data


    }
}
