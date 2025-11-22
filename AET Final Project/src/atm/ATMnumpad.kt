package atm

import javafx.scene.Scene
import javafx.scene.control.Button
import javafx.scene.layout.HBox
import javafx.scene.layout.Pane
import javafx.scene.layout.VBox
import javafx.stage.Stage

class ATMnumpad() {
        fun getView(): VBox {

            val pane = Pane()
            val scene = Scene(pane, 1000.0, 650.0)

            val num1 = Button("1")
            num1.id = "numButtonStyle"
            num1.setOnAction { println("1") }

            val num2 = Button("2")
            num2.id = "numButtonStyle"
            num2.setOnAction { println("2") }

            val num3 = Button("3")
            num3.id = "numButtonStyle"
            num3.setOnAction { println("3") }

            val num4 = Button("4")
            num4.id = "numButtonStyle"
            num4.setOnAction { println("4") }

            val num5 = Button("5")
            num5.id = "numButtonStyle"
            num5.setOnAction { println("5") }

            val num6 = Button("6")
            num6.id = "numButtonStyle"
            num6.setOnAction { println("6") }

            val num7 = Button("7")
            num7.id = "numButtonStyle"
            num7.setOnAction { println("7") }

            val num8 = Button("8")
            num8.id = "numButtonStyle"
            num8.setOnAction { println("8") }

            val num9 = Button("9")
            num9.id = "numButtonStyle"
            num9.setOnAction { println("9") }

            val num0 = Button("0")
            num0.id = "numButtonStyle"
            num0.setOnAction { println("0") }

            val delButton = Button("DEL")
            delButton.id = "numButtonStyle"
            delButton.style = "-fx-font-size: 17pt; -fx-padding: 8.5pt 7pt;"
            delButton.setOnAction { println("DELETE") }

            val enterButton = Button("ENTER")
            enterButton.id = "numButtonStyle"
            enterButton.style = "-fx-font-size: 12pt; -fx-padding: 11.5pt 3.5pt;"
            enterButton.setOnAction { println("ENTER") }

            val hbox123 = HBox(15.0)
            hbox123.children.addAll(num1, num2, num3)
            val hbox456 = HBox(15.0)
            hbox456.children.addAll(num4, num5, num6)
            val hbox789 = HBox(15.0)
            hbox789.children.addAll(num7, num8, num9)
            val hbox000 = HBox(15.0)
            hbox000.children.addAll(delButton, num0, enterButton)

            val numVbox = VBox(15.0)
            numVbox.children.addAll(hbox123, hbox456, hbox789, hbox000)
            //numVbox.layoutY = 200.0
            //numVbox.layoutX = 500.0
            numVbox.stylesheets.add("atm-styles.css")


            return numVbox
        }
    }

