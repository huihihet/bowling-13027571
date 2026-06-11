import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BowlingGameTest {

    private BowlingGame game;

    @BeforeEach
    void setUp() {
        game = new BowlingGame();
    }

    @Test
    @DisplayName("모든 투구가 0점이면 총점은 0이다")
    void gutterGame() {
        rollMany(20, 0);

        assertEquals(0, game.score());
    }

    @Test
    @DisplayName("12번 연속 스트라이크의 총점은 300이다")
    void perfectGame() {
        rollMany(12, 10);

        assertEquals(300, game.score());
    }

    @Test
    @DisplayName("스트라이크 이후 두 투구가 보너스로 더해진다")
    void oneStrike() {
        game.roll(10); // 스트라이크
        game.roll(3);
        game.roll(4);
        rollMany(16, 0);

        assertEquals(24, game.score());
    }

    @Test
    @DisplayName("스페어 이후 첫 투구가 보너스로 더해진다")
    void oneSpare() {
        game.roll(5);
        game.roll(5); // 스페어
        game.roll(3);
        rollMany(17, 0);

        assertEquals(16, game.score());
    }

    @Test
    @DisplayName("모든 투구가 1점이면 총점은 20이다")
    void allOnes() {
        rollMany(20, 1);

        assertEquals(20, game.score());
    }

    private void rollMany(int times, int pins) {
        for (int i = 0; i < times; i++) {
            game.roll(pins);
        }
    }
}
