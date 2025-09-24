package ru.job4j.chess.firuges.black;

import org.junit.jupiter.api.Test;
import ru.job4j.chess.ImpossibleMoveException;
import ru.job4j.chess.firuges.Cell;
import ru.job4j.chess.firuges.Figure;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BishopBlackTest {

    @Test
    void whenPositionC1ThenPositionReturnsC1() {
        BishopBlack bishop = new BishopBlack(Cell.C1);
        assertThat(bishop.position()).isEqualTo(Cell.C1);
    }

    @Test
    void whenCopyToD2ThenNewBishopHasPositionD2() {
        BishopBlack bishop = new BishopBlack(Cell.C1);
        Figure copied = bishop.copy(Cell.D2);
        assertThat(copied.position()).isEqualTo(Cell.D2);
    }

    @Test
    void whenWayFromC1ToG5ThenD2E3F4G5() {
        BishopBlack bishop = new BishopBlack(Cell.C1);
        Cell[] expected = {Cell.D2, Cell.E3, Cell.F4, Cell.G5};
        Cell[] result = bishop.way(Cell.G5);
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void whenNotDiagonalThenException() {
        BishopBlack bishop = new BishopBlack(Cell.C1);
        assertThatThrownBy(() -> bishop.way(Cell.C2))
                .isInstanceOf(ImpossibleMoveException.class)
                .hasMessageContaining(
                        "Could not move by diagonal from C1 to C2"
                );
    }
}
