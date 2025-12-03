package model;

/**
 * Class for chess cell.
 */
public class ChessCell implements Cell {
  private Piece piece;

  /**
   * Constructor with no argument. Set the piece as null.
   */
  public ChessCell() {
    this.piece = null;
  }

  /**
   * Constructor with piece argument.
   *
   * @param piece piece to place
   */
  public ChessCell(Piece piece) {
    this.piece = piece;
  }

  @Override
  public Piece placePiece(Piece piece) {
    Piece capturedPiece = removePiece();
    this.piece = piece;
    return capturedPiece;
  }

  @Override
  public Piece removePiece() {
    Piece temp = this.piece;
    this.piece = null;
    return temp;
  }

  @Override
  public Piece getPiece() {
    return this.piece;
  }

  @Override
  public boolean isEmpty() {
    return this.piece == null;
  }
}
