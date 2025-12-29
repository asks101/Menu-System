/**
 * This is a student record keeping application, that allows a user
 * to add a student by name and grade, delete, and show current students
 * it also keeps a total
 *
 * @author’s Garland, Kris
 * @assignment CSCI 428 lab 1
 * @date 10/24/2025
 *
 */





package com.example.studentmenufx;

import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.geometry.Insets;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;




public class MenuJavaFX extends Application {

    private final List<Student> students = new ArrayList<>();
    private Label statusLabel;

    @Override
    public void start(Stage primaryStage) {

    BorderPane mainPane = new BorderPane();
    mainPane.setStyle("-fx-background-color: lightblue;");
    primaryStage.setTitle("Student Registration System-Lab02");


    Label titleLabel = new Label("Student Records Menu");
    this.statusLabel = new Label("Total Students: " + students.size());


    Button addStudentButton = new Button("1. Add Student");
    Button deleteStudentButton = new Button("2. Delete Student");
    Button showStudentButton = new Button("3. Show Students");
    Button helpButton = new Button("4. Help");
    Button exitButton = new Button("5. Exit");

    VBox titleArea = new VBox(5);
    titleArea.getChildren().addAll(titleLabel, statusLabel);

    titleArea.setAlignment(Pos.TOP_CENTER);
    titleLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");
    statusLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");

    HBox topButtonRow = new HBox(10);
    topButtonRow.getChildren().addAll(addStudentButton, deleteStudentButton, showStudentButton);
    topButtonRow.setPadding(new Insets(10, 0, 0, 0));

    HBox.setHgrow(addStudentButton, Priority.ALWAYS);
    HBox.setHgrow(deleteStudentButton, Priority.ALWAYS);
    HBox.setHgrow(showStudentButton, Priority.ALWAYS);

    addStudentButton.setMaxWidth(Double.MAX_VALUE);
    deleteStudentButton.setMaxWidth(Double.MAX_VALUE);
    showStudentButton.setMaxWidth(Double.MAX_VALUE);

    HBox bottomRow = new HBox(10);
    bottomRow.setPadding(new Insets(10, 0, 0, 0));
    bottomRow.getChildren().addAll(helpButton, exitButton);

    HBox.setHgrow(exitButton, Priority.ALWAYS);
    HBox.setHgrow(helpButton, Priority.ALWAYS);
    helpButton.setMaxWidth(Double.MAX_VALUE);
    exitButton.setMaxWidth(Double.MAX_VALUE);

    VBox menuContent = new VBox(0);
    menuContent.setPadding(new Insets(20));

    menuContent.getChildren().addAll(
            titleArea,
            topButtonRow,
            bottomRow
    );

    mainPane.setCenter(menuContent);

    BorderPane.setAlignment(titleArea, Pos.TOP_CENTER);

    Scene scene = new Scene(mainPane, 400, 400);
    primaryStage.setScene(scene);
    primaryStage.show();

// Add Student
        addStudentButton.setOnAction(_ -> {
            TextInputDialog studentNameDialog = new TextInputDialog();
            studentNameDialog.setTitle("Add Student");
            studentNameDialog.setHeaderText("Enter student's name...");
            Optional<String> nameResult = studentNameDialog.showAndWait();

            if (nameResult.isPresent() && !nameResult.get().isEmpty()){

                String name = nameResult.get();
                TextInputDialog studentGradeDialog = new TextInputDialog();
                studentGradeDialog.setTitle("Add Student");
                studentGradeDialog.setHeaderText("Enter grade for student...");
                Optional<String> gradeResult = studentGradeDialog.showAndWait();

                if (gradeResult.isPresent()){
                    try {
                        int grade = Integer.parseInt(gradeResult.get());
                        students.add(new Student(name, grade));
                        updateStatusLabel();
                        showAlert(AlertType.INFORMATION, "Success", "Student " + name + " in grade " + grade + " is added.");

                    } catch (NumberFormatException ex) {
                        showAlert(AlertType.ERROR, "Error", "Invalid grade. Please enter a number!");

                    }
                }
            }
        });

        // Delete Student
        deleteStudentButton.setOnAction(_ -> {
           TextInputDialog dialog = new TextInputDialog();
           dialog.setTitle("Delete Student");
           dialog.setHeaderText("Enter student's name to delete...");
           Optional<String> result = dialog.showAndWait();

           if (result.isPresent() && !result.get().isEmpty()){
               String nameToDelete = result.get();
               boolean isRemoved = students.removeIf(s -> s.getName().equalsIgnoreCase(nameToDelete));
               if (isRemoved){
                   updateStatusLabel();

                   showAlert(AlertType.INFORMATION,"Success ", " Student " + nameToDelete + " Successfully Deleted...");
               } else {

                   showAlert(AlertType.ERROR, "Error", "Student not found...");

               }

           }
        });

        //Show Students
        showStudentButton.setOnAction(_ -> {
           if (students.isEmpty()){
               showAlert(AlertType.INFORMATION, "Students", "There are no students in the system....");
           } else {

               StringBuilder studentListText = new StringBuilder("Current Students: \n " );
               for (Student s: students){
                   studentListText.append(s.toString()).append("\n");
               }
               showAlert(AlertType.INFORMATION, "All Students", studentListText.toString());
           }
        });

        //Help
        helpButton.setOnAction(_ -> {
                    String helpText = """
                            1. Adds a new student...\s
                            2. Deletes a student by name...
                            3. Displays all students in record...
                            4. Exit: Closes program""";
                    showAlert(AlertType.INFORMATION, "Help...", helpText);
                });

        //Exit
        exitButton.setOnAction(event ->{
            System.out.println("Exiting application...");
            System.exit(0);

        });



        }

        private void updateStatusLabel() {

            statusLabel.setText("Total Students: " + students.size());
        }

        private void showAlert(AlertType type, String title, String content){
            Alert alert = new Alert(type);
            alert.setTitle(title);
            alert.setHeaderText(null);
            alert.setContentText(content);
            alert.showAndWait();
        }

    public static void main(String[] args) {
        launch(args);
    }

    }