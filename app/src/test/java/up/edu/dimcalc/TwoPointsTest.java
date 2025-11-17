package up.edu.dimcalc;

import static org.junit.Assert.*;

import android.graphics.Point;

import org.junit.Test;

import java.util.Random;

public class TwoPointsTest {

    /** when created, getPoint() should show both points at the origin */
    @Test
    public void getPoint() throws Exception {
        TwoPoints testPoints = new TwoPoints();
        Point p1 = testPoints.getPoint(0);// index originally 0
        Point p2 = testPoints.getPoint(1);
        assertEquals(0, p1.x);
        assertEquals(0, p1.y);
        assertEquals(0, p2.x);
        assertEquals(0, p2.y);
    }

    /** verify that arbitrary values are properly stored via setPoint() */
    @Test
    public void setPoint() throws Exception {
        TwoPoints testPoints = new TwoPoints();
        testPoints.setPoint(0, 5, -3);
        testPoints.setPoint(1, -3, 5);
        Point p1 = testPoints.getPoint(0);
        Point p2 = testPoints.getPoint(1);
        assertEquals(5, p1.x);
        assertEquals(-3, p1.y);
        assertEquals(-3, p2.x);
        assertEquals(5, p2.y);
    }

    @Test
    public void randomValue() {

        // generate random numbers
        Random rand = new Random();
        int rand1 = rand.nextInt(20) - 10;
        int rand2 = rand.nextInt(20) - 10;
        int rand3 = rand.nextInt(20) - 10;
        int rand4 = rand.nextInt(20) - 10;

        TwoPoints randPoint = new TwoPoints();
        randPoint.setPoint(0, rand1, rand2);
        randPoint.setPoint(1, rand3, rand4);
        Point r1 = randPoint.getPoint(0);
        Point r2 = randPoint.getPoint(1);

        assertEquals(rand1, r1.x);
        assertEquals(rand2, r1.y);
        assertEquals(rand3, r2.x);
        assertEquals(rand4, r2.y);

    }

    @Test
    public void setOrigin() {
    }

    @Test
    public void copy() {
    }

    @Test
    public void distance() {
    }

    @Test
    public void slope() {
    }
}