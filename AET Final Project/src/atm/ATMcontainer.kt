package atm

import javafx.scene.layout.Pane
import javafx.scene.paint.Color
import javafx.scene.paint.CycleMethod
import javafx.scene.paint.LinearGradient
import javafx.scene.paint.Stop
import javafx.scene.shape.Rectangle

class ATMcontainer {
    fun getView(): Pane {
        val container = Rectangle(0.0 ,0.0 ,350.0, 75.0)
        container.arcWidth = 20.0
        container.arcHeight = 20.0

            val pinStops = arrayOf(
                Stop(0.0, Color.WHITE),
                Stop(1.0, Color.LIGHTGRAY))
            val pinGradient = LinearGradient(0.0, 0.0, 0.0, 1.0, true, CycleMethod.NO_CYCLE, *pinStops)
            container.fill = pinGradient

        val contPane = Pane()
        contPane.children.add(container)

        return contPane
    }
}