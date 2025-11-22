package atm

import javafx.application.Application
import javafx.stage.Stage
import javafx.scene.Scene
import javafx.scene.layout.Pane
import javafx.scene.layout.VBox
import javafx.scene.layout.HBox
import javafx.scene.control.Label
import javafx.scene.control.Button
import javafx.scene.paint.Color
import javafx.scene.paint.LinearGradient
import javafx.scene.paint.CycleMethod
import javafx.scene.paint.Stop
import javafx.scene.shape.Rectangle
import javafx.scene.shape.Line
import javafx.geometry.Pos
import kotlin.apply
import kotlin.jvm.java

class ATMstart: Application() {
    override fun start(primaryStage: Stage) {

        // BACKGROUND COLOR
        val startPane = Pane()
        startPane.style = "-fx-background-color: linear-gradient(from 0% 0% to 0% 100%, #84B9E1, #0D3C63);"

        // WINDOW
        val scene = Scene(startPane, 1000.0, 650.0)
        primaryStage.title = "ATM"
        primaryStage.scene = scene
        primaryStage.show()

        // PROPERTIES
        val header = Label("ATM")
        header.style = """-fx-font-family: "Segoe UI"; -fx-font-size: 50pt; -fx-font-weight: bold; -fx-text-fill: white;"""
        header.layoutXProperty().bind(
            startPane.widthProperty().subtract(header.widthProperty()).divide(2))
        header.layoutY = 11.0

        val headerBg = Rectangle(0.0 ,0.0 ,1000.00, 110.0)
        val headerStops = arrayOf(
            Stop(0.0, Color.web("#0D3D63")),
            Stop(1.0, Color.web("#08263F"))
        )
        val headerGradient = LinearGradient(0.0, 0.6, 0.0, 1.1, true, CycleMethod.NO_CYCLE, *headerStops)
        headerBg.fill = headerGradient

        startPane.children.addAll(headerBg, header)

        val verticalLine = Line().apply { startX = 500.0; startY = 200.0; endX = 500.0; endY = 560.0; strokeWidth = 1.0;}
        verticalLine.stroke = Color.web("#0D3D63")

        // NUMBER PAD ----------------------------------------------------
        scene.stylesheets.add("atm-styles.css")

        val num1 = Button("1")
        num1.setOnAction { println("1") }
        num1.id = "numButtonStyle"

        val num2 = Button("2")
        num2.setOnAction { println("2") }
        num2.id = "numButtonStyle"

        val num3 = Button("3")
        num3.setOnAction { println("3") }
        num3.id = "numButtonStyle"

        val num4 = Button("4")
        num4.setOnAction { println("4") }
        num4.id = "numButtonStyle"

        val num5 = Button("5")
        num5.setOnAction { println("5") }
        num5.id = "numButtonStyle"

        val num6 = Button("6")
        num6.setOnAction { println("6") }
        num6.id = "numButtonStyle"

        val num7 = Button("7")
        num7.setOnAction { println("7") }
        num7.id = "numButtonStyle"

        val num8 = Button("8")
        num8.setOnAction { println("8") }
        num8.id = "numButtonStyle"

        val num9 = Button("9")
        num9.setOnAction { println("9") }
        num9.id = "numButtonStyle"

        val num0 = Button("0")
        num0.setOnAction { println("0") }
        num0.id = "numButtonStyle"

        val delButton = Button("DEL")
        num0.setOnAction { println("DELETE") }
        delButton.id = "numButtonStyle"
        delButton.style = "-fx-font-size: 17pt; -fx-padding: 8.5pt 7pt;"

        val enterButton = Button("ENTER")
        enterButton.setOnAction { println("ENTER") }
        enterButton.id = "numButtonStyle"
        enterButton.style = "-fx-font-size: 12pt; -fx-padding: 11.5pt 3.5pt;"

        // BOXES - NUMPAD (FOR LAYOUT) -------------------------------------------

        val hbox123 = HBox(15.0)
        hbox123.children.addAll(num1, num2, num3)
        val hbox456 = HBox(15.0)
        hbox456.children.addAll(num4, num5, num6)
        val hbox789 = HBox(15.0)
        hbox789.children.addAll(num7, num8, num9)
        val hbox000 = HBox(15.0)
        hbox000.children.addAll(delButton, num0, enterButton)

        val numVbox = VBox(15.0)
        numVbox.translateY = 25.0
        numVbox.children.addAll(hbox123, hbox456, hbox789, hbox000)

        // LEFT PANEL ----------------------------------------------------

        val enterPin = Label("Enter PIN")
            enterPin.style = """-fx-font-family: "Segoe UI"; -fx-font-size: 30pt; -fx-text-fill: white; -fx-effect: dropshadow(one-pass-box, #173F5E, 13, 0, 0, 1);"""

        val pinContainer = ATMcontainer().getView()

        val leftpanelVbox = VBox(20.0)
        leftpanelVbox.children.addAll(enterPin, pinContainer)
        leftpanelVbox.alignment = Pos.CENTER
        leftpanelVbox.translateY = -55.0

        // BOXES (FOR LAYOUT) -------------------------------------------

        val startHbox = HBox(60.0)
        startHbox.children.addAll(leftpanelVbox, verticalLine, numVbox)
        startHbox.layoutXProperty().bind(
            startPane.widthProperty().subtract(startHbox.widthProperty()).divide(2))
        startHbox.layoutY = 200.0

        startPane.children.add(startHbox)
    }
}

fun main() {
    Application.launch(ATMstart::class.java)
}
