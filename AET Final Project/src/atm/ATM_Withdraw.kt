package atm

import atm.ATMcontainer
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

class ATMwithdraw: Application() {
    override fun start(primaryStage: Stage) {

        // BACKGROUND COLOR
        val wdPane = Pane()
        wdPane.style = "-fx-background-color: linear-gradient(from 0% 0% to 0% 100%, #84B9E1, #0D3C63);"

        // WINDOW
        val scene = Scene(wdPane, 1000.0, 650.0)
        primaryStage.title = "ATM"
        primaryStage.scene = scene
        primaryStage.show()

        // PROPERTIES
        val logo = ATMlogo().getView()

        val back = ATMbackWfooter().getView()

        val wdHeader = Label("WITHDRAW")
        wdHeader.style = """-fx-font-family: "Segoe UI"; -fx-font-size: 40pt; -fx-text-fill: white; -fx-effect: dropshadow(one-pass-box, #173F5E, 13, 0, 0, 1);"""
        wdHeader.layoutY = 45.0
        wdHeader.layoutX = 645.0

        wdPane.children.addAll(logo, wdHeader, back)

        val verticalLine = Line().apply { startX = 500.0; startY = 200.0; endX = 500.0; endY = 560.0; strokeWidth = 1.0;}
        verticalLine.stroke = Color.web("#0D3D63")

        // MAIN PANEL -------------------------------------

        val numpad = ATMnumpad().getView()
        numpad.translateY = 25.0

        val subtext1 = Label("Enter amount")
        subtext1.style = """-fx-font-family: "Segoe UI"; -fx-font-size: 22pt; -fx-text-fill: white; -fx-effect: dropshadow(one-pass-box, #173F5E, 13, 0, 0, 1);"""

        val subtext2 = Label("Allowed minimum\nwithdrawal is Php100.00.")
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

        val wdHbox = HBox(60.0)
        wdHbox.children.addAll(leftPanel, verticalLine, numpad)
        wdHbox.layoutXProperty().bind(
            wdPane.widthProperty().subtract(wdHbox.widthProperty()).divide(2))
        wdHbox.layoutY = 155.0

        wdPane.children.add(wdHbox)
    }
}

    fun main() {
        Application.launch(ATMwithdraw::class.java)
    }