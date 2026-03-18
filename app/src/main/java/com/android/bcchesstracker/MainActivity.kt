package com.android.bcchesstracker

import android.os.Bundle
import android.service.autofill.FillEventHistory
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import com.android.bcchesstracker.ui.theme.BCChessTrackerTheme
import kotlin.math.max

data class Player(val name: String)
data class Match(val playerA: Participant, val playerB: Participant)

data class Participant (val player: Player, val score: Int)

val playerA = Player("vite")
val playerB = Player("belle")

val playersList = listOf(playerA, playerB)

val matchTest = Match(playerA = Participant(playerA, 0), playerB = Participant(playerB, 1))
val matchTest1 = Match(playerA = Participant(playerA, 2), playerB = Participant(playerB, 1))
val matchTest2 = Match(playerA = Participant(playerA, 2), playerB = Participant(playerB, 1))
val matchTest3 = Match(playerA = Participant(playerA, 0), playerB = Participant(playerB, 1))
val matchTest4 = Match(playerA = Participant(playerA, 0), playerB = Participant(playerB, 1))

val listmatches = listOf(matchTest, matchTest1, matchTest2, matchTest3)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BCChessTrackerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LazyColumn() {
                        items(playersList.size) { index ->
                            Text(
                                modifier = Modifier.padding(innerPadding),
                                text = playersList[index].name
                            )

                        }
                    }
                }
            }
        }
        println(checkWinner(matchTest))
        println(calculateTotalWins(listmatches, playerB))
        println()
        println(calculateTotalWins(addMatchToHistory(listmatches, matchTest4), playerB))

    }
}

fun checkWinner(match: Match): Player?{
    val scoreA = match.playerA.score
    val scoreB = match.playerB.score

    return when{
        (scoreA>scoreB) -> match.playerA.player
        (scoreA<scoreB) -> match.playerB.player
        else -> null
    }

}

fun calculateTotalWins(matchList: List<Match>, player: Player): Int{
    return matchList.count { checkWinner(it) == player }
}

fun addMatchToHistory(history: List<Match>, matchToAdd: Match ): List<Match>{
    return history + matchToAdd
}