package atm

import javafx.scene.control.Button
import javafx.scene.layout.Pane

class ATMbackbutton_DRAFT {
    fun getView(): Pane {

        val backButton = Button("BACK")
        backButton.id = "backButtonStyle"
        backButton.layoutY = 530.0
        backButton.layoutX = 70.0
        backButton.setOnAction { println("BACK") }

        val backButtonPane = Pane()
        backButtonPane.children.add(backButton)
        backButtonPane.stylesheets.add("atm-styles.css")

        return backButtonPane
    }
}