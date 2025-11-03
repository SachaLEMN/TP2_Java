public class Article {

    public Integer code;
//    public Integer idFournisseur;
    public String nom;
    public Double prix;
    public Integer qtit_stock;

    public Article(Integer code/*, Integer idFournisseur*/, String nom, Double prix, Integer qtit_stock)
    {
        this.code = code;
//        this.idFournisseur = idFournisseur;
        this.nom = nom;
        this.prix = prix;
        this.qtit_stock = qtit_stock;
    }

    public Article(Article autre)
    {
        this.code = autre.code;
//        this.idFournisseur = autre.idFournisseur;
        this.nom = autre.nom;
        this.prix = autre.prix;
        this.qtit_stock = autre.qtit_stock;
    }

    public Integer getCode() { return code; }
    public void setCode(int code) { this.code = code; }

//    public Integer getFournisseur() { return idFournisseur; }
//    public void setFournisseur(Integer idFournisseur) { this.idFournisseur = idFournisseur; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public Double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }

    public Integer getQtit_stock() { return qtit_stock; }
    public void setQtit_stock(int qtit_stock) { this.qtit_stock = qtit_stock; }

    public boolean compare(Article autre)
    {
        return this.code.equals(autre.code);
    }

    public void affiche()
    {
        System.out.println(this.toString());
    }

    public String toString()
    {
        return "Article [code=" + code +
                ", nom=" + nom +
//                ", idFournisseur=" + idFournisseur +
                ", prix=" + prix +
                ", quantité en Stock=" + qtit_stock + "]";
    }

    public Double getPrixEnEuro(Double change)
    {
        return this.prix*change;
    }
}
