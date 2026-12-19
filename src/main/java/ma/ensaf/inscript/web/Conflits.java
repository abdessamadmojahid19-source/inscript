package ma.ensaf.inscript.web;

import jakarta.ejb.EJBException;

final class Conflits {

    private Conflits() {
    }

    /** Vrai si l'erreur vient du verrouillage optimiste (@Version). */
    static boolean estConflitDeVersion(EJBException e) {
        for (Throwable cause = e; cause != null; cause = cause.getCause()) {
            if (cause.getClass().getSimpleName().equals("OptimisticLockException")) {
                return true;
            }
        }
        return false;
    }
}