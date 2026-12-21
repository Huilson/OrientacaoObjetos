package sistema.caixa_da_agua

import repositorio.CRUDCaixaDaAgua

fun listarCaixa(){
    val CRUDCaixaDaAgua = CRUDCaixaDaAgua()
    CRUDCaixaDaAgua.listar()
}