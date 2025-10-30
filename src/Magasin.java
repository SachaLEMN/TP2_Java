public class Magasin {
    public String nomMagasin;
    public String proprietaire;
    public String  description;
    public Stock stock;

    public Magasin(String nomMagasin, String proprietaire, String description, Stock stock)
    {
        this.nomMagasin = nomMagasin;
        this.proprietaire = proprietaire;
        this.description = description;
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Magasin [" +
                "nomMagasin='" + nomMagasin + '\'' +
                ", proprietaire='" + proprietaire + '\'' +
                ", description='" + description + '\'' +
                ", stock=\n" + stock.toString() +
                ']';
    }
}