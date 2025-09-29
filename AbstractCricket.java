public abstract class AbstractCricket implements ICricket {

    protected String batsmanName;
    protected String stadiumName;
    protected int runsScored;

    //The Constructor 
    public AbstractCricket(String batsmanName, String stadiumName, int runsScored) {

        this.batsmanName = batsmanName;
        this.stadiumName = stadiumName;
        this.runsScored = runsScored;

    }

    //Implementing the interface methods 
    @Override
    public String getBatsman() {
        return batsmanName;
    }

    @Override
    public String getStadium() {
        return stadiumName;
    }

    @Override
    public int getRunsScored() {
        return runsScored;
    }

    //Abstracting method for the report 
    public abstract void printReport();

}
