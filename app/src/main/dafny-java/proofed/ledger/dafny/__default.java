package proofed.ledger.dafny;

/**
 * Dafny's Java backend emits module constants as calls to {@code __default}.
 * For an extern module it generates {@code _ExternBase___default} instead, so
 * this adapter supplies the class those calls expect.
 */
public class __default extends _ExternBase___default {
}
