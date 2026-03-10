package TP3;
import java.util.Objects;

public class Course extends Object{
    private String code;
    private String titre;
    private int credit;

    public Course(String code, String titre, int credit){
        this.code=code;
        this.titre=titre;
        this.credit=credit;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public int getCredit() {
        return credit;
    }

    public void setCredit(int credit) {
        this.credit = credit;
    }
    @Override
    public String toString() {
        return "Course{" +
                "code='" + code + '\'' +
                ", titre='" + titre + '\'' +
                ", credits=" + credit +
                '}';
    }
    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
}
