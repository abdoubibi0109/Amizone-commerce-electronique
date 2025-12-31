import java.util.ArrayList;

/**
 * Classe de gestion du site de commerce électronique Amizone.
 * Cette classe met en relation les consommateurs et les fournisseurs,
 * et fournit des services de recommandations et de recherche.
 *
 * @author Abdourahmane Bibi Ndiaye
 * @version E25
 * Code permanent: NDIA63340605
 */
public class Amizone {

    //-----------------------------------
    // CONSTANTES DE CLASSE PUBLIQUES
    //-----------------------------------

    public final static String MSG_ERR_UTILIS_NULL = "Erreur, utilisateur null.";
    public final static String MSG_ERR_FOURN_AUCUN_PRODUIT =
            "Erreur, ce fournisseur ne vend aucun produit.";
    public final static String MSG_ERR_UTILIS_EXISTANT =
            "Erreur, cet utilisateur existe deja.";

    //-----------------------------------
    // ATTRIBUT D'INSTANCE PRIVÉ
    //-----------------------------------

    private ArrayList<Utilisateur> utilisateurs;

    //-----------------------------------
    // CONSTRUCTEUR
    //-----------------------------------

    /**
     * Constructeur sans argument qui initialise la liste des utilisateurs.
     */
    public Amizone() {
        this.utilisateurs = new ArrayList<Utilisateur>();
    }

    //-----------------------------------
    // MÉTHODES D'INSTANCE PUBLIQUES
    //-----------------------------------

    /**
     * Retourne le nombre d'utilisateurs inscrits sur le site.
     * @return le nombre d'utilisateurs
     */
    public int getNbrUtilisateurs() {
        return utilisateurs.size();
    }

    /**
     * Inscrit un utilisateur sur le site Amizone.
     * @param utilisateur l'utilisateur à inscrire
     * @throws Exception en cas d'erreur de validation
     */
    public void inscrireUtilisateur(Utilisateur utilisateur) throws Exception {
        // Vérifications dans l'ordre spécifié
        if (utilisateur == null) {
            throw new Exception(MSG_ERR_UTILIS_NULL);
        }

        // Si c'est un fournisseur, vérifier qu'il vend au moins un produit
        if (utilisateur instanceof Fournisseur) {
            Fournisseur fournisseur = (Fournisseur) utilisateur;
            boolean vendProduit = false;
            for (Produit produit : fournisseur.getProduits()) {
                if (produit.getQuantite() > 0) {
                    vendProduit = true;
                    break;
                }
            }
            if (!vendProduit) {
                throw new Exception(MSG_ERR_FOURN_AUCUN_PRODUIT);
            }
        }

        // Vérifier si l'utilisateur existe déjà
        if (utilisateurs.contains(utilisateur)) {
            throw new Exception(MSG_ERR_UTILIS_EXISTANT);
        }

        // Ajouter en fin de liste
        utilisateurs.add(utilisateur);
    }

    /**
     * Recommande des utilisateurs basés sur la similarité des profils.
     * @param utilisateur l'utilisateur pour qui faire des recommandations
     * @return une liste d'utilisateurs recommandés
     * @throws Exception si l'utilisateur est null
     */
    public ArrayList<Utilisateur> recommanderUtilisateurs(Utilisateur utilisateur) throws Exception {
        if (utilisateur == null) {
            throw new Exception(MSG_ERR_UTILIS_NULL);
        }

        ArrayList<Utilisateur> recommandations = new ArrayList<Utilisateur>();
        ArrayList<String> profilUtilisateur = utilisateur.compilerProfil();

        for (Utilisateur autreUtilisateur : utilisateurs) {
            // Ne pas se recommander soi-même
            if (autreUtilisateur.equals(utilisateur)) {
                continue;
            }

            // Vérifier le type d'utilisateur approprié
            boolean typeValide = false;
            if (utilisateur instanceof Consommateur && autreUtilisateur instanceof Fournisseur) {
                typeValide = true;
            } else if (utilisateur instanceof Fournisseur && autreUtilisateur instanceof Consommateur) {
                typeValide = true;
            }

            if (typeValide) {
                ArrayList<String> profilAutre = autreUtilisateur.compilerProfil();

                // Vérifier s'il y a une catégorie en commun (sans tenir compte de la casse)
                boolean profilsSimilaires = false;
                for (String categorieUtilisateur : profilUtilisateur) {
                    for (String categorieAutre : profilAutre) {
                        if (categorieUtilisateur.equalsIgnoreCase(categorieAutre)) {
                            profilsSimilaires = true;
                            break;
                        }
                    }
                    if (profilsSimilaires) {
                        break;
                    }
                }

                if (profilsSimilaires) {
                    recommandations.add(autreUtilisateur);
                }
            }
        }

        return recommandations;
    }

    /**
     * Recommande des produits d'un fournisseur pour un consommateur.
     * @param fournisseur le fournisseur dont on veut les produits
     * @param consommateur le consommateur pour qui recommander
     * @return une liste de produits recommandés
     * @throws Exception si un paramètre est null
     */
    public ArrayList<Produit> recommanderProduits(Fournisseur fournisseur, Consommateur consommateur) throws Exception {
        if (fournisseur == null || consommateur == null) {
            throw new Exception(MSG_ERR_UTILIS_NULL);
        }

        ArrayList<Produit> recommandations = new ArrayList<Produit>();
        ArrayList<String> profilConsommateur = consommateur.compilerProfil();

        for (Produit produit : fournisseur.getProduits()) {
            // Vérifier que le produit est en stock
            if (produit.getQuantite() > 0) {
                // Vérifier si la catégorie du produit intéresse le consommateur
                for (String categorieConsommateur : profilConsommateur) {
                    if (produit.getCategorie().equalsIgnoreCase(categorieConsommateur)) {
                        recommandations.add(produit);
                        break;
                    }
                }
            }
        }

        return recommandations;
    }

    /**
     * Effectue une transaction entre un fournisseur et un consommateur.
     * @param fournisseur le fournisseur qui vend
     * @param consommateur le consommateur qui achète
     * @param codeProduit le code du produit à vendre/acheter
     * @param quantite la quantité à vendre/acheter
     * @throws Exception en cas d'erreur de validation
     */
    public void effectuerTransaction(Fournisseur fournisseur, Consommateur consommateur,
                                     int codeProduit, int quantite) throws Exception {

        // Vérifier que le produit existe chez le fournisseur
        Produit produit = fournisseur.obtenirProduit(codeProduit);
        if (produit == null) {
            throw new Exception("Erreur, ce produit n'est pas vendu par ce fournisseur.");
        }

        // Vérifier la quantité
        if (quantite <= 0 || quantite > produit.getQuantite()) {
            throw new Exception("Erreur, quantite invalide.");
        }

        // Effectuer l'achat du côté consommateur
        consommateur.acheter(produit, quantite);

        // Effectuer la vente du côté fournisseur
        fournisseur.vendre(codeProduit, quantite);
    }

    /**
     * Recherche des produits par mot-clé dans leur description.
     * @param motCle le mot-clé à rechercher
     * @return une liste de produits contenant le mot-clé
     */
    public ArrayList<Produit> rechercherProduitsParMotCle(String motCle) {
        ArrayList<Produit> resultats = new ArrayList<Produit>();

        if (motCle == null) {
            return resultats;
        }

        for (Utilisateur utilisateur : utilisateurs) {
            if (utilisateur instanceof Fournisseur) {
                Fournisseur fournisseur = (Fournisseur) utilisateur;
                for (Produit produit : fournisseur.getProduits()) {
                    // Vérifier que le produit est en stock
                    if (produit.getQuantite() > 0) {
                        // Recherche sans tenir compte de la casse
                        if (produit.getDescription().toLowerCase().contains(motCle.toLowerCase())) {
                            resultats.add(produit);
                        }
                    }
                }
            }
        }

        return resultats;
    }

    /**
     * Recherche des fournisseurs qui vendent un produit donné, ordonnés par évaluation.
     * @param codeProduit le code du produit recherché
     * @return une liste de fournisseurs ordonnée par évaluation décroissante
     */
    public ArrayList<Fournisseur> rechercherFournisseursParEvaluation(int codeProduit) {
        ArrayList<Fournisseur> fournisseursAvecEvaluations = new ArrayList<Fournisseur>();

        // Collecter les fournisseurs qui vendent le produit et ont des évaluations
        for (Utilisateur utilisateur : utilisateurs) {
            if (utilisateur instanceof Fournisseur) {
                Fournisseur fournisseur = (Fournisseur) utilisateur;
                Produit produit = fournisseur.obtenirProduit(codeProduit);

                // Vérifier que le fournisseur vend ce produit en stock et a des évaluations
                if (produit != null && produit.getQuantite() > 0 &&
                        !fournisseur.getEvaluations().isEmpty()) {
                    fournisseursAvecEvaluations.add(fournisseur);
                }
            }
        }

        // Trier par évaluation décroissante (insertion sort pour simplicité)
        for (int i = 1; i < fournisseursAvecEvaluations.size(); i++) {
            Fournisseur current = fournisseursAvecEvaluations.get(i);
            double currentEval = current.evaluationMoyenne();
            int j = i - 1;

            while (j >= 0 && fournisseursAvecEvaluations.get(j).evaluationMoyenne() < currentEval) {
                fournisseursAvecEvaluations.set(j + 1, fournisseursAvecEvaluations.get(j));
                j--;
            }
            fournisseursAvecEvaluations.set(j + 1, current);
        }

        return fournisseursAvecEvaluations;
    }
}