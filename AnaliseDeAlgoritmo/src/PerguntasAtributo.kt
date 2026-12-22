//LOCAL DE ORIGEM
val p0 = mapOf(
    "pergunta" to "Onde você nasceu?",
    "alternativa" to mapOf(
        1 to listOf("Em uma fazenda, próxima de Baldur's Gate.",
            Atributo(2,0,1, 0, 0, 0),
            "Fazendeiro",
            Classe(1,-1,0,-1,0,1,-1,-1,1,0,0,0,-1)),
        2 to listOf("Em Baldur's Gate, na Cidade Baixa.",
            Atributo(0,1,0, 1, 0, 1),
            "Balduriano",
            Classe(1,0,1,0,-1,1,-1,1,-1,1,1,0,1)),
        3 to listOf("Em um monastério na beira do Rio Chiontar",
            Atributo(0,0,1, 1, 1, 0),
            "Acólito",
            Classe(0,-1,-1,1,-1,0,1,1,-1,-1,-1,-1,0)),
        4 to listOf("Na estrada, sob os cuidados de um povo nômade ou uma trupe",
            Atributo(0,1,0, 0, 1, 1),
            "Viajante",
            Classe(-1,-1,1,-1,-1,0,-1,-1,1,1,0,0,-1)),
        5 to listOf("Em uma ilha, sob os cuidado da Enclave Esmeralda",
            Atributo(0,1,1, 0, 1, 0),
            "Eremita",
            Classe(-1,1,0,0,1,0,-1,0,1,0,0,0,-1)),
        6 to listOf("Fui abandonado próximo de Mantobosque.",
            Atributo(0,1,1, 0, 1, 0),
            "Órfão",
            Classe(-1,1,-1,-1,1,0,0,-1,0,1,1,1,-1))
    )
)

//INFÂNCIA
val p1_a = mapOf(
    "pergunta" to "O que você mais gostava de fazer quando era criança?",
    "alternativa" to mapOf(
        1 to listOf("Ler livros, eles me faziam visitar lugares que eu jamais conseguiria chegar.",
            "Magic Initiate",
            Classe(1,-1,0,1,1,-1,0,0,0,0,0,0,1)),
        2 to listOf("Aprontar com meus amigos, nós eramos inseparáveis.",
            "Lucky",
            Classe(0,1,1,-1,0,0,0,-1,0,1,0,0,0)),
        3 to listOf("Eu treinava para me tornar um habilidoso lutador.",
            "Savage Attacker",
            Classe(-1,1,-1,0,0,1,1,1,1,0,-1,-1,-1)),
        4 to listOf("Como se eu gostasse de algo... Minha infância foi difícil, eu lutava por migalhas",
            "Survivor",
            Classe(0,1,-1,-1,0,0,-1,-1,0,1,0,1,0)),
        5 to listOf("Tive um mestre, passei a infância inteira aprendendo tudo o que ele sabe.",
            "Skilled",
            Classe(1,-1,0,0,0,1,0,0,1,1,0,-1,1)),
        6 to listOf("Servia de espia, era o menor da minha gangue, ninguém desconfia de uma criança.",
            "Sharp Eye",
            Classe(-1,0,1,-1,-1,0,-1,-1,0,1,-1,0,-1))
    )
)
val p1_b = mapOf(
    "pergunta" to "O que você mais gostava de fazer quando era criança?",
    "alternativa" to mapOf(
        1 to listOf("Não tinha tempo para gostar de algo, tive que aprender a me virar sozinho muito cedo...",
            "Alert",
            Classe(0,1,0,-1,-1,0,-1,-1,1,1,0,1,0)),
        2 to listOf("Aprendi cedo a tomar conta do negócio da família, me apaixonei pelo que faço.",
            "Crafter"),
        3 to listOf("Eu gostava de sanar as dores dos aflitos.",
            "Healer",
            Classe(0,-1,1,1,1,-1,1,1,0,-1,0,-1,0)),
        4 to listOf("Adorava tocar música, e mais ainda quando tinha alguém para ouvir.",
            "Musician",
            Classe(0,-1,2,-1,0,-1,-1,-1,0,-1,-1,-1,0)),
        5 to listOf("Fui vendido como escravo, e aprendi a gostar de trabalhar no pesado.",
            "Tough",
            Classe(-1,2,-1,-1,0,0,-1,-1,-1,1,0,0,-1)),
        6 to listOf("Eu amava brigar e arrumar confusão, eu era o verdadeiro terror da vizinhança.",
            "Tavern Brawler",
            Classe(-1,2,0,-1,-1,1,1,0,0,1,-1,-1,-1))
    )
)

//ORDENS
val p2_a = mapOf(
    "pergunta" to "Durante algum momento na sua vida você teve serviu alguma ordem (mesmo que temporariamente), escolha uma:",
    "alternativa" to mapOf(
        1 to listOf("O Enclave Esmeralda.",
            "Emerald Enclave Fledgling",
            Classe(-1,0,-1,-1,3,0,-1,-1,2,-1,0,0,-1)),
        2 to listOf("Os Zhentarim, Rede Negra.",
            "Zhentarim Ruffian",
            Classe(0,-1,2,-1,-1,0,-1,-1,-1,3,1,1,-1)),
        3 to listOf("Os Harpistas.",
            "Harper Agent",
            Classe(2,-1,2,0,0,2,-1,0,0,1,0,-1,0)),
        4 to listOf("A Ordem da Manopla.",
            "Tyro of the Gauntlet",
            Classe(0,-1,-1,3,-1,1,2,3,-1,-1,-1,-1,-1)),
        5 to listOf("A Aliança dos Lordes.",
            "Lords' Alliance Agent",
            Classe(1,-1,1,0,-1,1,-1,0,-1,1,1,-1,1)),
        6 to listOf("Nunca tive contanto com qualquer uma dessas ordens.",
            "Purple Dragon Rook",
            Classe(1,1,-2,-2,0,1,-2,-2,-2,0,3,2,0))
    )
)
val p2_b = mapOf(
    "pergunta" to "Em um breve momento da sua vida foi pertenceu ou serviu como mercenário para alguma ordem, qual?",
    "alternativa" to mapOf(
        1 to listOf("Sou um renegado do Culto do Dragão.",
            "Cult of the Dragon Initiate",
            Classe(-1,1,-1,2,-1,2,-1,2,-1,2,2,2,-1)),
        2 to listOf("Servi em uma ordem (monastério) situadas aos arredores de Baldur's Gate.",
            "Spellfire Spark",
            Classe(0,-1,-1,3,0,1,3,3,0,-1,0,-1,0)),
        3 to listOf("Meu mestre foi uma besta/monstro ou erudito recluso de um local remoto da Costa da Espada.",
            Atributo(0,0,0, 0, 1, 0),
            "Familiar Friend",
            Classe(-2,2,-1,-2,0,1,-1,-1,1,0,2,3,-2)),
        4 to listOf("Pertencia a uma ordem caçadora de monstros sediada em Elturel.",
            "Vampire Hunter",
            Classe(2,2,-1,-1,-1,2,-1,1,2,1,1,1,1)),
        5 to listOf("Fiz parte de uma banda/circo ou grupo de viajantes que viaja pela Costa da Espada.",
            "Arcane Artist",
            Classe(0,0,3,-2,-2,0,1,-2,1,2,1,0,-2)),
        6 to listOf("Estudei sob a tutela de um grupo de magos ligados a Candlekeep.",
            "Arcane Overload",
            Classe(2,-2,0,0,0,0,-2,-1,-1,-1,-1,-1,3))
    )
)

//SIGNO
val p3_a = mapOf(
    "pergunta" to "Escolha um animal:",
    "alternativa" to mapOf(
        1 to listOf("Touro.",
            Atributo(2,0,1, 0, 0, 0),
            "Atletismo",
            Classe(-1,2,-1,-1,0,2,0,2,1,-1,-1,-1,-1)),
        2 to listOf("Gato.",
            Atributo(0,2,0, 0, 1, 0),
            "Furtividade",
            Classe(-1,0,1,-1,0,0,1,-1,2,2,0,0,-1)),
        3 to listOf("Urso.",
            Atributo(1,0,2, 0, 0, 0),
            "Intimidação",
            Classe(0,2,-1,-1,2,2,-1,1,2,-1,0,-1,-1)),
        4 to listOf("Raposa.",
            Atributo(0,0,0, 2, 0, 1),
            "Enganação",
            Classe(2,-1,2,-1,0,-1,-1,-1,-1,1,1,1,2)),
        5 to listOf("Coruja.",
            Atributo(0,1,0, 0, 2, 0),
            "Percepção",
            Classe(0,-1,0,2,2,-1,1,1,2,-1,1,1,1)),
        6 to listOf("Águia.",
            Atributo(0,0,1, 0, 0, 2),
            "Intuição",
            Classe(-1,-1,2,0,-1,-1,-1,2,1,0,2,2,0))
    )
)
val p3_b = mapOf(
    "pergunta" to "Escolha um monstro:",
    "alternativa" to mapOf(
        1 to listOf("Beholder.",
            Atributo(0,0,1, 1, 0, 1),
            "Percepção",
            Classe(1,0,-1,-1,-1,0,-1,-1,-1,0,2,2,2)),
        2 to listOf("Bruxa do Mar.",
            Atributo(1,0,1, 0, 0, 1),
            "Arcanismo",
            Classe(0,0,-1,-1,2,-1,-1,-1,1,1,2,2,1)),
        3 to listOf("Unicórnio.",
            Atributo(1,0,0, 0, 1, 1),
            "Atletismo",
            Classe(1,-1,2,2,1,1,2,2,1,-1,-1,-1,0)),
        4 to listOf("Esfinge.",
            Atributo(1,0,0, 1, 1, 0),
            "História",
            Classe(1,1,2,-1,-1,2,-1,-1,1,1,1,-1,0)),
        5 to listOf("Urso-Coruja.",
            Atributo(1,1,1, 0, 0, 0),
            "Percepção",
            Classe(-1,2,-1,-1,1,2,1,1,2,-1,-1,-1,-1)),
        6 to listOf("Dragão.",
            Atributo(1,0,1, 0, 0, 1),
            "Intimidação",
            Classe(-1,1,0,-1,-1,1,2,2,0,-1,2,-1,0))
    )
)
val p3_c = mapOf(
    "pergunta" to "Escolha uma criatura elemental:",
    "alternativa" to mapOf(
        1 to listOf("Abominação da Água.",
            Atributo(1,1,1, 0, 0, 0),
            "Atletismo",
            Classe(0,0,-1,-1,2,0,0,-1,1,-1,2,2,2)),
        2 to listOf("Salamandra.",
            Atributo(2,0,1, 0, 0, 0),
            "Acrobacia",
            Classe(1,2,-1,-1,-1,2,1,0,0,0,1,1,1)),
        3 to listOf("Gárgula.",
            Atributo(1,0,2, 0, 0, 0),
            "Furtividade",
            Classe(2,1,-1,1,-1,1,0,-1,-1,1,0,2,0)),
        4 to listOf("Gênio.",
            Atributo(1,0,1, 0, 0, 1),
            "Arcanismo",
            Classe(0,-1,1,1,1,-1,2,-1,-1,-1,1,-1,2)),
        5 to listOf("Mephit de Lama.",
            Atributo(0,1,1, 0, 1, 0),
            "Furtividade",
            Classe(1,-1,-1,-1,2,-1,-1,-1,0,2,1,1,-1)),
        6 to listOf("Sereia.",
            Atributo(0,1,0, 0, 1, 1),
            "Percepção",
            Classe(-1,-1,2,1,1,-1,0,0,1,1,1,1,-1))
    )
)

//AFINIDADE
val p4_a = mapOf(
    "pergunta" to "Escolha um elemento:",
    "alternativa" to mapOf(
        1 to listOf("Água.",
            Atributo(0,2,1, 0, 0, 0),
            Classe(0,-1,0,2,2,-1,2,0,1,-1,-1,-1,0)),
        2 to listOf("Ar.",
            Atributo(0,2,0, 1, 0, 0),
            Classe(2,1,1,-1,0,0,0,-1,2,1,-1,-1,2)),
        3 to listOf("Gelo.",
            Atributo(0,0,2, 0, 1, 0),
            Classe(-1,2,-1,-1,1,0,-1,-1,1,-1,1,-1,1)),
        4 to listOf("Fogo.",
            Atributo(0,0,0, 1, 1, 1),
            Classe(1,1,1,-1,-1,1,1,1,1,0,2,2,2)),
        5 to listOf("Trovão.",
            Atributo(2,0,0, 0, 0, 1),
            Classe(1,2,2,-1,0,1,1,2,-1,-1,0,1,-1)),
        6 to listOf("Veneno.",
            Atributo(0,0,1, 1, 0, 1),
            Classe(-1,0,1,-1,2,0,-1,-1,2,2,1,1,-1))
    )
)
val p4_b = mapOf(
    "pergunta" to "Qual seu herói favorito?",
    "alternativa" to mapOf(
        1 to listOf("Drizzt Do'Urden.",
            Atributo(0,2,0, 0, 1, 0),
            Classe(-1,0,-1,-1,1,0,-1,-1,2,2,1,0,-1)),
        2 to listOf("Elminster Aumar.",
            Atributo(0,0,1, 2, 0, 0),
            Classe(1,-1,1,1,1,0,-1,-1,-1,0,2,1,2)),
        3 to listOf("Volo.",
            Atributo(0,0,0, 1, 0, 2),
            Classe(1,-1,2,-1,-1,-1,-1,-1,-1,2,2,1,1)),
        4 to listOf("Minsc.",
            Atributo(2,0,0, 0, 1, 0),
            Classe(-1,2,-1,0,0,2,2,2,2,-1,-1,-1,-1)),
        5 to listOf("Jaheira.",
            Atributo(0,1,0, 0, 2, 0),
            Classe(2,-1,1,0,2,1,1,0,1,1,1,1,-1)),
        6 to listOf("Shadowheart.",
            Atributo(0,0,2, 0, 1, 0),
            Classe(-1,-1,-1,2,-1,0,0,2,-1,2,2,2,-1))
    )
)
val p4_c = mapOf(
    "pergunta" to "Escolha um artefato mágico:",
    "alternativa" to mapOf(
        1 to listOf("Um escudo que projeta um domo protetivo de energia.",
            Atributo(1,0,2, 0, 0, 0),
            Classe(-1,0,-1,0,-1,2,-1,2,0,-1,-1,-1,-1)),
        2 to listOf("Um chapéu de mago que pode conjurar qualquer coisa.",
            Atributo(0,0,0, 2, 1, 0),
            Classe(1,-1,0,-1,-1,-1,-1,-1,-1,0,2,1,2)),
        3 to listOf("Um tacape capaz de abalar as entranhas da terra.",
            Atributo(2,0,1, 0, 0, 0),
            Classe(-1,2,-1,-1,1,2,0,2,0,-1,-1,-1,-1)),
        4 to listOf("Um arco dourado que produz flechas de energia.",
            Atributo(0,2,0, 0, 0, 1),
            Classe(0,-1,0,-1,1,1,0,-1,2,0,-1,-1,-1)),
        5 to listOf("Um manto que o torna invisível quando você põe o capuz.",
            Atributo(0,2,0, 1, 0, 0),
            Classe(2,-1,2,-1,1,0,1,-1,1,2,0,0,-1)),
        6 to listOf("Um bastão mágico que muda de tamanho a sua vontade.",
            Atributo(1,2,0, 0, 0, 0),
            Classe(2,0,1,-1,1,1,2,-1,1,1,0,-1,0))
    )
)

//ASPIRAÇÕES
val p5_a = mapOf(
    "pergunta" to "Durante uma viagem, seu grupo foi emboscado. Qual foi sua primeira reação?",
    "alternativa" to mapOf(
        1 to listOf("Protegi os mais vulneráveis.",
            Atributo(2,0,2,0,0,1),
            Classe(0,1,-1,2,0,2,1,2,0,-1,-1,-1,-1)),
        2 to listOf("Parti para cima dos agressores.",
            Atributo(2,1,2,0,0,0),
            Classe(-1,2,-1,-1,0,2,1,1,0,0,1,0,-1)),
        3 to listOf("Procurei uma posição vantajosa para contra-atacar.",
            Atributo(0,2,0,2,1,0),
            Classe(1,0,0,0,0,1,1,0,2,2,0,0,1)),
        4 to listOf("Tentei negociar com os agressores.",
            Atributo(0,1,0,0,1,3),
            Classe(0,-1,2,1,0,-1,0,1,-1,1,1,1,0)),
        5 to listOf("Busquei uma forma de escapar sem ser visto.",
            Atributo(0,3,0,1,1,0),
            Classe(0,-1,0,-1,1,-1,1,-1,2,2,0,1,0)),
        6 to listOf("Usei magia para tentar reverter a situação.",
            Atributo(0,0,1,2,1,1),
            Classe(1,-1,1,0,1,-1,-1,-1,-1,0,2,2,2))
    )
)
val p5_b = mapOf(
    "pergunta" to "Quando tinha tempo livre, a que você se dedicava?",
    "alternativa" to mapOf(
        1 to listOf("Treinava com armas e aperfeiçoava minhas técnicas de combate.",
            Atributo(2,2,1,0,0,0),
            Classe(0,2,-1,-1,-1,2,1,2,1,1,-1,-1,-1)),
        2 to listOf("Estudava livros e conhecimentos antigos.",
            Atributo(0,0,0,3,2,0),
            Classe(2,-1,1,1,0,-1,0,-1,-1,0,0,1,2)),
        3 to listOf("Explorava a natureza e observava as criaturas selvagens.",
            Atributo(1,1,0,1,2,0),
            Classe(0,1,-1,0,2,0,1,0,2,1,0,0,-1)),
        4 to listOf("Praticava música, teatro ou outras formas de arte.",
            Atributo(0,1,0,1,0,3),
            Classe(0,-1,2,0,0,-1,0,0,-1,1,1,0,0)),
        5 to listOf("Criava e consertava objetos e ferramentas.",
            Atributo(1,2,0,2,0,0),
            Classe(2,0,0,0,0,1,0,0,0,1,0,0,1)),
        6 to listOf("Meditava ou dedicava meu tempo à prática da fé.",
            Atributo(0,0,2,1,2,0),
            Classe(-1,-1,0,2,1,0,2,2,0,-1,0,1,0))
    )
)
val p5_c = mapOf(
    "pergunta" to "O que fez você abandonar sua antiga vida e se tornar um aventureiro?",
    "alternativa" to mapOf(
        1 to listOf("A busca por conhecimentos e segredos esquecidos.",
            Atributo(0,0,1,2,2,0),
            Classe(1,-1,1,0,1,-1,1,-1,0,0,0,1,2)),
        2 to listOf("A necessidade de sobreviver e encontrar melhores condições de vida.",
            Atributo(0,2,2,0,0,1),
            Classe(0,2,0,0,1,1,0,-1,2,2,0,1,-1)),
        3 to listOf("Uma promessa que fiz a alguém importante para mim.",
            Atributo(1,1,1,0,1,1),
            Classe(0,0,1,1,0,1,1,2,0,0,0,1,0)),
        4 to listOf("O desejo de conquistar riqueza, poder e reconhecimento.",
            Atributo(2,1,0,0,0,2),
            Classe(1,0,2,-1,-1,1,-1,-1,0,2,1,1,0)),
        5 to listOf("A vontade de proteger aqueles que não conseguem se defender.",
            Atributo(2,0,1,0,2,0),
            Classe(0,1,0,2,1,2,1,2,1,-1,0,-1,0)),
        6 to listOf("A busca por respostas sobre meu próprio passado.",
            Atributo(0,0,0,2,2,1),
            Classe(0,0,0,1,0,0,1,0,1,0,2,2,1))
    )
)

//COMPORTAMENTOS
val p6_a = mapOf(
    "pergunta" to "Ao explorar uma ruína, você encontrou uma passagem que parecia impossível de abrir. O que fez?",
    "alternativa" to mapOf(
        1 to listOf("Tentei abrir a passagem usando minha força e minhas ferramentas de combate.",
            Atributo(3,1,1,0,0,0),
            Classe(0,2,-1,-1,-1,2,1,1,0,-1,-1,-1,-1)),
        2 to listOf("Examinei cada detalhe em busca de um mecanismo oculto.",
            Atributo(0,3,0,2,0,0),
            Classe(2,-1,0,0,0,0,1,-1,0,2,0,0,1)),
        3 to listOf("Analisei os símbolos e tentei descobrir que magia mantinha a passagem fechada.",
            Atributo(0,0,1,3,1,0),
            Classe(1,-1,0,0,0,-1,-1,-1,-1,0,2,2,2)),
        4 to listOf("Meditei e busquei uma resposta por meio da minha fé ou da minha disciplina espiritual.",
            Atributo(0,0,1,0,3,1),
            Classe(-1,0,0,2,1,0,2,2,0,-1,0,1,0)),
        5 to listOf("Explorei os arredores em busca de outra entrada ou de rastros de animais.",
            Atributo(0,2,0,1,2,0),
            Classe(0,0,-1,0,2,0,1,0,2,1,-1,0,-1)),
        6 to listOf("Procurei descobrir quem havia construído aquela passagem e se alguém poderia me ajudar.",
            Atributo(0,1,0,1,1,2),
            Classe(0,-1,2,1,0,-1,0,1,0,1,1,1,0))
    )
)
val p6_b = mapOf(
    "pergunta" to "Uma vila sofreu uma grande tragédia. Como você ajudaria seus habitantes?",
    "alternativa" to mapOf(
        1 to listOf("Carregaria os feridos e removeria os escombros para resgatar os sobreviventes.",
            Atributo(2,1,2,0,0,0),
            Classe(0,2,-1,1,0,2,1,1,0,-1,-1,-1,-1)),
        2 to listOf("Usaria minhas habilidades de artesão para reconstruir as casas e as estruturas danificadas.",
            Atributo(2,1,0,2,0,0),
            Classe(2,0,0,0,0,1,0,0,0,1,0,-1,1)),
        3 to listOf("Procuraria alimentos, água e rastros de outros sobreviventes nos arredores.",
            Atributo(0,2,0,0,3,0),
            Classe(0,1,-1,0,2,0,1,0,2,2,-1,0,-1)),
        4 to listOf("Cuidaria dos feridos e confortaria aqueles que perderam pessoas queridas.",
            Atributo(0,0,1,0,2,2),
            Classe(-1,-1,1,2,1,0,2,2,0,-1,0,0,0)),
        5 to listOf("Organizaria os moradores, levantaria seus ânimos e coordenaria os esforços de reconstrução.",
            Atributo(0,0,0,1,1,3),
            Classe(1,-1,2,1,0,1,0,1,0,0,1,-1,0)),
        6 to listOf("Investigaria se havia uma causa sobrenatural para a tragédia.",
            Atributo(0,0,0,2,2,1),
            Classe(1,-1,0,1,0,-1,-1,-1,0,0,2,2,2))
    )
)
val p6_c = mapOf(
    "pergunta" to "Uma pessoa querida desapareceu sem deixar explicações. Qual seria seu primeiro passo?",
    "alternativa" to mapOf(
        1 to listOf("Sairia imediatamente para procurá-la, disposto a enfrentar os perigos do caminho.",
            Atributo(3,1,1,0,0,0),
            Classe(-1,2,-1,0,0,2,1,1,1,0,-1,-1,-1)),
        2 to listOf("Seguiria rastros e passaria pelos lugares que ela costumava frequentar sem chamar atenção.",
            Atributo(0,3,0,1,1,0),
            Classe(0,-1,0,-1,2,0,1,-1,2,2,0,0,-1)),
        3 to listOf("Reuniria seus pertences e examinaria minuciosamente as evidências que deixou para trás.",
            Atributo(0,2,0,2,1,0),
            Classe(2,-1,0,0,0,-1,0,-1,1,1,0,1,1)),
        4 to listOf("Conversaria com vizinhos, amigos e desconhecidos para descobrir o que aconteceu.",
            Atributo(0,0,0,1,1,3),
            Classe(0,-1,2,1,0,-1,0,0,0,1,1,0,0)),
        5 to listOf("Faria uma oração ou buscaria respostas junto aos sábios de uma ordem espiritual.",
            Atributo(0,0,1,0,2,2),
            Classe(-1,-1,0,2,1,0,2,2,0,-1,0,1,0)),
        6 to listOf("Recorreria à magia para descobrir onde a pessoa está.",
            Atributo(0,0,0,2,1,2),
            Classe(1,-1,0,0,1,-1,-1,-1,-1,0,2,2,2))
    )
)

val perguntas = listOf(p0, p1_a, p1_b, p2_a, p2_b, p3_a, p3_b, p3_c, p4_a, p4_b, p4_c, p5_a, p5_b, p5_c, p6_a, p6_b, p6_c)