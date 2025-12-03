package model;

/**
 * Interface for read only cell.
 */
public interface ReadonlyCell {

  /**
   * Get piece at the given coordinates.
   *
   * @return the piece. Null if there is none.
   */
  Piece getPiece();

  /**
   * Return whether the cell is empty.
   *
   * @return whether the cell is empty
   */
  boolean isEmpty();

}
