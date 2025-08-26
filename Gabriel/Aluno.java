public class Aluno {
    private String Nome ;
    private String Matricula;

    public Aluno(){}
    public Aluno(String Nome, String Matricula){
        this.Nome = Nome;
        this.Matricula = Matricula;
    }
    public String getNome(){
            return Nome;
        }
    public String getMatricula(){
            return Matricula;
        }
}
