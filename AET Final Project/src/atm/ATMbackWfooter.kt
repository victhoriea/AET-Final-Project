package atm

import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.layout.Pane
import javafx.scene.layout.StackPane
import javafx.scene.paint.Color
import javafx.scene.paint.CycleMethod
import javafx.scene.paint.LinearGradient
import javafx.scene.paint.Stop
import javafx.scene.shape.Rectangle

class ATMbackWfooter {
    fun getView(): Pane {

        val backButton = Button("<< BACK")
        backButton.id = "backButtonStyle"
        backButton.translateY = 7.5
        backButton.translateX = 28.0

        val footerBg = Rectangle(0.0 ,0.0 ,1000.00, 80.0)
        val footerStops = arrayOf(
            Stop(0.0, Color.web("#08263F")),
            Stop(1.0, Color.web("#0D3D63"))
        )
        val footerGradient = LinearGradient(0.0, 0.0, 0.0, 0.1, true, CycleMethod.NO_CYCLE, *footerStops)
        footerBg.fill = footerGradient

        val backButtonPane = StackPane()
        backButtonPane.children.addAll(footerBg, backButton)
        backButtonPane.alignment = Pos.CENTER_LEFT
        backButtonPane.layoutY = 560.0
        backButtonPane.stylesheets.add("atm-styles.css")

        return backButtonPane
    }
}