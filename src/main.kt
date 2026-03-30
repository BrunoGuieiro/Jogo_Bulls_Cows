fun lerLinhaSeguro(): String {
    return readlnOrNull() ?: error("Entrada inválida")
}

fun apresentarJogoRegras(tamanhoPalavra: Int, maximoTentativas: Int, exemploSegredo: String) {
    println("Você deve adivinhar a palavra de $tamanhoPalavra letras. Exemplo: $exemploSegredo")
    println("Você tem $maximoTentativas tentativas")
}

fun contaAcertosParciais(segredo: String, palpite: String): Int {
    val acertos = minOf(
        segredo.filter { it in palpite }.length,
        palpite.filter { it in segredo }.length
    )
    return acertos - contaAcertosExatos(segredo, palpite)
}

fun contaAcertosExatos(segredo: String, palpite: String): Int {
    return palpite.filterIndexed { indice, letra -> letra == segredo[indice] }.length
}

fun gerarSegredo(tamanhoPalavra: Int, alfabeto: String): String {
    var segredo = ""
    for (i in 1..tamanhoPalavra)
        segredo += alfabeto.random()
    return segredo
}

fun verificaJogada(segredo: String, palpite: String): Boolean = segredo == palpite

fun entradaCorreta(entrada: String, tamanhoPalavra: Int, alfabeto: String): Boolean {
    if (entrada.length != tamanhoPalavra) {
        println("O tamanho do palpite deve ser $tamanhoPalavra caracteres! Tente novamente!")
        return false
    }
    for (letra in entrada) {
        if (!alfabeto.contains(letra.toString())) {
            println("Todos os caracteres do palpite devem fazer parte do alfabeto $alfabeto! Tente novamente!")
            return false
        }
    }
    return true
}

fun entradaSegura(tamanhoPalavra: Int, alfabeto: String): String {
    var entrada: String
    do {
        println("Digite uma palavra com $tamanhoPalavra letras, usando apenas estas letras: $alfabeto")
        entrada = lerLinhaSeguro().uppercase()
    } while (!entradaCorreta(entrada, tamanhoPalavra, alfabeto))
    return entrada
}

fun mostrarResultados(segredo: String, palpite: String) {
    val acertosExatos = contaAcertosExatos(segredo, palpite)
    val acertosParciais = contaAcertosParciais(segredo, palpite)
    println("Seu palpite teve $acertosExatos acertos exatos e $acertosParciais acertos parciais")
}

fun venceu(jogada: Boolean, tentativas: Int, maximoTentativas: Int): Boolean {
    return jogada && tentativas <= maximoTentativas
}

fun perdeu(jogada: Boolean, tentativas: Int, maximoTentativas: Int): Boolean {
    return !jogada && tentativas > maximoTentativas
}

fun playGame(segredo: String, tamanhoPalavra: Int, maximoTentativas: Int, alfabeto: String) {
    var tentativas = 0
    var jogada: Boolean
    var palpite: String
    do {
        palpite = entradaSegura(tamanhoPalavra, alfabeto)
        mostrarResultados(segredo, palpite)
        jogada = verificaJogada(segredo, palpite)
        tentativas++
        if (perdeu(jogada, tentativas, maximoTentativas)) {
            println("Perdeu! A palavra era $segredo")
            break
        } else if (venceu(jogada, tentativas, maximoTentativas)) {
            println("Você acertou a palavra!!!")
        }
    } while (!jogada)
}

fun main() {
    val tamanhoPalavra = 4
    val maximoTentativas = 3
    val exemploSegredo = "ACEB"
    val alfabeto = "ABCDEFGH"

    apresentarJogoRegras(tamanhoPalavra, maximoTentativas, exemploSegredo)
    playGame(gerarSegredo(tamanhoPalavra, alfabeto), tamanhoPalavra, maximoTentativas, alfabeto)
}
