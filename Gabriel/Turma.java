import java.util.List;
import java.util.ArrayList;
public class Turma {

    private List<Aluno> listaAlunos;
    private TurmaDao tDao;

    public Turma(){
        tDao = new TurmaDao();
        listaAlunos = tDao.load();
    }
    public double calcMedia(){
        return 0.0;
    }

    public List getAlunos(){
        return null;
    }
    public int getTotalALunos(){
        int tamanho = this.listaAlunos.size();
        return tamanho;
    }
    public Aluno add(Aluno a){
        return a;
    }
    public void delete(Aluno a){

    }



    
}
