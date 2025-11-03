import java.io.*;
import java.util.List;
import java.util.TreeMap;

public class Stock {
    private bdUtil db;
    TreeMap<Integer, Article> articles;

    public Stock()
    {
        articles = new TreeMap<>();
        db = new bdUtil();

        List<Article> articlesBDD = db.getFromDB();
        for (Article a : articlesBDD) {
            articles.put(a.getCode(), a);
        }
    }

    public Stock(Stock autre)
    {
        this.articles = new TreeMap<>();
        for (Article a : autre.articles.values())
        {
            this.articles.put(a.getCode(), new Article(a));
        }
    }

    public Article getArticleByCode(int code) {
        return articles.get(code);
    }

    public void insertion(Article a)
    {
        if(articles.containsKey(a.getCode()))
        {
            throw new IllegalArgumentException("Erreur : un article avec ce code existe déjà !");
        }
        articles.put(a.getCode(), a);

        db.setIntoDB(a);
    }

    public Double prix(int code)
    {
        Article a = articles.get(code);
        if(a == null)
        {
            throw new IllegalArgumentException("Article introuvable pour le code " + code);
        }
        return a.getPrix();
    }

    public Double vendre(int code, int nbArt)
    {
        Article a = articles.get(code);
        if (a == null)
        {
            throw new IllegalArgumentException("Article introuvable !");
        }
        if (a.getQtit_stock() < nbArt)
        {
            throw new IllegalArgumentException("Pas assez de cet article en stock !");
        }
        a.setQtit_stock(a.getQtit_stock() - nbArt);
        return a.getPrix() * nbArt;
    }

    public void achat(int code, int nbArt)
    {
        Article a = articles.get(code);
        if (a != null) {
            a.setQtit_stock(a.getQtit_stock() + nbArt);
        }
        else {
            a = new Article(code, /*0,*/ "Inconnu", 0.0, nbArt);
            System.out.println("Merci de préciser l'id fournisseur, le nom de l'article ainsi que son prix");
            articles.put(code, a);
        }
    }

    public Boolean supprime(int code)
    {
        Article a = articles.get(code);
        if (a != null && a.getQtit_stock() > 0)
        {
            articles.remove(code);
            db.deleteFromDB(code);
            return true;
        }
        return false;
    }

    public void chargerDepuisFichier(String cheminFichier) {
        try (BufferedReader br = new BufferedReader(new FileReader(cheminFichier))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {
                if (ligne.trim().isEmpty()) continue;
                String[] parts = ligne.split(";");
                int code = Integer.parseInt(parts[0]);
                int codeFournisseur = Integer.parseInt(parts[1]);
                String nom = parts[2];
                double prix = Double.parseDouble(parts[3]);
                int qte = Integer.parseInt(parts[4]);
                Article article = new Article(code, /*codeFournisseur,*/ nom, prix, qte);
                insertion(article);
            }
            System.out.println("Articles chargés depuis " + cheminFichier);
        } catch (IOException e) {
            System.out.println("Erreur de lecture du fichier " + cheminFichier + " : " + e.getMessage());
        }
    }

    public void sauvegarderDansFichier(String cheminFichier) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(cheminFichier))) {
            for (Article article : articles.values()) {
                bw.write(article.getCode() + ";" +
//                        article.getFournisseur() + ";" +
                        article.getNom() + ";" +
                        article.getPrix() + ";" +
                        article.getQtit_stock());
                bw.newLine();
            }
            System.out.println("Données sauvegardées dans " + cheminFichier);
        } catch (IOException e) {
            System.out.println("Erreur d’écriture du fichier " + cheminFichier + " : " + e.getMessage());
        }
    }


    public void affiche() {
        for (Article a : articles.values()) {
            System.out.println(a);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Contenu du stock :\n");
        for (Article a : articles.values()) {
            sb.append(a.toString()).append("\n");
        }
        return sb.toString();
    }
}
