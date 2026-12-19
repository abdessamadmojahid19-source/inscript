package ma.ensaf.inscript.model;

/** Les deux filières de l'école. */
public final class Filieres {

    private Filieres() {
    }

    public static boolean existe(String filiere) {
        return "GI".equals(filiere) || "GM".equals(filiere);
    }
}
