public class LivroDeNotas{
  private String disciplina;

  //isso é um construtor
  //não existe a expressão "método construtor"
  public LivroDeNotas(String disciplina){
    this.setDisciplina(disciplina);
  }


  public void setDisciplina(String disciplina){
    if(disciplina.length() >= 3)
      this.disciplina = disciplina;
  }

  public String getDisciplina(){
    return disciplina;
  }

  public void exibirMensagem(){
    System.out.println(
      "Bem vindo ao livro de " + disciplina
    );
  }


}
