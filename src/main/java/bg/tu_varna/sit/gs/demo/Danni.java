package bg.tu_varna.sit.gs.demo;

// Промени данните тук, запази файла и стартирай Main отново.
public final class Danni {
    private Danni() {}

    // 1 = първият пример, 2 = вторият пример от упражнение 12.
    public static final int NABOR = 1;

    // Ново условие? Избери NABOR = 1 и смени само тези три двойки (x, y).
    // Трите x трябва да са различни. Полиномът се пресмята автоматично.
    private static final float[][] FIRST = {
        {-0.8f,  0.5f}, // A
        {-0.4f, -0.1f}, // B
        { 0.3f,  0.6f}  // C
    };

    private static final float[][] SECOND = {
        {-0.4f, -0.8f}, // A
        {-0.1f,  0.6f}, // B
        { 0.3f, -0.6f}  // C
    };

    public static final float STEP = 0.005f; // положителна стъпка за кадър
    public static final float SCALE = 0.45f; // размер на къщата

    public static final float[][] POINTS = switch (NABOR) {
        case 1 -> FIRST;
        case 2 -> SECOND;
        default -> throw new IllegalArgumentException("NABOR трябва да е 1 или 2.");
    };

    // Само ако условието задава други граници, постави числата вдясно от =.
    public static final float X_MIN = Math.min(POINTS[0][0], Math.min(POINTS[1][0], POINTS[2][0]));
    public static final float X_MAX = Math.max(POINTS[0][0], Math.max(POINTS[1][0], POINTS[2][0]));
}
