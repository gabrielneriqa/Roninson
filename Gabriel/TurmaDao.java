import java.util.ArrayList;
import java.util.List;

public class TurmaDao {
    public List<Aluno> load(){
        List<Aluno> listaDao = new ArrayList<Aluno>();
        listaDao.add(new Aluno("Gabriel","1"));
        listaDao.add(new Aluno("João","2"));
        listaDao.add(new Aluno("Kleber","3"));
        listaDao.add(new Aluno("Zé","4"));
        listaDao.add(new Aluno("Fabio","5"));
        listaDao.add(new Aluno("Fatima","¨6"));
        return listaDao;
    }
    public void save(){

    }
    public void update(){

    }
    public void delete(){

    }
}
