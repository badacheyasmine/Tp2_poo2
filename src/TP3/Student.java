package TP3;

import java.util.Objects;

public class Student extends Object{

   private String id;
   private String nom;
   private String email;


  public Student(String id,String nom,String email){
    this.id=id;
    this.nom=nom;
    this.email=email;
  }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
    @Override
    public String toString() {
        return "Student{" +
                "id='" + id + '\'' +
                ", nom='" + nom + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object S1) {
       if(this.id.equals(S1.getClass()))return true;
       else{
           return false;
       }
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
