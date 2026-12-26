package one.terenin.fences;

public class Hardware {
    public static void main(String[] args) {

        // hardware
        // CPU + RAM hardware
        // CPU -> Calculations: counting threads + counting cores
        //        CPU memory (registers, L1 - 1 ns, L2 - 3-10 ns, L3 < 20 ns)
        // RAM - 80-100ns (4 > GB, 10 > GB)
        // L1 - 512 KB

        // Optimisations to supply economy of memory and execution time
        // L1, L2, L3 - cache lines
        // Change order f command lines (MOV (0x11111), MOV (0x1ef11))
        // 2 - MOV (0x1ef11) -- real execution
        // 1 - MOV (0x11111)

        // 1 - MOV (0x11111) -- prediction 0x11111 -> L1 cache of another core
        // 2 - MOV (0x1ef11) -- 0x1ef11 -> L1 cache line of current core

        // Memory optimisations
        // READ -> very hard for processor read data,
        // WRITE -> very hard write for processor to pointer -> Store operation (Store bufffer) ->

        // int a = 10;
        // a = a + 12;
        // 3 steps
        //          -> take a from RAM  '
        //          -> in our cache line we make addition 12 to copy of variable a
        //          -> write updated value of a to global memory (RAM)
        // Thread 1 [wants to add 1 to global variable]
        //          -> take a from RAM  - 10
        //          -> in our cache line we make addition 1 to copy of variable a  - 10
        //          -> write updated value of a to global memory (RAM)
        // Thread 2 [wants to add 1 to global variable]
        //          -> take a from RAM  - 10
        //          -> in our cache line we make addition 1 to copy of variable a  - 10
        //          -> write updated value of a to global memory (RAM)
        // caches -> publication and visibility
        //

        // 1 - Line optimisation Problem
        // 2 - memory optimisation Problem

        // bool inProgress1, inProgress2 ->
        // Thread 1 -> inProgress2 != true -> inProgress1 = true (RAM mem, Store buffer)
        // Thread 2 -> inProgress1 != true -> inProgress2 = true (RAM mem, false! -> )

        // memory fences
        // LoadLoad ->
                // int counter = ...
                // bool accesible = ...
        // StoreStore
                // int var1 = {write}
                // int var2 = {write}
        // LoadStore
                // int counter = ...
                // bool accesible = ...
        // StoreLoad
                // mutex -> volatile
                // volatile int var1 <>

        // cache lines
        // store buffer for thread/core -> L1, L2, L3

        // MESI -> states of cache line (cl size -> x32 -> 32bytes, x64 -> 64byte, ARM (Apple Sillcon M-chip) 128 bytes)
        // M - Modified -> some thread change data in cache line
        // E - Exclusive -> some thread has exclusive access to data in that cache line
        // S - Shared -> some threads works with that cache line in same moment
        // I - Invalidated -> some thread delete (invalidate state) data in that cache line

        // cache line -> many threads can work with
        // thread -> own memory of thread

        // Thread1 - gonna to write data to cache line (30 bytes of data) - (1 - E, 2 - M, 3 - S)
        // Thread2 - wants reading data (1 - I)

        // x64 -> 64byte (cl1)

        // 30 bytes -> cl1
        // 34 bytes -> cl1

        // thread 1 -> cl1
        // thread 2 -> cl1

        // thread 1 -> cl1 (a rest 34 bytes (64 - 30) = 34) -> cl1

        // thread 2 -> cl2 (rest 30 bytes (64 - 34) = 30) -> cl2



    }

    private final static class DataCounters {
        // cl1
        public static long counter1 = 0; // 64 bytes
        public static final long counter1Padding = 0; // 64 bytes
        // cl2
        public static long counter2 = 0; // 64 bytes
        // x64 -> no problems
        // arm -> 128 bytes (able to located in single cache line)
    }

}
