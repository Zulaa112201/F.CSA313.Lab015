package mn.edu.must.sqat;

/**
 * Лаб 15 — Энгийн тооны машин.
 *
 * <p>Бүхэл тоон дээрх нэмэх, хасах, үржүүлэх, хуваах үйлдлүүд.</p>
 */
public final class Calculator {

    /** Хоёр тооны нийлбэр. */
    public int add(int a, int b) {
        return a + b;
    }

    /** Хоёр тооны ялгавар. */
    public int subtract(int a, int b) {
        return a - b;
    }

    /** Хоёр тооны үржвэр. */
    public int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Бүхэл тоон хуваалт: бутархай хэсгийг 0-ийн зүг таслана, жишээ нь -7 / 2 = -3.
     * Integer.MIN_VALUE / -1 нь int-д багтахгүй тул Integer.MIN_VALUE хэвээр буцна.
     *
     * @throws IllegalArgumentException хуваагч b нь 0 үед
     */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("0-д хуваах боломжгүй");
        }
        return a / b;
    }

    /** a нь b-ийн хэдэн хувь болохыг буцаана; b == 0 үед 0 буцаана. */
    public double percentOf(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a * 100.0 / b;
    }
}
