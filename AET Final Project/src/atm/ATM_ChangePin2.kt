package atm

import atm.ATMbackWfooter
import atm.ATMlogo
import atm.ATMnumpad
import javafx.application.Application
import javafx.scene.Scene
import javafx.scene.control.Label
import javafx.scene.layout.Pane
import javafx.scene.paint.Color
import javafx.stage.Stage
import javafx.geometry.Pos
import javafx.scene.layout.HBox
import javafx.scene.layout.VBox
import javafx.scene.shape.Line

class ATMcp2: Application() {
    override fun start(primaryStage: Stage) {

        // BACKGROUND COLOR
        val cp2Pane = Pane()
        cp2Pane.style = "-fx-background-color: linear-gradient(from 0% 0% to 0% 100%, #84B9E1, #0D3C63);"

        // WINDOW
        val scene = Scene(cp2Pane, 1000.0, 650.0)
        primaryStage.title = "ATM"
        primaryStage.scene = scene
        primaryStage.show()

        // PROPERTIES
        val logo = ATMlogo().getView()

        val back = ATMbackWfooter().getView()

        val cp2Header = Label("CHANGE PIN")
        cp2Header.style = """-fx-font-family: "Segoe UI"; -fx-font-size: 40pt; -fx-text-fill: white; -fx-effect: dropshadow(one-pass-box, #173F5E, 13, 0, 0, 1);"""
        cp2Header.layoutY = 45.0
        cp2Header.layoutX = 625.0

        cp2Pane.children.addAll(logo, cp2Header, back)

        val verticalLine = Line().apply { startX = 500.0; startY = 200.0; endX = 500.0; endY = 560.0; strokeWidth = 1.0;}
        verticalLine.stroke = Color.web("#0D3D63")

        // MAIN PANEL -------------------------------------

        val numpad = ATMnumpad().getView()
        numpad.translateY = 25.0

        val subtext1 = Label("Enter old PIN")
        subtext1.style = """-fx-font-family: "Segoe UI"; -fx-font-size: 22pt; -fx-text-fill: white; -fx-effect: dropshadow(one-pass-box, #173F5E, 13, 0, 0, 1);"""

        val container = ATMcontainer().getView()

        // BOXES (FOR LAYOUT) -------------------------------------------

        val leftPanel = VBox(10.0)
        leftPanel.children.addAll(subtext1, container)
        leftPanel.alignment = Pos.CENTER
        leftPanel.translateY = -50.0

        val cp2Hbox = HBox(60.0)
        cp2Hbox.children.addAll(leftPanel, verticalLine, numpad)
        cp2Hbox.layoutXProperty().bind(
            cp2Pane.widthProperty().subtract(cp2Hbox.widthProperty()).divide(2))
        cp2Hbox.layoutY = 155.0

        cp2Pane.children.add(cp2Hbox)
    }
}

fun main() {
    Application.launch(ATMcp2::class.java)
}