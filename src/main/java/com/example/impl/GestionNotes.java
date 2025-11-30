package impl;
import java.util.ArrayList;
import java.util.List;
import com.example.service.calcul_service_interface;

public class GestionNotes {

    private List<Double> notes = new ArrayList<>();

    public void ajouter(double note) {
        notes.add(note);
    }

    public boolean supprimer(int index) {
        if (index < 0 || index >= notes.size()) return false;
        notes.remove(index);
        return true;
    }

    public boolean modifier(int index, double nouvelleNote) {
        if (index < 0 || index >= notes.size()) return false;
        notes.set(index, nouvelleNote);
        return true;
    }

    public List<Double> lister() {
        return notes;
    }
}