
open class Account(
    val accountNumber: String,
    val ownerName: String
) {
    private var balance: Double = 0.0


    fun getBalance(): Double {
        return balance
    }

        fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println(" Tanxis gamotana  $$amount warmatebit shesrulda angarishze $accountNumber.")
        } else {
            println("  tanxis gamotana ver moxda : ricxvi unda iyos dadebiti.")
        }
    }


    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println(" tanxis gamotana $$amount warmatebit shesrulda angarishze $accountNumber.")
        } else if (amount <= 0) {
            println(" tanxis gamotana ver moxda  $accountNumber: ricxvi unda iyos dadebiti.")
        } else {
            println(" tanxis gamotana ver moxda $accountNumber: arasakmarisi tanxa. angarishze: $$balance, motxovnilia: $$amount.")
        }
    }


    fun printInfo() {
        println("\n--- angarishis informacia ---")
        println("angarishis tipi: ${this::class.simpleName}")
        println("angarishis nomeri.: $accountNumber")
        println("angarishis mflobeli: $ownerName")
        println("axlandeli balansi: $$balance")
        println("--------------------\n")
    }
}


class SavingsAccount(
    accountNumber: String,
    ownerName: String
) : Account(accountNumber, ownerName) {

    private val withdrawalLimit = 500.0


    override fun withdraw(amount: Double) {
        if (amount > withdrawalLimit) {
            println(" tanxis gamotana ver moxda anabris angarishze $accountNumber: tranzaqciis limiti $$withdrawalLimit gadacharbebulia. motxovnilia: $$amount.")
            return
        }
        super.withdraw(amount)
    }
}


class VIPAccount(
    accountNumber: String,
    ownerName: String
) : Account(accountNumber, ownerName) {

    val transactionFee: Double = 2.0


    override fun withdraw(amount: Double) {
        if (amount <= 0) {
            println(" tanxis gamota ver moxda VIP angarishze $accountNumber: ricxvi unda iyos dadebiti.")
            return
        }
        val totalAmount = amount + transactionFee
        if (getBalance() >= totalAmount) {
            super.withdraw(totalAmount)
            println("   (shexseneba: $$transactionFee VIP angarishidan tanxis gamotanistvis damatebulia sakomisio. sul angarishze: $$totalAmount)")
        } else {
            println(" tanxis gamotana ver moxda VIP angarishze $accountNumber: arasakmarisi tanxa (sheicavs. $$transactionFee sakomisios). angarishzea: $${getBalance()}, motxovnilia: $$totalAmount.")
        }
    }
}



fun main() {
    println("satesto angarishebi")

    val savings = SavingsAccount("GIO22", "GIORGI L.")
    val vip = VIPAccount("OLI22", "OLIKO K.")

    println("\n mimdinare mdgomareoba")
    savings.printInfo()
    vip.printInfo()

    println("\n tanxis shetanis testi (1000.0) ")
    savings.deposit(1000.0)
    vip.deposit(1000.0)

    println("\n mimdinare mdgomareoba tanxis shemdeg ")
    savings.printInfo()
    vip.printInfo()

    println("\n anabris angarishis tanxis gamotanis testi(Limit: 500.0) ")
    savings.withdraw(600.0)
    savings.withdraw(300.0)

    println("\n VIP angarishis tanxis gamotanis testi (საკომისიო: 2.0) ")
    vip.withdraw(400.0)
    vip.withdraw(597.0)

    println("\n saboloo mdgomareoba ")
    savings.printInfo()
    vip.printInfo()
}