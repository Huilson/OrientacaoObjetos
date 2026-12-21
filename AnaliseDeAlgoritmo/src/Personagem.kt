class Personagem(
    val id: String? = null,
    var jogadorId: String = "",
    var nomePersonagem: String = "",
    var raca: Raca = Raca.HUMANO,
    var classes: List<String> = emptyList(),
    var atributos: Atributo = Atributo(),
    var proficiencias: List<String> = emptyList(),
    var antecedente: String = "",
    var talentos: List<String> = emptyList()
)

class Atributo(
    var str: Int = 8,
    var dex: Int = 8,
    var con: Int = 8,
    var int: Int = 8,
    var wis: Int = 8,
    var cha: Int = 8,
)

enum class Raca(){
    HUMANO, ELFO, ORC, TIEFLING, ANAO, DRACONATO
}