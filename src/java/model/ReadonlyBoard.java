package model;

import java.util.List;

/**
 * Readonly board interface.
 */
public interface ReadonlyBoard {
  /**
   * Get cell at the given coordinate.
   *
   * @param row row
   * @param col column
   * @return cell at the given coordinate.
   */
  ReadonlyCell getCell(int row, int col);

  /**
   * Return the possible moves at the given coordinate. If there is no piece, return an empty list.
   *
   * @param row row
   * @param col column
   * @return the possible moves at the given coordinate.
   */
  List<Position> getPossibleMoves(int row, int col);
}
