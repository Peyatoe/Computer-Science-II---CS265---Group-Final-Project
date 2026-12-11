package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Bounds;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

public class MainController {
    @FXML
    private GridPane inventoryGrid;

    private int i = 0;

    public void addItem(ActionEvent e) {
        //Add item to inventory
        int col = i % 5; // x
        int row = i / 5; // y

        Button button = new Button();
        button.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        inventoryGrid.add(button, col, row);

        i++;
    }
}

/*
-------------- Grid Panel 5x5 Cell Bounds -----------------
x: 0, y: 0
BoundingBox [minX:0.0, minY:0.0, minZ:0.0, width:202.0, height:96.0, depth:0.0, maxX:202.0, maxY:96.0, maxZ:0.0]
x: 1, y: 0
BoundingBox [minX:202.0, minY:0.0, minZ:0.0, width:202.0, height:96.0, depth:0.0, maxX:404.0, maxY:96.0, maxZ:0.0]
x: 2, y: 0
BoundingBox [minX:404.0, minY:0.0, minZ:0.0, width:202.0, height:96.0, depth:0.0, maxX:606.0, maxY:96.0, maxZ:0.0]
x: 3, y: 0
BoundingBox [minX:606.0, minY:0.0, minZ:0.0, width:202.0, height:96.0, depth:0.0, maxX:808.0, maxY:96.0, maxZ:0.0]
x: 4, y: 0
BoundingBox [minX:808.0, minY:0.0, minZ:0.0, width:201.0, height:96.0, depth:0.0, maxX:1009.0, maxY:96.0, maxZ:0.0]
x: 0, y: 1
BoundingBox [minX:0.0, minY:96.0, minZ:0.0, width:202.0, height:96.0, depth:0.0, maxX:202.0, maxY:192.0, maxZ:0.0]
x: 1, y: 1
BoundingBox [minX:202.0, minY:96.0, minZ:0.0, width:202.0, height:96.0, depth:0.0, maxX:404.0, maxY:192.0, maxZ:0.0]
x: 2, y: 1
BoundingBox [minX:404.0, minY:96.0, minZ:0.0, width:202.0, height:96.0, depth:0.0, maxX:606.0, maxY:192.0, maxZ:0.0]
x: 3, y: 1
BoundingBox [minX:606.0, minY:96.0, minZ:0.0, width:202.0, height:96.0, depth:0.0, maxX:808.0, maxY:192.0, maxZ:0.0]
x: 4, y: 1
BoundingBox [minX:808.0, minY:96.0, minZ:0.0, width:201.0, height:96.0, depth:0.0, maxX:1009.0, maxY:192.0, maxZ:0.0]
x: 0, y: 2
BoundingBox [minX:0.0, minY:192.0, minZ:0.0, width:202.0, height:96.0, depth:0.0, maxX:202.0, maxY:288.0, maxZ:0.0]
x: 1, y: 2
BoundingBox [minX:202.0, minY:192.0, minZ:0.0, width:202.0, height:96.0, depth:0.0, maxX:404.0, maxY:288.0, maxZ:0.0]
x: 2, y: 2
BoundingBox [minX:404.0, minY:192.0, minZ:0.0, width:202.0, height:96.0, depth:0.0, maxX:606.0, maxY:288.0, maxZ:0.0]
x: 3, y: 2
BoundingBox [minX:606.0, minY:192.0, minZ:0.0, width:202.0, height:96.0, depth:0.0, maxX:808.0, maxY:288.0, maxZ:0.0]
x: 4, y: 2
BoundingBox [minX:808.0, minY:192.0, minZ:0.0, width:201.0, height:96.0, depth:0.0, maxX:1009.0, maxY:288.0, maxZ:0.0]
x: 0, y: 3
BoundingBox [minX:0.0, minY:288.0, minZ:0.0, width:202.0, height:96.0, depth:0.0, maxX:202.0, maxY:384.0, maxZ:0.0]
x: 1, y: 3
BoundingBox [minX:202.0, minY:288.0, minZ:0.0, width:202.0, height:96.0, depth:0.0, maxX:404.0, maxY:384.0, maxZ:0.0]
x: 2, y: 3
BoundingBox [minX:404.0, minY:288.0, minZ:0.0, width:202.0, height:96.0, depth:0.0, maxX:606.0, maxY:384.0, maxZ:0.0]
x: 3, y: 3
BoundingBox [minX:606.0, minY:288.0, minZ:0.0, width:202.0, height:96.0, depth:0.0, maxX:808.0, maxY:384.0, maxZ:0.0]
x: 4, y: 3
BoundingBox [minX:808.0, minY:288.0, minZ:0.0, width:201.0, height:96.0, depth:0.0, maxX:1009.0, maxY:384.0, maxZ:0.0]
x: 0, y: 4
BoundingBox [minX:0.0, minY:384.0, minZ:0.0, width:202.0, height:96.0, depth:0.0, maxX:202.0, maxY:480.0, maxZ:0.0]
x: 1, y: 4
BoundingBox [minX:202.0, minY:384.0, minZ:0.0, width:202.0, height:96.0, depth:0.0, maxX:404.0, maxY:480.0, maxZ:0.0]
x: 2, y: 4
BoundingBox [minX:404.0, minY:384.0, minZ:0.0, width:202.0, height:96.0, depth:0.0, maxX:606.0, maxY:480.0, maxZ:0.0]
x: 3, y: 4
BoundingBox [minX:606.0, minY:384.0, minZ:0.0, width:202.0, height:96.0, depth:0.0, maxX:808.0, maxY:480.0, maxZ:0.0]
x: 4, y: 4
BoundingBox [minX:808.0, minY:384.0, minZ:0.0, width:201.0, height:96.0, depth:0.0, maxX:1009.0, maxY:480.0, maxZ:0.0]
*/