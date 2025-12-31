import java.util.ArrayList;

/**
 * Classe représentant un consommateur sur le site Amizone.
 * Un consommateur peut acheter des produits vendus par des fournisseurs.
 * <p>
 * * @author Abdourahmane Bibi Ndiaye
 * * @version E25
 * * Code permanent: NDIA63340605
 */
public class Consommateur extends Utilisateur {

    //-----------------------------------
    // ATTRIBUT D'INSTANCE PRIVÉ
    //-----------------------------------

    private ArrayList<Produit> achats;

    //-----------------------------------
    // CONSTRUCTEURS
    //-----------------------------------

    /**
     * Constructeur d'initialisation.
     *
     * @param pseudo   le pseudonyme de ce consommateur
     * @param motPasse le mot de passe de ce consommateur
     * @param courriel le courriel de ce consommateur
     */
    public Consommateur(String pseudo, String motPasse, String courriel) {
        super(pseudo, motPasse, courriel);
        this.achats = new ArrayList<Produit>();
    }

    /**
     * Constructeur de copie.
     *
     * @param consommateur le consommateur dont on veut une copie de surface
     */
    public Consommateur(Consommateur consommateur) {
        super(consommateur);
        this.achats = (ArrayList<Produit>) consommateur.achats.clone();
    }

    //-----------------------------------
    // REDÉFINITIONS DES MÉTHODES ABSTRAITES
    //-----------------------------------

    /**
     * Compile le profil de ce consommateur basé sur ses achats.
     *
     * @return une liste des catégories différentes des produits achetés
     */
    @Override
    public ArrayList<String> compilerProfil() {
        ArrayList<String> profil = new ArrayList<String>();

        for (Produit produit : achats) {
            String categorie = produit.getCategorie();
            if (!profil.contains(categorie)) {
                profil.add(categorie);
            }
        }

        return profil;
    }

    /**
     * Permet à ce consommateur d'évaluer un fournisseur.
     *
     * @param fournisseur le fournisseur à évaluer
     * @param eval        l'évaluation donnée (entre 1 et 5 inclusivement)
     * @throws Exception en cas d'erreur de validation
     */
    @Override
    public void evaluer(Utilisateur fournisseur, int eval) throws Exception {
        // Vérification dans l'ordre spécifié
        if (fournisseur == null) {
            throw new NullPointerException();
        }

        if (!(fournisseur instanceof Fournisseur)) {
            throw new ClassCastException();
        }

        // Vérifier si ce consommateur a acheté des produits de ce fournisseur
        boolean aAchete = false;
        for (Produit produit : achats) {
            if (produit.getIdFournisseur() == fournisseur.getId()) {
                aAchete = true;
                break;
            }
        }

        if (!aAchete) {
            throw new Exception("Erreur, ce consommateur ne peut pas evaluer ce fournisseur.");
        }

        if (eval < 1 || eval > 5) {
            throw new Exception("Erreur, l'evaluation doit etre un nombre entier entre 1 et 5 inclusivement.");
        }

        // Ajouter l'évaluation à la fin de la liste du fournisseur
        fournisseur.ajouterEvaluation(eval);
    }

    //-----------------------------------
    // MÉTHODES D'INSTANCE PUBLIQUES
    //-----------------------------------

    /**
     * Retourne la liste des achats de ce consommateur.
     *
     * @return la liste des achats
     */
    public ArrayList<Produit> getAchats() {
        return achats;
    }

    /**
     * Permet à ce consommateur d'acheter un produit.
     *
     * @param produit    le produit acheté
     * @param qteAchetee la quantité achetée du produit
     * @throws Exception en cas d'erreur de validation
     */
    public void acheter(Produit produit, int qteAchetee) throws Exception {
        // Vérifications dans l'ordre spécifié
        if (produit == null) {
            throw new ExceptionProduitInvalide();
        }

        if (produit.getIdFournisseur() == 0) {
            throw new Exception("Erreur, ce produit n'est vendu par aucun fournisseur.");
        }

        if (qteAchetee <= 0 || qteAchetee > produit.getQuantite()) {
            throw new Exception("Erreur, quantite invalide.");
        }

        // Créer une copie du produit et ajuster la quantité
        Produit copieProduit = new Produit(produit);
        copieProduit.setQuantite(qteAchetee);

        // Ajouter à la fin de la liste des achats
        achats.add(copieProduit);
    }

    /**
     * Retourne la liste des id des fournisseurs de qui ce consommateur a acheté.
     *
     * @return une liste des id des fournisseurs (sans doublons)
     */
    public ArrayList<Integer> fournisseurs() {
        ArrayList<Integer> idsFournisseurs = new ArrayList<Integer>();

        for (Produit produit : achats) {
            Integer idFournisseur = produit.getIdFournisseur();
            if (!idsFournisseurs.contains(idFournisseur)) {
                idsFournisseurs.add(idFournisseur);
            }
        }

        return idsFournisseurs;
    }

    //-----------------------------------
    // REDÉFINITION DE TOSTRING
    //-----------------------------------

    /**
     * Retourne une representation sous forme de chaine de caracteres
     * de ce consommateur.
     *
     * @return une representation sous forme de chaine de caracteres
     * de ce consommateur.
     */
    @Override
    public String toString() {
        return super.toString() + " - " + achats.size();
    }
}