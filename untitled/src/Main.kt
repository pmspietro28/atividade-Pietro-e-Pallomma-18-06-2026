class Produto (
    val nome: String,
    private var preco: Double,
    val quantidadeEstoque: Int
) {

    fun aplicarDesconto(percentual: Double) {
        if (percentual < 0 || percentual > 100) {
            println("Desconto negado.")
        } else {
//            preco = preco - (preco * percentual)
            setPreco(preco - (preco * percentual))
            println("Desconto aplicado.")
        }
    }

    fun getPreco(): Double {
        if (preco == 0.0) {

        }
        return preco
    }

    fun setPreco(valor: Double) {
        if (valor < 0) {
            println("Não podemos aceitar valor menor que 0")
        } else {
            preco = valor
        }
    }


//validação do desconto


}

//class ProdutoPerecivel(


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    //instanciando os 3 produtos

    val produto1 =  Produto("Arroz", 5.50, 100)
    val produto2 =  Produto("Feijao", 4.40, 120)
    val produto3 =  Produto("Macarrao", 3.50, 230)

    produto1.setPreco(-50.0)

    produto1.aplicarDesconto(0.10)
    produto2.aplicarDesconto(0.10)
    produto3.aplicarDesconto(0.10)

    println("Produto: ${produto1.nome} | Preço: R$ ${"%.2f".format(produto1.getPreco())} | Estoque:  ${produto1.quantidadeEstoque}")
    println("Produto: ${produto2.nome} | Preço: R$ ${"%.2f".format(produto2.getPreco())} | Estoque:  ${produto2.quantidadeEstoque}")
    println("Produto: ${produto3.nome} | Preço: R$ ${"%.2f".format(produto3.getPreco())} | Estoque:  ${produto3.quantidadeEstoque}")


}




