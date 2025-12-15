import jdk.jfr.Description;
import org.example.Main;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    @DisplayName("Dane podstawowe")
    public void test1() {
        String wynik = Main.Szyfrowanie("abc", 3);
        Assertions.assertEquals("def", wynik);
    }

    @Test
    @DisplayName("Zawijanie")
    public void test2() {
        String wynik = Main.Szyfrowanie("xyz", 3);
        Assertions.assertEquals("abc", wynik);
    }

    @Test
    @DisplayName("Odszyfrowanie")
    public void test3() {
        String wynik = Main.Szyfrowanie("def", -3);
        Assertions.assertEquals("abc", wynik);
    }

    @Test
    @DisplayName("Klucz wiekszy niz dlugosc alfabetu")
    public void test4() {
        String wynik = Main.Szyfrowanie("abc", 29);
        Assertions.assertEquals("def", wynik);
    }

    @Test
    @DisplayName("Spacja w tekscie")
    public void test5() {
        String wynik = Main.Szyfrowanie("ab cd", 2);
        Assertions.assertEquals("cd ef", wynik);
    }
}
