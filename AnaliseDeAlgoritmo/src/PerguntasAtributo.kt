val p0 = mapOf(
    "pergunta" to "Onde você nasceu?",
    "alternativa" to mapOf(
        1 to listOf("Em uma fazenda, próxima de Baldur's Gate.",
            Atributo(2,0,1, 0, 0, 0),
            "Fazendeiro"),
        2 to listOf("Em Baldur's Gate, na Cidade Baixa.",
            Atributo(0,1,0, 1, 0, 1),
            "Balduriano"),
        3 to listOf("Em um monastério na beira do Rio Chiontar",
            Atributo(0,0,1, 1, 1, 0),
            "Acólito"),
        4 to listOf("Na estrada, sob os cuidados de um povo nômade ou uma trupe",
            Atributo(0,1,0, 0, 1, 1),
            "Viajante"),
        5 to listOf("Em uma ilha, sob os cuidado da Enclave Esmeralda",
            Atributo(0,1,1, 0, 1, 0),
            "Eremita"),
        6 to listOf("Sozinho e abandonado próximo de Mantobosque.",
            Atributo(0,1,1, 0, 1, 0),
            "Órfão")
    )
)

val p1_a = mapOf(
    "pergunta" to "O que você mais gostava de fazer quando era criança?",
    "alternativa" to mapOf(
        1 to listOf("Ler livros, eles me faziam visitar lugares que eu jamais conseguiria chegar.",
            Atributo(0,0,0, 2, 1, 0),
            "Magic Initiate"),
        2 to listOf("Aprontar com meus amigos, nós eramos inseparáveis.",
            Atributo(0,1,0, 1, 0, 1),
            "Lucky"),
        3 to listOf("Eu treinava para me tornar um habilidoso lutador.",
            Atributo(1,1,1, 0, 0, 0),
            "Savage Attacker"),
        4 to listOf("Como se eu gostasse de algo... Minha infância foi difícil, eu lutava por migalhas",
            Atributo(1,1,1, 0, 0, 0),
            "Survivor"),
        5 to listOf("Tive um mestre, passei a infância inteira aprendendo tudo o que ele sabe.",
            Atributo(0,0,0, 2, 1, 0),
            "Skilled"),
        6 to listOf("Servia de espia, era o menor da minha gangue, ninguém desconfia de uma criança.",
            Atributo(0,0,0, 1, 2, 0),
            "Sharp Eye")
    )
)
val p1_b = mapOf(
    "pergunta" to "O que você mais gostava de fazer quando era criança?",
    "alternativa" to mapOf(
        1 to listOf("Não tinha tempo para gostar de algo, tive que aprender a me virar sozinho muito cedo...",
            Atributo(1,0,1, 0, 1, 0),
            "Alert"),
        2 to listOf("Aprendi cedo a tomar conta do negócio da família, me apaixonei pelo que faço.",
            Atributo(0,1,0, 1, 1, 0),
            "Crafter"),
        3 to listOf("Eu gostava de sanar as dores dos aflitos.",
            Atributo(0,0,0, 0, 2, 1),
            "Healer"),
        4 to listOf("Adorava tocar música, e mais ainda quando tinha alguém para ouvir.",
            Atributo(0,1,0, 0, 0, 2),
            "Musician"),
        5 to listOf("Fui vendido como escravo, e aprendi a gostar de trabalhar no pesado.",
            Atributo(2,0,1, 0, 0, 0),
            "Tough"),
        6 to listOf("Eu amava brigar e arrumar confusão, eu era o verdadeiro terror da vizinhança.",
            Atributo(2,0,1, 0, 0, 0),
            "Tavern Brawler")
    )
)

val p2_a = mapOf(
    "pergunta" to "Durante algum momento na sua vida você teve serviu alguma ordem (mesmo que temporariamente), escolha uma:",
    "alternativa" to mapOf(
        1 to listOf("O Enclave Esmeralda.",
            Atributo(0,0,0, 0, 1, 0),
            "Emerald Enclave Fledgling"),
        2 to listOf("Os Zhentarim, Rede Negra.",
            Atributo(0,1,0, 0, 0, 0),
            "Zhentarim Ruffian"),
        3 to listOf("Os Harpistas.",
            Atributo(0,0,0, 0, 0, 1),
            "Harper Agent"),
        4 to listOf("A Ordem da Manopla.",
            Atributo(1,0,0, 0, 0, 0),
            "Tyro of the Gauntlet"),
        5 to listOf("A Aliança dos Lordes.",
            Atributo(0,0,1, 0, 0, 0),
            "Lords' Alliance Agent"),
        6 to listOf("Nunca tive contanto com qualquer uma dessas ordens.",
            Atributo(0,0,0, 1, 0, 0),
            "Purple Dragon Rook")
    )
)
val p2_b = mapOf(
    "pergunta" to "Se você serve a algum deus, escolha um:",
    "alternativa" to mapOf(
        1 to listOf("Mystra, deusa da magia.",
            Atributo(0,0,0, 1, 0, 0),
            "Spell Sniper"),
        2 to listOf("Selûne, deusa da lua e dos viajantes.",
            Atributo(0,0,1, 0, 0, 0),
            "Durable"),
        3 to listOf("Silvanus, deus da natureza.",
            Atributo(0,0,0, 0, 1, 0),
            "Fey Touched"),
        4 to listOf("Helm, deus da justiça e da lei.",
            Atributo(1,0,0, 0, 0, 0),
            "Heavy Armor Master"),
        5 to listOf("Talos, deus da destruição.",
            Atributo(1,0,0, 0, 0, 0),
            "Great Weapon Master"),
        6 to listOf("Não acredito, e muito menos sirvo, a um deus.",
            Atributo(0,1,0, 0, 0, 0),
            "Spell Resistant")
    )
)

val p3_a = mapOf(
    "pergunta" to "Escolha um animal:",
    "alternativa" to mapOf(
        1 to listOf("Touro.",
            Atributo(2,0,1, 0, 0, 0),
            "Atletismo"),
        2 to listOf("Gato.",
            Atributo(0,2,0, 0, 1, 0),
            "Furtividade"),
        3 to listOf("Urso.",
            Atributo(1,0,2, 0, 0, 0),
            "Intimidação"),
        4 to listOf("Raposa.",
            Atributo(0,0,0, 2, 0, 1),
            "Enganação"),
        5 to listOf("Coruja.",
            Atributo(0,1,0, 0, 2, 0),
            "Percepção"),
        6 to listOf("Águia.",
            Atributo(0,0,1, 0, 0, 2),
            "Intuição")
    )
)
val p3_b = mapOf(
    "pergunta" to "Escolha um monstro:",
    "alternativa" to mapOf(
        1 to listOf("Beholder.",
            Atributo(0,0,1, 1, 0, 1),
            "Percepção"),
        2 to listOf("Bruxa do Mar.",
            Atributo(1,0,1, 0, 0, 1),
            "Arcanismo"),
        3 to listOf("Unicórnio.",
            Atributo(1,0,0, 0, 1, 1),
            "Atletismo"),
        4 to listOf("Esfinge.",
            Atributo(1,0,0, 1, 1, 0),
            "História"),
        5 to listOf("Urso-Coruja.",
            Atributo(1,1,1, 0, 0, 0),
            "Percepção"),
        6 to listOf("Dragão.",
            Atributo(1,0,1, 0, 0, 1),
            "Intimidação")
    )
)
val p3_c = mapOf(
    "pergunta" to "Escolha uma criatura elemental:",
    "alternativa" to mapOf(
        1 to listOf("Abominação da Água.",
            Atributo(1,1,1, 0, 0, 0),
            "Atletismo"),
        2 to listOf("Salamandra.",
            Atributo(2,0,1, 0, 0, 0),
            "Acrobacia"),
        3 to listOf("Gárgula.",
            Atributo(1,0,2, 0, 0, 0),
            "Furtividade"),
        4 to listOf("Gênio.",
            Atributo(1,0,1, 0, 0, 1),
            "Arcanismo"),
        5 to listOf("Mephit de Lama.",
            Atributo(0,1,1, 0, 1, 0),
            "Furtividade"),
        6 to listOf("Sereia.",
            Atributo(0,1,0, 0, 1, 1),
            "Percepção")
    )
)

val p4_a = mapOf(
    "pergunta" to "Escolha um elemento:",
    "alternativa" to mapOf(
        1 to listOf("Água.",
            Atributo(0,2,1, 0, 0, 0)),
        2 to listOf("Ar.",
            Atributo(0,2,0, 1, 0, 0)),
        3 to listOf("Gelo.",
            Atributo(0,0,2, 0, 1, 0)),
        4 to listOf("Fogo.",
            Atributo(0,0,0, 1, 1, 1)),
        5 to listOf("Trovão.",
            Atributo(2,0,0, 0, 0, 1)),
        6 to listOf("Veneno.",
            Atributo(0,0,1, 1, 0, 1))
    )
)
val p4_b = mapOf(
    "pergunta" to "Qual seu herói favorito?",
    "alternativa" to mapOf(
        1 to listOf("Drizzt Do'Urden.",
            Atributo(0,2,0, 0, 1, 0)),
        2 to listOf("Elminster Aumar.",
            Atributo(0,0,1, 2, 0, 0)),
        3 to listOf("Volo.",
            Atributo(0,0,0, 1, 0, 2)),
        4 to listOf("Minsc.",
            Atributo(2,0,0, 0, 1, 0)),
        5 to listOf("Jaheira.",
            Atributo(0,1,0, 0, 2, 0)),
        6 to listOf("Shadowheart.",
            Atributo(0,0,2, 0, 1, 0))
    )
)
val p4_c = mapOf(
    "pergunta" to "Escolha um artefato mágico:",
    "alternativa" to mapOf(
        1 to listOf("Um escudo que projeta um domo protetivo de energia.",
            Atributo(1,0,2, 0, 0, 0)),
        2 to listOf("Um chapéu de mago que pode conjurar qualquer coisa.",
            Atributo(0,0,0, 2, 1, 0)),
        3 to listOf("Um tacape capaz de abalar as entranhas da terra.",
            Atributo(2,0,1, 0, 0, 0)),
        4 to listOf("Um arco dourado que produz flechas de energia.",
            Atributo(0,2,0, 0, 0, 1)),
        5 to listOf("Um manto que o torna invisível quando você põe o capuz.",
            Atributo(0,2,0, 1, 0, 0)),
        6 to listOf("Um bastão mágico que muda de tamanho a sua vontade.",
            Atributo(1,2,0, 0, 0, 0))
    )
)

val perguntas = listOf(p0, p1_a, p1_b, p2_a, p2_b, p3_a, p3_b, p3_c, p4_a, p4_b, p4_c)