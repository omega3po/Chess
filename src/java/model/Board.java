package model;

/**
 * Board interface.
 */
public interface Board extends ReadonlyBoard {
  /**
   * Move piece at start position to end position.
   *
   * @param start start position
   * @param end   position
   * @throws IllegalArgumentException if there is no piece at start position
   */
  void move(Position start, Position end) throws IllegalArgumentException;

  /**
   * Force to place piece at the given coordinate.
   *
   * @param piece piece to place
   * @param row   row
   * @param col   column
   */
  void placePiece(Piece piece, int row, int col);

  /**
   * Reset the board to the initial state.
   */
  void reset();
}
