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

class ATMcp: Application() {
    override fun start(primaryStage: Stage) {

        // BACKGROUND COLOR
        val cpPane = Pane()
        cpPane.style = "-fx-background-color: linear-gradient(from 0% 0% to 0% 100%, #84B9E1, #0D3C63);"

        // WINDOW
        val scene = Scene(cpPane, 1000.0, 650.0)
        primaryStage.title = "ATM"
        primaryStage.scene = scene
        primaryStage.show()

        // PROPERTIES
        val logo = ATMlogo().getView()

        val back = ATMbackWfooter().getView()

        val cpHeader = Label("CHANGE PIN")
        cpHeader.style = """-fx-font-family: "Segoe UI"; -fx-font-size: 40pt; -fx-text-fill: white; -fx-effect: dropshadow(one-pass-box, #173F5E, 13, 0, 0, 1);"""
        cpHeader.layoutY = 45.0
        cpHeader.layoutX = 625.0

        cpPane.children.addAll(logo, cpHeader, back)

        val verticalLine = Line().apply { startX = 500.0; startY = 200.0; endX = 500.0; endY = 560.0; strokeWidth = 1.0;}
        verticalLine.stroke = Color.web("#0D3D63")

        // MAIN PANEL -------------------------------------

        val numpad = ATMnumpad().getView()
        numpad.translateY = 25.0

        val subtext1 = Label("Enter new PIN")
        subtext1.style = """-fx-font-family: "Segoe UI"; -fx-font-size: 22pt; -fx-text-fill: white; -fx-effect: dropshadow(one-pass-box, #173F5E, 13, 0, 0, 1);"""

        val container = ATMcontainer().getView()

        // BOXES (FOR LAYOUT) -------------------------------------------

        val leftPanel = VBox(10.0)
        leftPanel.children.addAll(subtext1, container)
        leftPanel.alignment = Pos.CENTER
        leftPanel.translateY = -50.0

        val cpHbox = HBox(60.0)
        cpHbox.children.addAll(leftPanel, verticalLine, numpad)
        cpHbox.layoutXProperty().bind(
            cpPane.widthProperty().subtract(cpHbox.widthProperty()).divide(2))
        cpHbox.layoutY = 155.0

        cpPane.children.add(cpHbox)
    }
}

fun main() {
    Application.launch(ATMcp::class.java)
}