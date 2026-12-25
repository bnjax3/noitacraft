package org.bnjax3.noitacraft.other;

import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

import java.util.Random;

public class Mather {
    // vanilla not having this is pissing me off
    // i am the original                                helper class used twice
    // MATE.......... TOMATE
    public static final double PI = Math.PI;
    public static final double DegToRad = Math.PI / 180;
    public static final double RadToDeg = 180 / Math.PI;
    public static final float DegToRadF = (float) (Math.PI / 180);
    public static final float RadToDegF = (float) (180 / Math.PI);
    public static final Random RANDOM = new Random();


    // bc the dumbass java math function decided not to work anymore
    // wtf same issue as before
    // oh it wasnt the function, im justa dumbass
    public static double atan2(double o, double a, boolean returnDegrees){
        if (a > 0) { return convAtan2(Math.atan(o / a), returnDegrees); }
        if (a < 0) {
            return o >= 0? convAtan2(Math.atan(o / a) + PI, returnDegrees) : convAtan2(Math.atan(o / a) - PI, returnDegrees);
        }
        if (o > 0) { return convAtan2(PI/2, returnDegrees); }
        if (o < 0) { return convAtan2(-PI/2, returnDegrees); }

        return 0;
    }
    public static double atan2(double o, double a){
        return atan2(o, a, false);
    }


    private static double convAtan2(double n, boolean returnDegrees){
        return returnDegrees ? n * RadToDeg : n;
    }

    /**
     * Returns the smaller of the distances between a to b and a to c
     */
    public static double minAbsDiff(double a, double b, double c) {
        return Math.min(Math.abs(a - b), Math.abs(a - c));
    }

    public static Vec3 ApplySpread(Vec3 dir, float spread){
        // dir vector is guaranteed to be unit i think
        if (spread <= 0) {
            return dir;
        }
        float radSpread = (float) (Math.max(spread, 0) * Mather.DegToRad);
        // la idea es pensar un circulo aleatorio donde radSpread es el radio que va a ser multiplicado por un numero de 0 a 1
        // y el angulo va a ir de 0 a 2pi
        float a = Mather.RANDOM.nextFloat() * Mth.TWO_PI;
        // maldita trigonometria no entiendo ni mrd
        // la idea es hacer un cono de diametro spread
        float cosTheta = 1.0F - Mather.RANDOM.nextFloat() * (1.0F - Mth.cos(spread / 2f * Mth.DEG_TO_RAD));
        float sinTheta = Mth.sqrt(1.0F - cosTheta * cosTheta);

        // el ternario es por el caso muuuuy improbable de que sean paralelos los cross product y de 0
        // y se cague encima el juego (hairy ball teorem strikes again?) : no
        Vec3 right = dir.cross(Math.abs(dir.y) > 0.99f ? new Vec3(0, 0, 1) : new Vec3(0, 1, 0)).normalize();
        Vec3 up = right.cross(dir).normalize();

        return dir.scale(cosTheta)
            .add(right.scale(sinTheta * Mth.cos(a)))
            .add(up.scale(sinTheta * Mth.sin(a))).normalize();
    }

    public static Vec3 GaussianSpread(Vec3 dir, float spread){
        float radSpread = (float) (Math.max(spread, 0) * Mather.DegToRad);
        Random random = new Random();
        double theta = Mather.atan2(dir.y, dir.x) + Math.clamp(random.nextGaussian() * 0.4D, -1, 1) * radSpread;
        double phi = Math.acos(dir.z) + Math.clamp(random.nextGaussian() * 0.4D, -1, 1) * radSpread;
        phi = Math.min(Math.PI, phi);
        return new Vec3(Math.sin(phi) * Math.cos(theta), Math.sin(phi) * Math.sin(theta), Math.cos(phi));
    }

}
