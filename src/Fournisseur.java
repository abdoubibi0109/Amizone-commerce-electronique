import org.w3c.dom.ls.LSOutput;

import java.util.ArrayList;

/**
 * Classe représentant un fournisseur sur le site Amizone.
 * Un fournisseur peut vendre des produits aux consommateurs.
 *
 * @author Abdourahmane Bibi Ndiaye
 * @version E25
 * Code permanent: NDIA63340605
 */
public class Fournisseur extends Utilisateur {

    //-----------------------------------
    // ATTRIBUT D'INSTANCE PRIVÉ
    //-----------------------------------

    private ArrayList<Produit> produits;

    //-----------------------------------
    // CONSTRUCTEURS
    //-----------------------------------

    /**
     * Constructeur d'initialisation.
     *
     * @param pseudo   le pseudonyme de ce fournisseur
     * @param motPasse le mot de passe de ce fournisseur
     * @param courriel le courriel de ce fournisseur
     */
    public Fournisseur(String pseudo, String motPasse, String courriel) {
        super(pseudo, motPasse, courriel);
        this.produits = new ArrayList<Produit>();
    }

    /**
     * Constructeur de copie.
     *
     * @param fournisseur le fournisseur dont on veut une copie de surface
     */
    public Fournisseur(Fournisseur fournisseur) {
        super(fournisseur);
        this.produits = (ArrayList<Produit>) fournisseur.produits.clone();
    }

    public Fournisseur(Utilisateur utilisateur, ArrayList<Produit> produits) {
        super(utilisateur);
        this.produits = produits;
    }

    //-----------------------------------
    // REDÉFINITIONS DES MÉTHODES ABSTRAITES
    //-----------------------------------

    /**
     * Compile le profil de ce fournisseur basé sur les produits qu'il vend.
     *
     * @return une liste des catégories différentes des produits en stock
     */
    @Override
    public ArrayList<String> compilerProfil() {
        ArrayList<String> profil = new ArrayList<String>();

        for (Produit produit : produits) {
            if (produit.getQuantite() > 0) {
                String categorie = produit.getCategorie();
                if (!profil.contains(categorie)) {
                    profil.add(categorie);
                }
            }
        }

        return profil;
    }

    /**
     * Permet à ce fournisseur d'évaluer un consommateur.
     *
     * @param consommateur le consommateur à évaluer
     * @param eval         l'évaluation donnée (entre 1 et 5 inclusivement)
     * @throws Exception en cas d'erreur de validation
     */
    @Override
    public void evaluer(Utilisateur consommateur, int eval) throws Exception {
        // Vérifications dans l'ordre spécifié
        if (consommateur == null) {
            throw new NullPointerException();
        }

        if (!(consommateur instanceof Consommateur)) {
            throw new ClassCastException();
        }

        // Vérifier si ce consommateur a acheté des produits de ce fournisseur
        Consommateur cons = (Consommateur) consommateur;
        boolean aAchete = false;
        for (Produit produit : cons.getAchats()) {
            if (produit.getIdFournisseur() == this.getId()) {
                aAchete = true;
                break;
            }
        }

        if (!aAchete) {
            throw new Exception("Erreur, ce fournisseur ne peut pas evaluer ce consommateur.");
        }

        if (eval < 1 || eval > 5) {
            throw new Exception("Erreur, l'evaluation doit etre un nombre entier entre 1 et 5 inclusivement.");
        }

        // Ajouter l'évaluation à la fin de la liste du consommateur
        consommateur.ajouterEvaluation(eval);
    }

    //-----------------------------------
    // MÉTHODES D'INSTANCE PUBLIQUES
    //-----------------------------------

    /**
     * Retourne la liste des produits vendus par ce fournisseur.
     *
     * @return la liste des produits
     */
    public ArrayList<Produit> getProduits() {
        return produits;
    }

    /**
     * Ajoute un nouveau produit à la liste des produits vendus.
     *
     * @param produit     le produit à ajouter
     * @param qteEnStock  la quantité en stock initiale
     * @param prixDeVente le prix de vente du produit
     * @throws Exception en cas d'erreur de validation
     */
    public void ajouterNouveauProduit(Produit produit, int qteEnStock, double prixDeVente) throws Exception {
        // Vérifications dans l'ordre spécifié
        if (produit == null) {
            throw new ExceptionProduitInvalide();
        }

        if (qteEnStock <= 0) {
            throw new Exception("Erreur, quantite invalide.");
        }

        if (prixDeVente <= 0) {
            throw new Exception("Erreur, prix invalide.");
        }

        // Vérifier si le produit existe déjà
        for (Produit p : produits) {
            if (p.equals(produit)) {
                throw new Exception("Erreur, ce produit ne peut etre ajoute car il existe deja.");
            }
        }

        // Créer une copie du produit et configurer ses attributs
        Produit copieProduit = new Produit(produit);
        copieProduit.setIdFournisseur(this.getId());
        copieProduit.setQuantite(qteEnStock);
        copieProduit.setPrix(prixDeVente);

        // Ajouter à la fin de la liste
        produits.add(copieProduit);
    }

    /**
     * Recherche et retourne un produit par son code.
     *
     * @param code le code du produit recherché
     * @return le produit s'il est trouvé, null sinon
     */
    public Produit obtenirProduit(int code) {
        for (Produit produit : produits) {
            if (produit.getCode() == code) {
                return produit;
            }
        }
        return null;
    }

    /**
     * Diminue la quantité en stock d'un produit après une vente.
     *
     * @param codeProduit le code du produit vendu
     * @param qteVendue   la quantité vendue
     * @throws Exception en cas d'erreur de validation
     */
    public void vendre(int codeProduit, int qteVendue) throws Exception {
        // Trouver le produit
        Produit produit = obtenirProduit(codeProduit);

        if (produit == null) {
            throw new Exception("Erreur, ce produit n'est pas vendu par ce fournisseur.");
        }

        if (qteVendue <= 0 || qteVendue > produit.getQuantite()) {
            throw new Exception("Erreur, quantite invalide.");
        }

        // Diminuer la quantité
        produit.diminuerQuantite(qteVendue);
    }

    //-----------------------------------
    // REDÉFINITION DE TOSTRING
    //-----------------------------------

    /**
     * Retourne une representation sous forme de chaine de caracteres de ce
     * Fournisseur.
     *
     * @return une representation sous forme de chaine de caracteres de ce
     * Fournisseur.
     */
    @Override
    public String toString() {
        return super.toString() + " - " + produits.size();
    }
     
}