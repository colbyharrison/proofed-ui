package proofed.ledger

import dafny.CodePoint
import dafny.DafnySequence
import proofed.ledger.dafny.AccountCard
import proofed.ledger.dafny.App
import proofed.ledger.dafny.Event
import proofed.ledger.dafny.HoldCard
import proofed.ledger.dafny.JournalCard
import proofed.ledger.dafny.View
import java.math.BigInteger

/**
 * Boundary around the verified Dafny app.
 *
 * This class converts strings and view records. Parsing, screen rules, and
 * bank laws live in Dafny.
 */
class BankClient {
    private val app: App = App().also { it.__ctor() }

    fun view(): BankView = toView(app.GetView())

    fun send(event: BankEvent): BankView {
        app.Handle(toDafny(event))
        return view()
    }

    private fun toDafny(event: BankEvent): Event = when (event) {
        is BankEvent.AmountChanged -> Event.create_AmountChanged(text(event.value))
        is BankEvent.NameChanged -> Event.create_NameChanged(text(event.value))
        is BankEvent.LimitChanged -> Event.create_LimitChanged(text(event.value))
        is BankEvent.TargetChanged -> Event.create_TargetChanged(text(event.value))
        is BankEvent.HoldChanged -> Event.create_HoldChanged(text(event.value))
        BankEvent.ShowHome -> Event.create_ShowHome()
        BankEvent.ShowNewAccount -> Event.create_ShowNewAccount()
        BankEvent.ShowJournal -> Event.create_ShowJournal()
        is BankEvent.SelectAccount -> Event.create_SelectAccount(BigInteger.valueOf(event.id))
        BankEvent.SubmitOpenAccount -> Event.create_SubmitOpenAccount()
        BankEvent.Deposit -> Event.create_Deposit()
        BankEvent.Withdraw -> Event.create_Withdraw()
        BankEvent.Transfer -> Event.create_Transfer()
        BankEvent.PlaceHold -> Event.create_PlaceHold()
        BankEvent.CaptureHold -> Event.create_CaptureHold()
        BankEvent.ReleaseHold -> Event.create_ReleaseHold()
        BankEvent.CloseAccount -> Event.create_CloseAccount()
        BankEvent.Undo -> Event.create_Undo()
        BankEvent.NextDay -> Event.create_NextDay()
    }

    private fun toView(view: View): BankView = BankView(
        screen = when {
            view._screen.is_Home() -> BankScreen.Home
            view._screen.is_NewAccount() -> BankScreen.NewAccount
            view._screen.is_Detail() -> BankScreen.Detail
            else -> BankScreen.Journal
        },
        day = view._day.toString(),
        total = view._total.toString(),
        accounts = cards(view._accounts).map(::toAccount),
        selected = toAccount(view._selectedAccount),
        hasSelection = view._hasSelection,
        holds = cards(view._holds).map(::toHold),
        journal = cards(view._journal).map(::toJournal),
        amountText = string(view._amountText),
        nameText = string(view._nameText),
        limitText = string(view._limitText),
        targetText = string(view._targetText),
        holdText = string(view._holdText),
        message = string(view._message),
        canUndo = view._canUndo,
    )

    private fun toAccount(card: AccountCard) = AccountUi(
        id = card._id.toLong(),
        name = string(card._name),
        open = card._statusOpen,
        balance = card._balance.toString(),
        available = card._available.toString(),
        held = card._held.toString(),
        dailyLimit = card._dailyLimit.toString(),
        withdrawnToday = card._withdrawnToday.toString(),
    )

    private fun toHold(card: HoldCard) = HoldUi(
        id = card._id.toLong(),
        amount = card._amount.toString(),
    )

    private fun toJournal(card: JournalCard) = JournalUi(
        kind = string(card._kind),
        accountId = card._accountId.toString(),
        otherId = card._otherId.toString(),
        amount = card._amount.toString(),
        day = card._day.toString(),
    )

    private fun text(value: String): DafnySequence<CodePoint> = DafnySequence.asUnicodeString(value)

    private fun string(value: DafnySequence<out CodePoint>): String = value.verbatimString()

    private fun <T> cards(sequence: DafnySequence<out T>): List<T> =
        (0 until sequence.length()).map { sequence.select(it) }
}

enum class BankScreen { Home, NewAccount, Detail, Journal }

data class BankView(
    val screen: BankScreen,
    val day: String,
    val total: String,
    val accounts: List<AccountUi>,
    val selected: AccountUi,
    val hasSelection: Boolean,
    val holds: List<HoldUi>,
    val journal: List<JournalUi>,
    val amountText: String,
    val nameText: String,
    val limitText: String,
    val targetText: String,
    val holdText: String,
    val message: String,
    val canUndo: Boolean,
)

data class AccountUi(
    val id: Long,
    val name: String,
    val open: Boolean,
    val balance: String,
    val available: String,
    val held: String,
    val dailyLimit: String,
    val withdrawnToday: String,
)

data class HoldUi(val id: Long, val amount: String)

data class JournalUi(
    val kind: String,
    val accountId: String,
    val otherId: String,
    val amount: String,
    val day: String,
)

sealed class BankEvent {
    data class AmountChanged(val value: String) : BankEvent()
    data class NameChanged(val value: String) : BankEvent()
    data class LimitChanged(val value: String) : BankEvent()
    data class TargetChanged(val value: String) : BankEvent()
    data class HoldChanged(val value: String) : BankEvent()
    data object ShowHome : BankEvent()
    data object ShowNewAccount : BankEvent()
    data object ShowJournal : BankEvent()
    data class SelectAccount(val id: Long) : BankEvent()
    data object SubmitOpenAccount : BankEvent()
    data object Deposit : BankEvent()
    data object Withdraw : BankEvent()
    data object Transfer : BankEvent()
    data object PlaceHold : BankEvent()
    data object CaptureHold : BankEvent()
    data object ReleaseHold : BankEvent()
    data object CloseAccount : BankEvent()
    data object Undo : BankEvent()
    data object NextDay : BankEvent()
}
