package atm

import javafx.scene.control.Label
import javafx.scene.layout.StackPane
import javafx.scene.paint.Color
import javafx.scene.shape.Rectangle

class ATMlogo {
    fun getView(): StackPane {

        val atmLogo = Label("ATM")
        atmLogo.style =
            """-fx-font-family: "Segoe UI"; -fx-font-size: 32pt; -fx-font-weight: bold; -fx-text-fill: white;"""

        val logoBg = Rectangle(0.0, 00.0, 130.00, 60.0)
        logoBg.fill = Color.web("#0D3D63")
        logoBg.arcWidth = 10.0
        logoBg.arcHeight = 10.0

        val logoPane = StackPane()
        logoPane.children.addAll(logoBg, atmLogo)
        logoPane.layoutY = 55.0
        logoPane.layoutX = 70.0

        return logoPane
    }
}