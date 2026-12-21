val perguntaRaca = mapOf(
    "pergunta" to "Qual a sua raça de origem?",
    "alternativa" to mapOf(
        1 to "Humano",
        2 to "Elfo",
        3 to "Orc",
        4 to "Tiefling",
        5 to "Anão",
        6 to "Draconato"
    )
)

val p3_fazenda = mapOf(
    "pergunta" to "Na adolescência qual era sua ocupação/função na fazenda?",
    "alternativa" to mapOf(
        1 to listOf("Eu cuidava dos animais.",
            Atributo(0,0,0, 0, 3, 2),
            "Adestrar Animais"),
        2 to listOf("Eu ajudava no plantio e na colheita.",
            Atributo(3,0,1, 1, 0, 0),
            "Natureza"),
        3 to listOf("Ficava em casa: cuidando, limpando e cozinhando.",
            Atributo(0,1,0, 1, 2, 1),
            "Utensílios de Cozinha"),
        4 to listOf("Trabalha na segurança da propriedade, afugentando invasores.",
            Atributo(2,0,0, 0, 2, 1),
            "Percepção"),
        5 to listOf("Era quase um comerciante, ajuda na compra e venda.",
            Atributo(0,0,0, 1, 1, 3),
            "Persuasão"),
        6 to listOf("Não fazia nada, passava o tempo com os meus hobbies.",
            Atributo(0,0,0, 1, 1, 3),
            "Persuasão")
    )
)

val p3_balduriano = mapOf(
    "pergunta" to "Na adolescência qual era sua ocupação/função na cidade?",
    "alternativa" to mapOf(
        1 to listOf("Entregava e vendia jornais.",
            Atributo(0,1,0, 0, 0, 2),
            "Persuasão"),
        2 to listOf("Meus parentes tinham um condição razoável, eu ia para a escola.",
            Atributo(0,0,0, 2, 1, 0),
            "História"),
        3 to listOf("Ajudava a atender os clientes na loja/oficina que meus parentes tinham.",
            Atributo(0,1,0, 1, 0, 1),
            "Investigação"),
        4 to listOf("Ficava mendigando esmolas, ou roubando comida aqui e acolá.",
            Atributo(2,0,0, 0, 2, 1),
            "Prestidigitação"),
        5 to listOf("Não fazia nada, passava o tempo com os meus hobbies ou amigos.",
            Atributo(0,0,0, 1, 1, 3),
            "Atuação"),
        6 to listOf("Eu trabalhei nas docas, o lugarzinho sinistro.",
            Atributo(0,0,0, 1, 1, 3),
            "Intuição")
    )
)

val p3_monasterio = mapOf(
    "pergunta" to "Na adolescência qual era sua ocupação/função no monastério?",
    "alternativa" to mapOf(
        1 to listOf("Era um escriba, passava a maior parte do tempo copiando diversos tomos e pergaminhos.",
            Atributo(0,0,0, 2, 1, 0),
            "Suprimentos de Caligrafia"),
        2 to listOf("Cuidava dos enfermos e necessitados.",
            Atributo(0,0,1, 0, 1, 1),
            "Medicina"),
        3 to listOf("Passava a maior parte do tempo meditando e jejuando.",
            Atributo(0,0,1, 0, 2, 0),
            "Intuição"),
        4 to listOf("Revesava entre orações e estudos, tentando entender à vontade dos deuses.",
            Atributo(0,0,1, 1, 1, 0),
            "Religião"),
        5 to listOf("Não fazia nada, passava o tempo com os meus hobbies ou amigos.",
            Atributo(0,0,0, 1, 1, 3),
            "Atuação"),
        6 to listOf("Eu ajudava na guarda do templo.",
            Atributo(0,0,0, 1, 1, 3),
            "Percepção")
    )
)

val p3_nomade = mapOf(
    "pergunta" to "A qual grupo você pertencia?",
    "alternativa" to mapOf(
        1 to listOf("A uma trupe de bardos itinerantes.",
            Atributo(0,1,0, 0, 0, 2),
            "Atuação"),
        2 to listOf("Um circo de artistas do mais variados tipos.",
            Atributo(0,2,0, 0, 0, 1),
            "Acrobacia"),
        3 to listOf("Ciganos nômades que perambulavam pela Costa da Espada.",
            Atributo(0,0,1, 0, 2, 0),
            "História"),
        4 to listOf("Um grupo de caçador de monstros, que buscava serviço de cidade em cidade.",
            Atributo(1,0,1, 1, 0, 0),
            "Arcanismo"),
        5 to listOf("Meliantes e salteadores, fugitivos da justiça.",
            Atributo(1,2,0, 0, 0, 0),
            "Atuação"),
        6 to listOf("Discípulo de um arcanista que vivia a andar por toda Faerûn.",
            Atributo(0,0,0, 2, 1, 0),
            "Arcanismo")
    )
)

val p3_ilha = mapOf(
    "pergunta" to "Qual era o seu papel na Enclave?",
    "alternativa" to mapOf(
        1 to listOf("Os druidas me criaram como um deles.",
            Atributo(0,0,1, 0, 2, 0),
            "Natureza"),
        2 to listOf("Fui criados para caçar os invasores da ilha.",
            Atributo(0,2,0, 0, 1, 0),
            "Sobrevivência"),
        3 to listOf("Assim que tive a chance embarquei no primeiro barco para fora da ilha",
            Atributo(0,1,0, 0, 2, 0),
            "Ferramentas de Navegação"),
        4 to listOf("Vivi como escravo, fazia vários tipos de serviço pesado.",
            Atributo(1,0,1, 1, 0, 0),
            "Atletismo"),
        5 to listOf("Era uma espécie de escriba, ajuda a copiar tomos e pergaminhos.",
            Atributo(1,2,0, 0, 0, 0),
            "Ferramentas de Caligrafia"),
        6 to listOf("Eu sempre vivi sozinho, vez por outra os druidas me traziam comida",
            Atributo(0,0,2, 0, 1, 0),
            "Sobrevivência")
    )
)

val p3_matabosque = mapOf(
    "pergunta" to "Como você sobreviveu todo esse tempo sozinho?",
    "alternativa" to mapOf(
        1 to listOf("Fui criado por um monstro, ele ensinou tudo o que sei.",
            Atributo(2,0,1, 0, 0, 0),
            "Intimidação"),
        2 to listOf("Mesmo pequeno eu tinha condição de me virar, mas viva escondido.",
            Atributo(0,2,0, 1, 0, 0),
            "Furtividade"),
        3 to listOf("Achei ruínas de um templo antigo, aquele local foi meu refúgio por muitos anos.",
            Atributo(0,0,1, 1, 1, 0),
            "História"),
        4 to listOf("Era um pequeno selvagem, vivia como uma besta.",
            Atributo(1,0,2, 0, 0, 0),
            "Sobrevivência"),
        5 to listOf("Fui encontrado nas margens da floresta pelos elfos que me criaram.",
            Atributo(1,1,1, 0, 0, 0),
            "Percepção"),
        6 to listOf("Piratas me encontram, desde então vivo no mar.",
            Atributo(0,1,1, 0, 1, 0),
            "Ferramentas de Navegação")
    )
)

val perguntas_origem = listOf(p3_fazenda, p3_balduriano, p3_monasterio, p3_ilha, p3_nomade, p3_matabosque)