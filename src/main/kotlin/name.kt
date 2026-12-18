package org.example

fun main(){

    var salario:Double = 10000.0
    var ana:Double = 0.0
    var paula:Double = 0.0
    var meses:Int = 0


    do{

        ana += (salario*0.05) + (salario*0.05)+(ana*0.02)
        paula += (salario*0.05)+(paula*0.08)

        println("ana- $ana")
        println("paula- $paula")

        meses++

    }while(paula<ana)

println("a Paula vai passar a Ana em patorimônio em $meses meses")

}














/*
fun fuzzBizz(){
    var num: Int = 1

    do {
        if (num % 3 == 0 && num % 5 == 0) {
            println("$num - BuzzFizz")
        } else {
            if (num % 3 == 0) {
                println("$num - Buzz")
            } else if (num % 5 == 0) {
                println("$num - Fizz")
            } else{
                println("$num")
            }

        }

        num++

    }while(num != 51)

}

fun ex4While()   {
    var n=0
    var i:Int = 0
    var x:Int =0
    var o:Int =0
    var bolean:Boolean = true

    println("escreva uma frase:")
    var frase:String = readLine()!!.toString()

    n = frase.length

    while(i != n){
        if(frase[i] == 'x') {
            x++
        }
        if(frase[i] == 'o') {
            o++
        }

        i++
    }

    if(x == 0 && o == 0){
        bolean = false
        println(bolean)
    }else{
        if(x == o){
            bolean = true
            println(bolean)

        }else{
            bolean = false
            println(bolean)
        }
    }
    //FIM
}








































/*
fun portariaEvento() {
    println("Digite sua idade:\n")
    var idade: Int = readLine()!!.toInt()
    if(idade >= 18) {
        println("Digite seu lote:\n")
        var lote: String = readLine()!!.toString()
        if(lote == "comum") {
            println("Digite o código do convite:\n")
            var codigo: String = readLine()!!.toString()
            if(codigo.length >= 2 && codigo[0] == 'X' && codigo[1] == 'T'){
                println("Welcome!")
            }else {
                println("Negado. Convite inválido.")
            }
        } else if (lote == "premium" || lote == "luxo") {
            println("Digite o código do convite:\n")
            var codigo: String = readLine()!!.toString()
            if (codigo.length >= 2 && codigo[0] == 'X' && codigo[1] == 'L') {
                println("Welcome!")

            } else {
                println("Negado. Convite inválido.")
            }

        }else {
        println("Negado. Convite Inválido.")
    }

}else{
        println("Negado. Convite inválido.")
    }
}
*/




















/*
fun empresa(){
    println("saiba qual é o seu bonus:\na)gerente\nb)coordenador\nc)engenheiro de software\nd)estagiário\n")
    var variavel:Char = readLine()!!.first()
    println("digite seu tempo na empresa:\nb")
    var tempo:Double = readLine()!!.toDouble()



    if(variavel == 'a'&&tempo>=2) {
        println("seu bônus é 3000")
    }
    else if(variavel == 'a'){
        println("seu bônus é 2000")
    }
        else if(variavel == 'b'&&tempo>=1) {
        println("seu bônus é 1500")
    }
        else if(variavel == 'b') {
        println("seu bônus é 1000")
    }
            else if(variavel == 'c') {
        println("seu bônus é 1000")
    }
                else if(variavel == 'd') {
        println("seu bonus é 500")
    }
    else{ println("NÃO EXISTE ESTA OPÇÃO") }

 */
*/