
void main() {

    Filme filme = new Filme();
    //IO.println(filme.getNome());
    //filme.setNome("A lagoa Azul");
   // IO.println(filme.getNome());
    filme.setDuracao(200);
    IO.println(filme.getDuracao());

    filme.setDt_estreia(LocalDate.of(2026, 8, 12));
}
