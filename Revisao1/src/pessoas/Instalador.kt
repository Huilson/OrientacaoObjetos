package pessoas

import enumeradores.Habilidade
import enumeradores.Turno
import financeiro.Movimentacao
import java.math.BigDecimal
import java.time.LocalDate

class Instalador (
    nome : String,
    cpf : String,
    idade : Int,
    val salario : BigDecimal,
    val turno : Turno,
    val habilidade : Habilidade
) : Pessoa(
    nome, cpf, idade
)