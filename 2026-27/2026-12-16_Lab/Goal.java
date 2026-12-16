public class Goal
{
    private Calciatore marcatore;
    private int minuto;
    private boolean autogoal;

    public Goal(int minuto, boolean autogoal, Calciatore marcatore)
    {
        this.minuto=minuto;
        this.autogoal=autogoal;
        this.marcatore=marcatore;
    }

    public Calciatore getMarcatore()
    {
        return marcatore;
    }

    public int getMinuto()
    {
        return minuto;
    }

    public boolean getAutogoal()
    {
        return autogoal;
    }

    @Override
    public String toString()
    {
        return "[Goal]: minuto " + minuto + " marcatore " + marcatore + " autogoal " + autogoal;
    }
}
