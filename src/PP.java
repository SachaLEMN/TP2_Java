import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;


public class PP {
    static void main() throws IOException, InterruptedException
    {
        Stock monStock = new Stock();
        Scanner scanner = new Scanner(System.in );
        boolean repeat = true;

        while(repeat){
            clearConsole();
            System.out.println("""
                    -------------------------------------
                    Choisir une fonctionnalité :
                    1- Gestion articles
                    2- Gestion magasin
                    3- Quitter
                    --------------------------------------------""");
            int choix = scanner.nextInt();
            switch (choix)
            {
                case 1:
                {
                    choixArticle(monStock);
                    break;
                }
                case 2:
                {
                    choixMagasin(monStock);
                    break;
                }
                case 3:
                    repeat = false;
                    break;
                default:
                    System.out.println("choix invalide");
            }
        }
    }


    public static void choixArticle(Stock monStock) throws IOException, InterruptedException
    {
        Scanner scanner = new Scanner(System.in);

        clearConsole();
        System.out.println("""
                            -----------------------------------------------
                            1- Ajouter un nouvel article
                            2- Modifier article
                            3- Supprimer article
                            4- Retour au menu principal
                            -------------------------------------------------------""");
        int choix = scanner.nextInt();
        switch (choix) {
            case 1:
            {
                ajoutArticle(monStock);
                break;
            }
            case 2:
            {
                modifierArticle(monStock);
                break;
            }
            case 3:
            {
                supprimerArticle(monStock);
                break;
            }
            case 4:
            {
                clearConsole();
                break;
            }
            default:
                System.out.println("choix invalide");
        }
    }


    public static void ajoutArticle(Stock monStock) throws IOException, InterruptedException
    {
        Scanner scanner = new Scanner(System.in);

        clearConsole();
        System.out.println("""
                            -----------------------------------------------
                            Entrer le code de l'article""");
        int code = scanner.nextInt();

        scanner.nextLine();

        System.out.println("""
                            -----------------------------------------------
                            Entrer le code fournisseur de l'article""");
        Integer idFournisseur = scanner.nextInt();
        scanner.nextLine();

        System.out.println("""
                            -----------------------------------------------
                            Entrer le nom de l'article""");
        String nom = scanner.nextLine();

        System.out.println("""
                            -----------------------------------------------
                            Entrer le prix de l'article""");
        Double prix = scanner.nextDouble();

        System.out.println("""
                            -----------------------------------------------
                            Entrer le stock de l'article""");
        Integer qtit_stock  = scanner.nextInt();

        Article articles = monStock.getArticleByCode(code);
        if (articles != null)
        {
            System.out.println("Un article à déjà ce code");
            System.out.println("Appuyez sur Entrée pour continuer...");
            scanner.nextLine();
            return;
        }

        Article article = new Article(code, /*idFournisseur,*/ nom, prix, qtit_stock);

        clearConsole();
        System.out.println("Article créé avec succès !");
        monStock.insertion(article);
        article.affiche();

        System.out.println("\nAppuyez sur Entrée pour continuer...");
        scanner.nextLine();
    }


    public static void modifierArticle(Stock monStock) throws IOException, InterruptedException
    {
        Scanner scanner = new Scanner(System.in);

        clearConsole();
        System.out.println("""
                            -----------------------------------------------
                            Entrer le code de l'article""");
        int code = scanner.nextInt();
        scanner.nextLine();

        Article article = monStock.getArticleByCode(code);
        if (article == null)
        {
            System.out.println("Aucun article avec ce code");
            System.out.println("Appuyez sur Entrée pour continuer...");
            scanner.nextLine();
            return;
        }

        System.out.println("""
                            Que souhaitez-vous modifier
                            -----------------------------------------------
                            1- Le code
                            2- Le code fournisseur
                            3- Le nom
                            4- Le prix
                            5- Le stock
                            6- annuler
                            -------------------------------------------------------""");
        int choix = scanner.nextInt();
        switch (choix) {
            case 1:
            {
                clearConsole();
                System.out.println("""
                                    -----------------------------------------------
                                    Entrer le nouveau code de l'article""");
                int newCode = scanner.nextInt();
                scanner.nextLine();

                if (monStock.getArticleByCode(newCode) != null) {
                    System.out.println("Ce code existe déjà !");
                } else {
                    monStock.supprime(code);
                    article.setCode(newCode);
                    monStock.insertion(article);
                    System.out.println("Code modifié avec succès !");
                }
                break;
            }
            case 2:
            {
                clearConsole();
                System.out.println("""
                                    -----------------------------------------------
                                    Entrer le nouveau code fournisseur de l'article""");
                int newFournisseur = scanner.nextInt();
                article.setCode(newFournisseur);
                break;
            }
            case 3:
            {
                clearConsole();
                System.out.println("""
                                    -----------------------------------------------
                                    Entrer le nouveau nom de l'article""");
                String newNom = scanner.nextLine();
                article.setNom(newNom);
                break;
            }
            case 4:
            {
                clearConsole();
                System.out.println("""
                                    -----------------------------------------------
                                    Entrer le nouveau prix de l'article""");
                double newPrix = scanner.nextDouble();
                article.setPrix(newPrix);
                break;
            }
            case 5:
            {
                clearConsole();
                System.out.println("""
                                    -----------------------------------------------
                                    Entrer le nouveau stock de l'article""");
                int newStock = scanner.nextInt();
                article.setQtit_stock(newStock);
                break;
            }
            case 6:
            {
                clearConsole();
                break;
            }
            default:
                System.out.println("choix invalide !");
        }

        System.out.println("\nArticle après modification :");
        article.affiche();
        System.out.println("Appuyez sur Entrée pour continuer...");
        scanner.nextLine();
    }


    public static void supprimerArticle(Stock monStock) throws IOException, InterruptedException
    {
        Scanner scanner = new Scanner(System.in);

        clearConsole();
        System.out.println("""
                            -----------------------------------------------
                            Entrer le code de l'article""");
        int code = scanner.nextInt();
        scanner.nextLine();

        Article article = monStock.getArticleByCode(code);
        if (article == null)
        {
            System.out.println("Aucun article avec ce code");
            System.out.println("Appuyez sur Entrée pour continuer...");
            scanner.nextLine();
            return;
        }

        clearConsole();
        System.out.printf("""
                Supprimer l'article %d
                -----------------------------------------------
                1 pour oui 0 pour non""", code);
        scanner.nextLine();
        int choix = scanner.nextInt();

        switch (choix)
        {
            case 0:
            {
                clearConsole();
                System.out.println("Suppression annuler");
                break;
            }
            case 1:
            {
                if (!monStock.supprime(code))
                {
                    System.out.println("Problème lors de la suppression");
                    System.out.println("Appuyez sur Entrée pour continuer...");
                    scanner.nextLine();
                    break;
                }
                System.out.println("Suppresion réussie");
                System.out.println("Appuyez sur Entrée pour continuer...");
                scanner.nextLine();
                clearConsole();
                monStock.supprime(code);
                scanner.nextLine();
                break;
            }
            default:
                System.out.println("choix invalide !");

        }




    }

    public static void choixMagasin(Stock monStock) throws IOException, InterruptedException
    {
        Scanner scanner = new Scanner(System.in);

        clearConsole();
        System.out.println("""
                            -----------------------------------------------
                            1- ajouter dans le stock
                            2- retirer du stock
                            3- Visualiser mon stock
                            4- Retour au menu principal
                            -------------------------------------------------------""");
        int choix = scanner.nextInt();
        switch (choix) {
            case 1:
            {
                ajoutStock(monStock);
                break;
            }
            case 2:
            {
                supprimerStock(monStock);
                break;
            }
            case 3:
            {
                visuStock(monStock);
                break;
            }
            case 4:
            {
                clearConsole();
                break;
            }
            default:
                System.out.println("choix invalide");
        }
    }


    public static void ajoutStock(Stock monStock) throws InterruptedException
    {
        //TODO
    }


    public static void supprimerStock(Stock monStock) throws InterruptedException
    {
        //TODO
    }


    public static void visuStock(Stock monStock) throws IOException, InterruptedException
    {
        Scanner scanner = new Scanner(System.in);

        clearConsole();
        monStock.affiche();
        System.out.println("Appuyez sur Entrée pour continuer...");
        scanner.nextLine();
        clearConsole();
    }


    public static void clearConsole() throws IOException, InterruptedException {
        new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
    }
}


