public class Fournisseur {

    public Integer id;
    public String raisonSocial;
    public String adresse;
    public String matriculeFiscale;
    public Double capital;
    public String groupe;

    public Fournisseur()
    {
        id=0;
        raisonSocial="";
        adresse="";
        matriculeFiscale="";
        capital =0.0;
        groupe="";
    }

    public Fournisseur(Integer id, String raisonSocial, String adresse,  String matriculeFiscale, Double capital, String groupe)
    {
        if (id <= 0) {
            throw new IllegalArgumentException("Erreur : l'idFournisseur doit être supérieur à 0 !");
        }
        if (capital < 1000) {
            throw new IllegalArgumentException("Erreur : le capital doit être d'au moins 1000 !");
        }

        this.id = id;
        this.raisonSocial = raisonSocial;
        this.adresse = adresse;
        this.matriculeFiscale = matriculeFiscale;
        this.capital = capital;
        this.groupe = groupe;
    }

    public Fournisseur(Fournisseur autre)
    {
        this.id = autre.id;
        this.raisonSocial = autre.raisonSocial;
        this.adresse = autre.adresse;
        this.matriculeFiscale = autre.matriculeFiscale;
        this.capital = autre.capital;
        this.groupe = autre.groupe;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getRaisonSocial() { return raisonSocial; }
    public void setRaisonSocial(String raisonSocial) { this.raisonSocial = raisonSocial; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public String getMatriculeFiscale() { return matriculeFiscale; }
    public void setMatriculeFiscale(String matriculeFiscale) { this.matriculeFiscale = matriculeFiscale; }

    public Double getCapital() { return capital; }
    public void setCapital(Double capital) { this.capital = capital; }

    public String getGroupe() { return groupe; }
    public void setGroupe(String groupe) { this.groupe = groupe; }

    public Double getCaenEuro() { return capital; }

    public String ToString()
    {
        return "Fournisseur [idFournisseur=" + id + ", raisonSocial=" + raisonSocial +
                ", adresse=" + adresse +  ", matriculeFiscale=" + matriculeFiscale +
                ", capital=" + capital + ", groupe=" + groupe + "]";
    }

    public Fournisseur fusion(Fournisseur autre)
    {
        if(this.matriculeFiscale.equals(autre.matriculeFiscale))
        {
            if(this.groupe.equals(autre.groupe))
            {
                return new Fournisseur(
                        this.id * 10000 + autre.id,
                        this.groupe,
                        this.adresse,
                        this.matriculeFiscale,
                        this.getCapital() + autre.getCapital(),
                        this.groupe
                );
            }
            else
                throw new IllegalArgumentException("Erreur : Les deux fournisseurs n'ont pas le même groupe !");
        }
        else
            throw new IllegalArgumentException("Erreur : Les deux fournisseurs n'ont pas le même matricule !");
    }

}

class FournisseurEtranger extends Fournisseur{

    public String pays;
    public String devise;
    public Double change;

    public FournisseurEtranger(Integer id, String raisonSocial, String adresse,  String matriculeFiscale, Double capital, String groupe, String pays, String devise, Double change)
    {
        super(id, raisonSocial, adresse, matriculeFiscale, capital, groupe);
        this.pays = pays;
        this.devise = devise;
        this.change = change;
    }

    public String getPays() { return pays; }
    public void setPays(String pays) { this.pays = pays; }

    public String getDevise() { return devise; }
    public void setDevise(String devise) { this.devise = devise; }

    public Double getChange() { return change; }
    public void setChange(Double change) { this.change = change; }

    @Override
    public String toString() {
        return "Fournisseur [idFournisseur=" + id + ", raisonSocial=" + raisonSocial +
                ", adresse=" + adresse +  ", matriculeFiscale=" + matriculeFiscale +
                ", capital=" + capital + ", groupe=" + groupe +
                ", pays=" + pays + ", devise=" + devise + ", change=" + change + "]";
    }

    @Override
    public Double getCaenEuro() { return this.capital * this.change; }
}
