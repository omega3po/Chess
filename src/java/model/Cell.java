package model;

/**
 * Cell interface.
 */
public interface Cell extends ReadonlyCell {
  /**
   * Put a given piece to the cell.
   *
   * @param piece piece to place
   */
  Piece placePiece(Piece piece);

  /**
   * Remove piece at the cell. Do nothing if there is no piece.
   */
  Piece removePiece();
}
