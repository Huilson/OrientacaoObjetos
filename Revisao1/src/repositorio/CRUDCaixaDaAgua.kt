package repositorio

import produto.CaixaDaAgua
import java.sql.SQLException

class CRUDCaixaDaAgua() : InterfaceJPA<CaixaDaAgua>, ConexaoPostgres(){
    override fun salvar(item: CaixaDaAgua) {
        println("Salvando...")
        try {
            conectar() //abre a conexão com o banco
            val sql = "INSERT INTO caixa_da_agua " +
                    "(marca, modelo, dimensao, cor, " +
                    "material, formato, preco) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)"

            val stmt = c!!.prepareStatement(sql)

            //Preparar Lista para Double Precision
            val doublePrecision = c!!.createArrayOf("float8", item.dimensao.toTypedArray())
            //O typedArray() converte um Array para um tipo de dado legível para o Postgres

            //Preparar as variáveis para o Banco
            stmt.setString(1, item.marca)
            stmt.setString(2, item.modelo)
            stmt.setArray(3, doublePrecision)
            stmt.setString(4, item.cor.name)
            stmt.setString(5, item.material.name)
            stmt.setString(6, item.formato)
            stmt.setString(7, item.preco.toString())

                stmt.executeUpdate()

            stmt.close() //encera o placeholder
            c!!.close() //encerra a conexão com o banco
        } catch (e: SQLException) {
            println("Não salvou: ${e.printStackTrace()}")
        }
    }//FIM SALVAR

    override fun listar() {
        try {

        } catch (e: SQLException) {
            println(e.printStackTrace())
        }
    }//FIM LISTAR

    override fun editar(item: CaixaDaAgua, id: Int) {
        try {
            conectar()
            val sql = "UPDATE caixa_da_agua SET" +
                    " preco = ?, marca = ?, modelo = ?, formato =? WHERE id = ?"
            //Faltou COR, MATERIAL E DIMENSAO

            val stmt = c!!.prepareStatement(sql)
            stmt.setString(1, item.preco.toString())
            stmt.setString(2, item.marca)
            stmt.setString(3, item.modelo)
            stmt.setString(4, item.formato)
            stmt.setInt(5, id)
            stmt.executeUpdate()//Faz as alterações e manda para o banco

            stmt.close()
            c!!.close()
        } catch (e: SQLException) {
            println(e.printStackTrace())
        }
    }//FIM EDITAR

    override fun excluir(id: Int) {
        try {
            conectar()
            val sql = "DELETE FROM caixa_da_agua WHERE id = ?"
            val stmt = c!!.prepareStatement(sql)
            stmt.setInt(1, id)
            stmt.executeUpdate()

            stmt.close()
            c!!.close()
        } catch (e: SQLException) {
            println(e.printStackTrace())
        }

    }
}//FIM DA CLASSE