data class Personagem(
    val id: String? = null,
    var jogadorId: String = "",
    var nomePersonagem: String = "",
    var raca: String = "",
    var caracteristicaRacial : CaracteristicaRacial = CaracteristicaRacial(),
    var classes: Classe = Classe(),
    var atributos: Atributo = Atributo(),
    var proficiencias: List<String> = emptyList(),
    var antecedente: String = "",
    var talentos: List<String> = emptyList()
)

data class CaracteristicaRacial(
    var visaoEscuro : Boolean = false,
    var deslocamento : Double = 9.0,
    var idiomas : List<String> = emptyList(),
    var talento_1 : String = "",
    var talento_2 : String = "",
    var talento_3 : String = "",
)

data class Atributo(
    var forca: Int = 8,
    var destreza: Int = 8,
    var constituicao: Int = 8,
    var inteligencia: Int = 8,
    var sabedoria: Int = 8,
    var carisma: Int = 8,
)

operator fun Atributo.plus(bonus: Atributo): Atributo =
    Atributo(
        forca + bonus.forca,
        destreza + bonus.destreza,
        constituicao + bonus.constituicao,
        inteligencia + bonus.inteligencia,
        sabedoria + bonus.sabedoria,
        carisma + bonus.carisma
    )

data class Classe(
    var artifice: Int = 0,
    var barbaro: Int = 0,
    var bardo: Int = 0,
    var clerigo: Int = 0,
    var druida: Int = 0,
    var guerreiro: Int = 0,
    var monge: Int = 0,
    var paladino: Int = 0,
    var patrulheiro: Int = 0,
    var ladino: Int = 0,
    var feiticeiro: Int = 0,
    var bruxo: Int = 0,
    var mago: Int = 0,
)

operator fun Classe.plus(bonus: Classe): Classe =
    Classe(
        artifice = artifice + bonus.artifice,
        barbaro = barbaro + bonus.barbaro,
        bardo = bardo + bonus.bardo,
        clerigo = clerigo + bonus.clerigo,
        druida = druida + bonus.druida,
        guerreiro = guerreiro + bonus.guerreiro,
        monge = monge + bonus.monge,
        paladino = paladino + bonus.paladino,
        patrulheiro = patrulheiro + bonus.patrulheiro,
        ladino = ladino + bonus.ladino,
        feiticeiro = feiticeiro + bonus.feiticeiro,
        bruxo = bruxo + bonus.bruxo,
        mago = mago + bonus.mago
    )

fun Classe.pontuacoes(): Map<String, Int> = mapOf(
    "Artífice" to artifice,
    "Bárbaro" to barbaro,
    "Bardo" to bardo,
    "Clérigo" to clerigo,
    "Druida" to druida,
    "Guerreiro" to guerreiro,
    "Monge" to monge,
    "Paladino" to paladino,
    "Patrulheiro" to patrulheiro,
    "Ladino" to ladino,
    "Feiticeiro" to feiticeiro,
    "Bruxo" to bruxo,
    "Mago" to mago
)
fun Classe.definirClasses(): List<String> {
    val pontos = pontuacoes()
    val maior = pontos.values.maxOrNull() ?: return emptyList()

    if (maior <= 0) return emptyList()

    return pontos
        .filterValues { it == maior }
        .keys
        .take(2)
}