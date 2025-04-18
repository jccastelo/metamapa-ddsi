package domain;

import lombok.Getter;

@Getter
public class Categoria {
  private String nombreCategoria;

  public Categoria(String nombreCategoria) {
    this.nombreCategoria = nombreCategoria;
  }



//Para un print
  @Override
  public String toString() {
    return nombreCategoria;
  }
}
