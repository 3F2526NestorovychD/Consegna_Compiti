public class Partita {

    public String squadraCasa, squadraOspite, arbitro;
    public Goal[] goal;

    public Partita(String squadraCasa, String squadraOspite, String arbitro, Goal[] goal) {
        this.squadraCasa = squadraCasa;
        this.squadraOspite = squadraOspite;
        this.arbitro = arbitro;
        this.goal = goal;
    }

    @Override
    public String toString() {
        String result = squadraCasa + "-" + squadraOspite;
        result += ": " + risultato() + " (arbitro: " + arbitro + ")" + "\n";
        for (Goal goal1 : goal) {
            result += " " + goal1.getMarcatore().getNome();
            result += " " + goal1.getMinuto() + "'";
        }
        return result;
    }

    public String vincitrice() {
        String result = null;
        if (resCasa() > resTrasferta()) {
            result = squadraCasa;
        }
        else if (resCasa() < resTrasferta()) {
            result = squadraOspite;
        }
        else {
            result = "pari";
        }
        return result;
    }

    public String risultato() {
        return  (resCasa() + "-" + resTrasferta());
    }

    public int resCasa() {
        int result = 0;
        for (Goal goal1 : goal) {
            if (goal1.getMarcatore().getSquadra().equals(squadraCasa) && (!goal1.getAutogoal())
                    || (goal1.getMarcatore().getSquadra().equals(squadraOspite) && (goal1.getAutogoal())))
                result++;

        }
        return result;
    }

    public int resTrasferta() {
        int result = 0;
        for (Goal goal1 : goal) {
            if (goal1.getMarcatore().getSquadra().equals(squadraOspite) && (!goal1.getAutogoal())
                    || (goal1.getMarcatore().getSquadra().equals(squadraCasa) && (goal1.getAutogoal())))
                result++;
        }
        return result;
    }
}
