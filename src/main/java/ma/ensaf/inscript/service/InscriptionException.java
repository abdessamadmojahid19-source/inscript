package ma.ensaf.inscript.service;

import jakarta.ejb.ApplicationException;

/** Une règle métier n'est pas respectée. Le message est fait pour être affiché. */
@ApplicationException(rollback = true)      // arrive telle quelle à la servlet ET annule la transaction
public class InscriptionException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public InscriptionException(String message) {
        super(message);
    }
}