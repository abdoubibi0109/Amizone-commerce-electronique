import java.util.ArrayList;

/**
 * Classe abstraite représentant un utilisateur d'Amizone.
 * Les utilisateurs peuvent être des consommateurs ou des fournisseurs.
 *
 * @author Abdourahmane Bibi Ndiaye
 * @version E25
 * Code permanent: NDIA63340605
 */
public abstract class Utilisateur {

    //-----------------------------------
    // ATTRIBUT DE CLASSE PRIVÉ
    //-----------------------------------

    private static int seqId = 1;

    //-----------------------------------
    // ATTRIBUTS D'INSTANCE PRIVÉS
    //-----------------------------------

    private int id;
    private String pseudo;
    private String motPasse;
    private String courriel;
    private ArrayList<Integer> evaluations;

    //-----------------------------------
    // CONSTRUCTEURS
    //-----------------------------------

    /**
     * Constructeur d'initialisation.
     * @param pseudo le pseudonyme de cet utilisateur
     * @param motPasse le mot de passe de cet utilisateur
     * @param courriel le courriel de cet utilisateur
     */
    public Utilisateur(String pseudo, String motPasse, String courriel) {
        this.pseudo = pseudo;
        this.motPasse = motPasse;
        this.courriel = courriel;
        this.evaluations = new ArrayList<Integer>();
        this.id = seqId;
        seqId++;
    }

    /**
     * Constructeur de copie.
     * @param utilisateur l'utilisateur dont on veut une copie de surface
     */
    public Utilisateur(Utilisateur utilisateur) {
        this.id = utilisateur.id;
        this.pseudo = utilisateur.pseudo;
        this.motPasse = utilisateur.motPasse;
        this.courriel = utilisateur.courriel;
        this.evaluations = (ArrayList<Integer>) utilisateur.evaluations.clone();
    }

    //-----------------------------------
    // MÉTHODES ABSTRAITES
    //-----------------------------------

    /**
     * Compile le profil de cet utilisateur (ses préférences).
     * @return une liste de chaînes représentant le profil de cet utilisateur
     */
    public abstract ArrayList<String> compilerProfil();

    /**
     * Permet à cet utilisateur d'évaluer un autre utilisateur.
     * @param utilisateur l'utilisateur à évaluer
     * @param eval l'évaluation donnée (entre 1 et 5)
     */
    public abstract void evaluer(Utilisateur utilisateur, int eval) throws Exception;

    //-----------------------------------
    // GETTERS ET SETTERS
    //-----------------------------------

    /**
     * Retourne le pseudonyme de cet utilisateur.
     * @return le pseudonyme de cet utilisateur
     */
    public String getPseudo() {
        return pseudo;
    }

    /**
     * Retourne le mot de passe de cet utilisateur.
     * @return le mot de passe de cet utilisateur
     */
    public String getMotPasse() {
        return motPasse;
    }

    /**
     * Retourne le courriel de cet utilisateur.
     * @return le courriel de cet utilisateur
     */
    public String getCourriel() {
        return courriel;
    }

    /**
     * Retourne l'id de cet utilisateur.
     * @return l'id de cet utilisateur
     */
    public int getId() {
        return id;
    }

    /**
     * Retourne la liste des évaluations de cet utilisateur.
     * @return la liste des évaluations de cet utilisateur
     */
    public ArrayList<Integer> getEvaluations() {
        return evaluations;
    }

    /**
     * Modifie le pseudonyme de cet utilisateur.
     * @param pseudo le nouveau pseudonyme
     */
    public void setPseudo(String pseudo) {
        this.pseudo = pseudo;
    }

    /**
     * Modifie le mot de passe de cet utilisateur.
     * @param motPasse le nouveau mot de passe
     */
    public void setMotPasse(String motPasse) {
        this.motPasse = motPasse;
    }

    /**
     * Modifie le courriel de cet utilisateur.
     * @param courriel le nouveau courriel
     */
    public void setCourriel(String courriel) {
        this.courriel = courriel;
    }

    //-----------------------------------
    // AUTRES MÉTHODES D'INSTANCE PUBLIQUES
    //-----------------------------------

    /**
     * Calcule et retourne la moyenne des évaluations de cet utilisateur.
     * @return la moyenne des évaluations arrondie à deux décimales
     */
    public double evaluationMoyenne() {
        if (evaluations.isEmpty()) {
            return 0.0;
        }

        double somme = 0.0;
        for (Integer eval : evaluations) {
            somme += eval;
        }

        double moyenne = somme / evaluations.size();
        return (double) Math.round(moyenne * 100) / 100;
    }

    /**
     * Ajoute une évaluation à la liste des évaluations de cet utilisateur.
     * @param eval l'évaluation à ajouter (entre 1 et 5 inclusivement)
     * @throws Exception si l'évaluation n'est pas valide
     */
    public void ajouterEvaluation(int eval) throws Exception {
        if (eval < 1 || eval > 5) {
            throw new Exception("Erreur, l'evaluation doit etre un nombre entier entre 1 et 5 inclusivement.");
        }
        evaluations.add(eval);
    }

    //-----------------------------------
    // REDÉFINITIONS DE LA CLASSE OBJECT
    //-----------------------------------

    /**
     * Redéfinition de la méthode equals.
     * @param utilisateur l'utilisateur à comparer avec cet utilisateur
     * @return true si les utilisateurs ont le même id, false sinon
     */
    @Override
    public boolean equals(Object utilisateur) {
        return utilisateur != null
                && this.getClass() == utilisateur.getClass()
                && this.id == ((Utilisateur) utilisateur).id;
    }

    /**
     * Retourne une representation de cet utilisateur sous forme d'une chaine de
     * caracteres (son id, son pseudonyme, son mot de passe, son courriel et le
     * nombre de ses evaluations reçues).
     *
     * @return une representation de cet utilisateur sous forme d'une chaine de
     * caracteres.
     */
    @Override
    public String toString() {
        return id + " : " + pseudo + " - " + motPasse + " - " + courriel
                + " - " + evaluations.size();
    }
}