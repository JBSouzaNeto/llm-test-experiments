package br.edu.ufersa.examples;

import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Before;

public class CountWordTest {

    CountWord countWord;

    @Before
    public void setUp() {
        countWord = new CountWord();
    }

    @Test
    public void testCase01() {
        assertEquals(1, countWord.count("car"));
    }

    @Test
    public void testCase02() {
        assertEquals(1, countWord.count("cars"));
    }

    @Test
    public void testCase03() {
        assertEquals(1, countWord.count("carr "));
    }

    @Test
    public void testCase04() {
        assertEquals(1, countWord.count("cars "));
    }

    @Test
    public void testCase05() {
        assertEquals(2, countWord.count("carros, barcos"));
    }

    @Test
    public void testCase06() {
        assertEquals(0, countWord.count(""));
    }

    @Test
    public void testCase07() {
        assertEquals(0, countWord.count("casa"));
    }

    @Test
    public void testCase08() {
        assertEquals(0, countWord.count("123 !@#"));
    }

    @Test
    public void testCase09() {
        assertEquals(0, countWord.count("teste."));
    }

    @Test
    public void testCase10() {
        assertEquals(0, countWord.count("casa,"));
    }

    @Test
    public void testCase11() {
        assertEquals(2, countWord.count("palavras testes"));
    }

    @Test
    public void testCase12() {
        assertEquals(2, countWord.count("motor correr"));
    }

    @Test
    public void testCase13() {
        assertEquals(0, countWord.count("aviao"));
    }

    @Test
    public void testCase14() {
        assertEquals(0, countWord.count("a"));
    }

    @Test
    public void testCase15() {
        assertEquals(1, countWord.count("r"));
    }

    @Test
    public void testCase16() {
        assertEquals(1, countWord.count("s"));
    }
}
