package org.bnjax3.noitacraft.other;

import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.Arrays;

public abstract class Debug {

    public static String dist(Level level){
        return level.isClientSide ? "Client" : "Server";
    }

    public static void print(String data) {
        System.out.println(data);
    }

    public static void print(int... data) {
        System.out.println(Arrays.toString(data));
    }

    public static void print(String append, int... data) {
        System.out.println(append + Arrays.toString(data));
    }

    public static void print(float... data) {
        System.out.println(Arrays.toString(data));
    }

    public static void print(String append, float... data) {
        System.out.println(append + Arrays.toString(data));
    }

    public static void print(String prefix, Vec3 vec) {
        System.out.println(prefix + vec);
    }

    public static void print(Vec3 vec) {
        System.out.println(vec);
    }

    public static void print(double... data) {
        System.out.println(Arrays.toString(data));
    }

    public static void print(String append, double... data) {
        System.out.println(append + Arrays.toString(data));
    }

    public static void print(long... data) {
        System.out.println(Arrays.toString(data));
    }

    public static void print(boolean data) {
        System.out.println(data);
    }

    public static void print(char data) {
        System.out.println(data);
    }

    public static void print(byte data) {
        System.out.println(data);
    }

    public static void print(short data) {
        System.out.println(data);
    }

    public static void print(String append, boolean... data) {
        System.out.println(append + Arrays.toString(data));
    }
}
