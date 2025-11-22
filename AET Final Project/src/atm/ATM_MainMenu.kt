package atm

import javafx.application.Application
import javafx.stage.Stage
import javafx.scene.Scene
import javafx.scene.layout.Pane
import javafx.scene.layout.StackPane
import javafx.scene.layout.VBox
import javafx.scene.layout.HBox
import javafx.scene.control.Label
import javafx.scene.control.Button
import javafx.scene.paint.Color
import javafx.scene.shape.Rectangle
import javafx.geometry.Pos
import kotlin.jvm.java

class ATMmenu: Application() {
    override fun start(primaryStage: Stage) {
        fun getView(): Pane {
            // BACKGROUND COLOR
            val menuPane = Pane()
            menuPane.style = "-fx-background-color: linear-gradient(from 0% 0% to 0% 100%, #84B9E1, #0D3C63);"

            // WINDOW
            val scene = Scene(menuPane, 1000.0, 650.0)
            primaryStage.title = "ATM"
            primaryStage.scene = scene
            primaryStage.show()

            // LOGO
            val atmLogo = Label("ATM")
            atmLogo.style =
                """-fx-font-family: "Segoe UI"; -fx-font-size: 32pt; -fx-font-weight: bold; -fx-text-fill: white;"""

            val logoBg = Rectangle(0.0, 00.0, 130.00, 60.0)
            logoBg.fill = Color.web("#0D3D63")
            logoBg.arcWidth = 10.0
            logoBg.arcHeight = 10.0

            val logoPane = StackPane()
            logoPane.children.addAll(logoBg, atmLogo)
            logoPane.layoutY = 95.0
            logoPane.layoutX = 70.0

            menuPane.children.add(logoPane)

            // HEADER
            val menuHeader = Label("Select a transaction")
            menuHeader.style =
                """-fx-font-family: "Segoe UI"; -fx-font-size: 40pt; -fx-text-fill: white; -fx-effect: dropshadow(one-pass-box, #173F5E, 13, 0, 0, 1);"""

            val menuSubheader = Label("Choose a corresponding number to proceed")
            menuSubheader.style =
                """-fx-font-family: "Segoe UI Regular"; -fx-font-size: 20pt; -fx-text-fill: white; -fx-effect: dropshadow(one-pass-box, #173F5E, 15, 0, 0, 1);"""

            val headerVbox = VBox(0.1)
            headerVbox.children.addAll(menuHeader, menuSubheader)
            headerVbox.alignment = Pos.TOP_RIGHT
            headerVbox.layoutY = 80.0
            headerVbox.layoutX = 400.0

            menuPane.children.add(headerVbox)

            // NUMBERS -----------------------------------------------------------
            scene.stylesheets.add("atm-styles.css")

            val menu1 = Button("1")
            menu1.setOnAction { println("1 - Withdraw") }
            menu1.id = "menuNumButtonStyle"

            val menu2 = Button("2")
            menu2.setOnAction { println("2 - Deposit") }
            menu2.id = "menuNumButtonStyle"

            val menu3 = Button("3")
            menu3.setOnAction { println("3 - Change PIN") }
            menu3.id = "menuNumButtonStyle"

            val menu4 = Button("4")
            menu4.setOnAction { println("4 - Balance Inquiry") }
            menu4.id = "menuNumButtonStyle"

            val menu5 = Button("5")
            menu5.setOnAction { println("5 - Pay Bills") }
            menu5.id = "menuNumButtonStyle"

            val menu6 = Button("6")
            menu6.setOnAction { println("6 - Exit") }
            menu6.id = "menuNumButtonStyle"

            // TRANSACTIONS -------------------------------------------------------

            val withButton = Button("Withdraw")
            withButton.setOnAction { println("Withdraw") }
            withButton.id = "leftMenuButtonStyle"

            val depButton = Button("Deposit")
            depButton.setOnAction { println("Deposit") }
            depButton.id = "leftMenuButtonStyle"

            val cPinButton = Button("Change PIN")
            cPinButton.setOnAction { println("Change PIN") }
            cPinButton.id = "leftMenuButtonStyle"

            val balButton = Button("Balance Inquiry")
            balButton.setOnAction { println("Balance Inquiry") }
            balButton.id = "rightMenuButtonStyle"

            val payButton = Button("Pay Bills")
            payButton.setOnAction { println("Pay Bills") }
            payButton.id = "rightMenuButtonStyle"

            val exitButton = Button("Exit")
            exitButton.setOnAction { println("Exit") }
            exitButton.id = "rightMenuButtonStyle"

            // PANELS -------------------------------------------------------------

            val menu123 = VBox(16.0)
            menu123.children.addAll(menu1, menu2, menu3)

            val menu456 = VBox(16.0)
            menu456.children.addAll(menu4, menu5, menu6)

            val menuLeftOption = VBox(17.0)
            menuLeftOption.children.addAll(withButton, depButton, cPinButton)

            val menuRightOption = VBox(17.0)
            menuRightOption.children.addAll(balButton, payButton, exitButton)

            val leftPanel = HBox(15.0)
            leftPanel.children.addAll(menu123, menuLeftOption)

            val rightPanel = HBox(15.0)
            rightPanel.children.addAll(menuRightOption, menu456)

            val mainPanel = HBox(50.0)
            mainPanel.children.addAll(leftPanel, rightPanel)
            mainPanel.layoutXProperty().bind(
                menuPane.widthProperty().subtract(mainPanel.widthProperty()).divide(2)
            )
            mainPanel.layoutY = 265.0

            menuPane.children.add(mainPanel)

            return menuPane
        }
    }
}

fun main() {
    Application.launch(ATMmenu::class.java)
}