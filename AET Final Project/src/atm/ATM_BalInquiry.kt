package atm

import atm.ATMbackWfooter
import atm.ATMlogo
import javafx.application.Application
import javafx.scene.Scene
import javafx.scene.control.Label
import javafx.scene.layout.Pane
import javafx.scene.paint.Color
import javafx.stage.Stage
import javafx.geometry.Pos
import javafx.scene.layout.HBox
import javafx.scene.layout.StackPane
import javafx.scene.layout.VBox
import javafx.scene.paint.CycleMethod
import javafx.scene.paint.LinearGradient
import javafx.scene.paint.Stop
import javafx.scene.shape.Rectangle

class ATMbalinquiry: Application() {
    override fun start(primaryStage: Stage) {

        // BACKGROUND COLOR
        val balinqPane = Pane()
        balinqPane.style = "-fx-background-color: linear-gradient(from 0% 0% to 0% 100%, #84B9E1, #0D3C63);"

        // WINDOW
        val scene = Scene(balinqPane, 1000.0, 650.0)
        primaryStage.title = "ATM"
        primaryStage.scene = scene
        primaryStage.show()

        // PROPERTIES
        val logo = ATMlogo().getView()

        val back = ATMbackWfooter().getView()

        val balinqHeader = Label("BALANCE INQUIRY")
        balinqHeader.style = """-fx-font-family: "Segoe UI"; -fx-font-size: 40pt; -fx-text-fill: white; -fx-effect: dropshadow(one-pass-box, #173F5E, 13, 0, 0, 1);"""
        balinqHeader.layoutY = 45.0
        balinqHeader.layoutX = 510.0

        balinqPane.children.addAll(logo, balinqHeader, back)

        // MAIN PANEL -------------------------------------

        val container = Rectangle(0.0 ,0.0 ,510.0, 220.0)
        container.arcWidth = 15.0
        container.arcHeight = 15.0
            val pinStops = arrayOf(
                Stop(0.0, Color.WHITE),
                Stop(1.0, Color.LIGHTGRAY))
            val pinGradient = LinearGradient(0.0, 0.0, 0.0, 1.0, true, CycleMethod.NO_CYCLE, *pinStops)
            container.fill = pinGradient

        val cardno = Label("CARD NO. 1234")
        cardno.style = """-fx-font-family: "Segoe UI"; -fx-font-size: 27pt; -fx-text-fill: #737373;"""
        cardno.translateY = 25.0
        cardno.translateX = 30.0

        val balance = Label("Balance")
        balance.style = """-fx-font-family: "Segoe UI"; -fx-font-size: 22pt; -fx-text-fill: #737373;"""
        balance.translateX = -30.0

        val php = Label("PHP")
        php.style = """-fx-font-family: "Segoe UI"; -fx-font-size: 27pt; -fx-text-fill: #0D3D63;"""
        php.translateX = -30.0

        // PLACEHOLDER FOR BALANCE
        val amt = Label("5,000.00")
        amt.style = """-fx-font-family: "Segoe UI"; -fx-font-size: 27pt; -fx-text-fill: #0D3D63;"""
        amt.translateX = -30.0

        // BOXES (FOR LAYOUT) -------------------------------------------

        val phpAmt = HBox(3.0)
        phpAmt.children.addAll(php, amt)
        phpAmt.alignment = Pos.BOTTOM_RIGHT

        val lowerRight = VBox(0.5)
        lowerRight.children.addAll(balance, phpAmt)
        lowerRight.alignment = Pos.BOTTOM_RIGHT

        val allText = VBox(73.0)
        allText.children.addAll(cardno, lowerRight)

        val mainBox = StackPane()
        mainBox.children.addAll(container, allText)
        mainBox.layoutXProperty().bind(
            balinqPane.widthProperty().subtract(mainBox.widthProperty()).divide(2))
        mainBox.layoutY = 210.0

        balinqPane.children.add(mainBox)
    }
}

fun main() {
    Application.launch(ATMbalinquiry::class.java)
}

