public class Artist {
    private long ID;
    private String name;
    private double age;
    private String talent;
    public Artist() {
    }
    public Artist(long iD) {
        ID = iD;
    }
    public Artist(long iD, String name) {
        ID = iD;
        this.name = name;
    }
    public Artist(long iD, String name, double age) {
        ID = iD;
        this.name = name;
        this.age = age;
    }
    public Artist(long iD, String name, double age, String talent) {
        ID = iD;
        this.name = name;
        this.age = age;
        this.talent = talent;
    }
    public long getID() {
        return ID;
    }
    public void setID(long iD) {
        ID = iD;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getAge() {
        return age;
    }
    public void setAge(double age) {
        this.age = age;
    }
    public String getTalent() {
        return talent;
    }
    public void setTalent(String talent) {
        this.talent = talent;
    }
    public void printArtistInfo(){
        System.out.println("ID: "+ID+"\n"+
                            "Name: "+name+"\n"+
                            "Age: "+age+"\n"+
                            "Talent: "+talent+"\n"
                            );
    }
}
