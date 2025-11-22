package atm

import atm.ATMbackWfooter
import atm.ATMlogo
import atm.ATMnumpad
import javafx.application.Application
import javafx.scene.Scene
import javafx.scene.control.Label
import javafx.scene.layout.Pane
import javafx.scene.layout.StackPane
import javafx.scene.paint.Color
import javafx.stage.Stage
import javafx.geometry.Pos
import javafx.scene.layout.HBox
import javafx.scene.layout.VBox
import javafx.scene.shape.Line
import javafx.scene.text.TextAlignment

class ATMdeposit: Application() {
    override fun start(primaryStage: Stage) {

        // BACKGROUND COLOR
        val depPane = Pane()
        depPane.style = "-fx-background-color: linear-gradient(from 0% 0% to 0% 100%, #84B9E1, #0D3C63);"

        // WINDOW
        val scene = Scene(depPane, 1000.0, 650.0)
        primaryStage.title = "ATM"
        primaryStage.scene = scene
        primaryStage.show()

        // PROPERTIES
        val logo = ATMlogo().getView()

        val back = ATMbackWfooter().getView()

        val depHeader = Label("DEPOSIT")
        depHeader.style = """-fx-font-family: "Segoe UI"; -fx-font-size: 40pt; -fx-text-fill: white; -fx-effect: dropshadow(one-pass-box, #173F5E, 13, 0, 0, 1);"""
        depHeader.layoutY = 45.0
        depHeader.layoutX = 715.0

        depPane.children.addAll(logo, depHeader, back)

        val verticalLine = Line().apply { startX = 500.0; startY = 200.0; endX = 500.0; endY = 560.0; strokeWidth = 1.0;}
        verticalLine.stroke = Color.web("#0D3D63")

        // MAIN PANEL -------------------------------------

        val numpad = ATMnumpad().getView()
        numpad.translateY = 25.0

        val subtext1 = Label("Enter amount")
        subtext1.style = """-fx-font-family: "Segoe UI"; -fx-font-size: 22pt; -fx-text-fill: white; -fx-effect: dropshadow(one-pass-box, #173F5E, 13, 0, 0, 1);"""

        val subtext2 = Label("Allowed minimum\ndeposit is Php500.00.")
        subtext2.style = """-fx-font-family: "Segoe UI"; -fx-font-size: 20pt; -fx-text-fill: white; -fx-effect: dropshadow(one-pass-box, #173F5E, 13, 0, 0, 1);"""
        subtext2.textAlignment = TextAlignment.RIGHT

        val subtext3 = Label("Php")
        subtext3.style = """-fx-font-family: "Segoe UI"; -fx-font-size: 25pt; -fx-text-fill: #0D3C63;"""
        subtext3.translateX = 15.0

        val container = ATMcontainer().getView()

        // BOXES (FOR LAYOUT) -------------------------------------------

        val amtContainer = StackPane()
        amtContainer.children.addAll(container, subtext3)
        amtContainer.alignment = Pos.CENTER_LEFT

        val leftPanel = VBox(5.0)
        leftPanel.children.addAll(subtext1, amtContainer, subtext2)
        leftPanel.alignment = Pos.TOP_RIGHT
        leftPanel.translateY = 65.0

        val depHbox = HBox(60.0)
        depHbox.children.addAll(leftPanel, verticalLine, numpad)
        depHbox.layoutXProperty().bind(
            depPane.widthProperty().subtract(depHbox.widthProperty()).divide(2))
        depHbox.layoutY = 155.0

        depPane.children.add(depHbox)
    }
}

fun main() {
    Application.launch(ATMdeposit::class.java)
}