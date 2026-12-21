package pessoas

import financeiro.Movimentacao
import java.math.BigDecimal
import java.time.LocalDate

open class Pessoa (
    val nome: String,
    val cpf: String,
    val idade: Int
)//Criação da classe-mãe via Construtor
