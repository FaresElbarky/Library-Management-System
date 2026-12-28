package com.studentlibrary;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApp extends Application {
    private Stage stage;
    private Library library;
    private BorderPane root;

    @Override
    public void start(Stage primaryStage) {
        stage = primaryStage;
        library = new Library();

        try {
            library.loadData();
        } catch (IOException e) {
            showError("File Error", "Could not load data files: " + e.getMessage());
        }

        stage.setTitle("Student Library Management System");
        showLoginScreen();
        stage.show();
    }

    private void showLoginScreen() {
        VBox card = new VBox(14);
        card.getStyleClass().add("card");
        card.setMaxWidth(420);
        card.setAlignment(Pos.CENTER);

        Label title = new Label("BookVerse");
        title.getStyleClass().add("title");
        Label note = new Label("Here You can Have Your Needs");
        note.getStyleClass().add("subtitle");

        TextField username = new TextField();
        username.setPromptText("Username");
        PasswordField password = new PasswordField();
        password.setPromptText("Password");

        Button login = new Button("Login");
        login.setMaxWidth(Double.MAX_VALUE);

        String userRegex = "^[a-zA-Z0-9_]{3,20}$";
        String passRegex = "^.{4,20}$";
        login.setOnAction(e -> {
            if (username.getText().matches(userRegex)
                    && password.getText().matches(passRegex)) {

                showInfo("Login Success", username.getText());
                showMainLayout();

            } else {
                showInfo("Invalid Input",
                        "Username must be 3-20 characters and password at least 4 characters");
            }
        });

        card.getChildren().addAll(title, note, username, password, login);
        StackPane page = new StackPane(card);
        page.setPadding(new Insets(30));
        Scene scene = new Scene(page, 1000, 650);
        addCss(scene);
        stage.setScene(scene);
    }

    private void showMainLayout() {
        root = new BorderPane();
        root.setLeft(createMenu());
        showDashboardScreen();
        Scene scene = new Scene(root, 1100, 700);
        addCss(scene);
        stage.setScene(scene);
    }

    private VBox createMenu() {
        VBox menu = new VBox(10);
        menu.getStyleClass().add("side-menu");
        menu.setPrefWidth(210);

        Label logo = new Label("LIBRARY");
        logo.setStyle("-fx-text-fill: white; -fx-font-size: 24px; -fx-font-weight: bold;");

        Button dashboard = menuButton("Dashboard");
        dashboard.setOnAction(e -> showDashboardScreen());
        Button books = menuButton("Books");
        books.setOnAction(e -> showBooksScreen());
        Button members = menuButton("Students");
        members.setOnAction(e -> showStudentsScreen());
        Button borrow = menuButton("Borrow Book");
        borrow.setOnAction(e -> showBorrowScreen());
        Button returns = menuButton("Return Book");
        returns.setOnAction(e -> showReturnScreen());
        Button reports = menuButton("Reports");
        reports.setOnAction(e -> showReportsScreen());
        Button logout = menuButton("Logout");
        logout.setOnAction(e -> showLoginScreen());

        menu.getChildren().addAll(logo, separator(), dashboard, books, members, borrow, returns, reports, logout);
        return menu;
    }

    private Button menuButton(String text) {
        Button button = new Button(text);
        button.getStyleClass().add("menu-button");
        return button;
    }

    private Separator separator() {
        Separator separator = new Separator();
        separator.setPadding(new Insets(8, 0, 8, 0));
        return separator;
    }


    private VBox page(String titleText, String subtitleText) {
        VBox page = new VBox(16);
        page.setPadding(new Insets(24));
        Label title = new Label(titleText);
        title.getStyleClass().add("title");
        Label subtitle = new Label(subtitleText);
        subtitle.getStyleClass().add("subtitle");
        page.getChildren().addAll(title, subtitle);
        return page;
    }

    private void showDashboardScreen() {
        VBox page = page("Dashboard", "Welcome " + library.getLibrarian().getName() + " - Role: " + library.getLibrarian().getRole());

        HBox cards = new HBox(16);
        cards.getChildren().addAll(
                dashboardCard("Total Books", String.valueOf(library.getBooks().size())),
                dashboardCard("Available Books", String.valueOf(library.getAvailableBooksCount())),
                dashboardCard("Borrowed Books", String.valueOf(library.getBorrowedBooksCount())),
                dashboardCard("Students", String.valueOf(library.getStudents().size()))
        );
        page.getChildren().add(cards);
        root.setCenter(page);
    }

    private VBox dashboardCard(String title, String value) {
        VBox card = new VBox(8);
        card.getStyleClass().add("card");
        card.setPrefWidth(190);
        Label t = new Label(title);
        t.getStyleClass().add("subtitle");
        Label v = new Label(value);
        v.setStyle("-fx-font-size: 30px; -fx-font-weight: bold; -fx-text-fill: #2f80ed;");
        card.getChildren().addAll(t, v);
        return card;
    }

    private void showBooksScreen() {
        VBox page = page("Books Screen", "Add, view, and delete books.");

        TextField id = new TextField(); id.setPromptText("Book ID");
        TextField title = new TextField(); title.setPromptText("Title");
        TextField author = new TextField(); author.setPromptText("Author");
        TextField category = new TextField(); category.setPromptText("Category");
        Button add = new Button("Add Book");
        Button delete = new Button("Delete Selected");
        delete.getStyleClass().add("danger-button");

        TableView<Book> table = createBooksTable();

        add.setOnAction(e -> {
            try {
                validateRequired(id, title, author, category);
                library.addBook(new Book(id.getText(), title.getText(), author.getText(), category.getText(), true));
                library.saveData();
                clearFields(id, title, author, category);
                refreshBooksTable(table);
                showInfo("Saved", "Book added successfully.");
            } catch (LibraryException | IOException ex) {
                showError("Error", ex.getMessage());
            }
        });

        delete.setOnAction(e -> {
            Book selected = table.getSelectionModel().getSelectedItem();
            if (selected == null) {
                showError("Selection Error", "Please select a book first.");
                return;
            }
            try {
                library.deleteBook(selected.getId());
                library.saveData();
                refreshBooksTable(table);
            } catch (LibraryException | IOException ex) {
                showError("Error", ex.getMessage());
            }
        });

        HBox form = new HBox(10, id, title, author, category, add, delete);
        form.setAlignment(Pos.CENTER_LEFT);
        page.getChildren().addAll(form, table);
        root.setCenter(page);
    }

    private TableView<Book> createBooksTable() {
        TableView<Book> table = new TableView<>();
        TableColumn<Book, String> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getId()));
        TableColumn<Book, String> titleCol = new TableColumn<>("Title");
        titleCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitle()));
        TableColumn<Book, String> authorCol = new TableColumn<>("Author");
        authorCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getAuthor()));
        TableColumn<Book, String> catCol = new TableColumn<>("Category");
        catCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCategory()));
        TableColumn<Book, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getAvailabilityText()));
        table.getColumns().addAll(idCol, titleCol, authorCol, catCol, statusCol);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);
        refreshBooksTable(table);
        return table;
    }

    private void refreshBooksTable(TableView<Book> table) {
        table.setItems(FXCollections.observableArrayList(library.getBooks()));
    }

    private void showStudentsScreen() {
        VBox page = page("Students Screen", "Add and view library students.");

        TextField id = new TextField(); id.setPromptText("Student ID");
        TextField name = new TextField(); name.setPromptText("Name");
        TextField email = new TextField(); email.setPromptText("Email");
        TextField level = new TextField(); level.setPromptText("Level");
        Button add = new Button("Add Student");

        TableView<Student> table = new TableView<>();
        TableColumn<Student, String> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getId()));
        TableColumn<Student, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getName()));
        TableColumn<Student, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEmail()));
        TableColumn<Student, String> levelCol = new TableColumn<>("Level");
        levelCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getLevel()));
        table.getColumns().addAll(idCol, nameCol, emailCol, levelCol);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);
        table.setItems(FXCollections.observableArrayList(library.getStudents()));

        add.setOnAction(e -> {
            try {
                validateRequired(id, name, email, level);
                library.addStudent(new Student(id.getText(), name.getText(), email.getText(), level.getText()));
                library.saveData();
                table.setItems(FXCollections.observableArrayList(library.getStudents()));
                clearFields(id, name, email, level);
            } catch (LibraryException | IOException ex) {
                showError("Error", ex.getMessage());
            }
        });

        HBox form = new HBox(10, id, name, email, level, add);
        form.setAlignment(Pos.CENTER_LEFT);
        page.getChildren().addAll(form, table);
        root.setCenter(page);
    }

    private void showBorrowScreen() {
        VBox page = page("Borrow Book", "Choose a book and a student, then borrow the book.");
        ComboBox<String> bookBox = new ComboBox<>();
        bookBox.setPromptText("Available Book ID");
        for (Book book : library.getBooks()) {
            if (book.isAvailable()) bookBox.getItems().add(book.getId() + " - " + book.getTitle());
        }
        ComboBox<String> studentBox = new ComboBox<>();
        studentBox.setPromptText("Student ID");
        for (Student student : library.getStudents()) {
            studentBox.getItems().add(student.getId() + " - " + student.getName());
        }
        Button borrow = new Button("Borrow");
        borrow.setOnAction(e -> {
            try {
                if (bookBox.getValue() == null || studentBox.getValue() == null) {
                    throw new LibraryException("Please select both book and student.");
                }
                String bookId = bookBox.getValue().split(" - ")[0];
                String studentId = studentBox.getValue().split(" - ")[0];
                library.borrowBook(bookId, studentId);
                library.saveData();
                showInfo("Done", "Book borrowed successfully.");
                showBorrowScreen();
            } catch (LibraryException | IOException ex) {
                showError("Error", ex.getMessage());
            }
        });
        VBox card = new VBox(12, bookBox, studentBox, borrow);
        card.getStyleClass().add("card");
        card.setMaxWidth(460);
        page.getChildren().add(card);
        root.setCenter(page);
    }

    private void showReturnScreen() {
        VBox page = page("Return Book", "Return a currently borrowed book.");
        ComboBox<String> borrowedBooks = new ComboBox<>();
        borrowedBooks.setPromptText("Borrowed Book ID");
        for (Book book : library.getBooks()) {
            if (!book.isAvailable()) borrowedBooks.getItems().add(book.getId() + " - " + book.getTitle());
        }
        Button returned = new Button("Return Book");
        returned.setOnAction(e -> {
            try {
                if (borrowedBooks.getValue() == null) throw new LibraryException("Please select a borrowed book.");
                String bookId = borrowedBooks.getValue().split(" - ")[0];
                library.returnBook(bookId);
                library.saveData();
                showInfo("Done", "Book returned successfully.");
                showReturnScreen();
            } catch (LibraryException | IOException ex) {
                showError("Error", ex.getMessage());
            }
        });
        VBox card = new VBox(12, borrowedBooks, returned);
        card.getStyleClass().add("card");
        card.setMaxWidth(460);
        page.getChildren().add(card);
        root.setCenter(page);
    }

    private void showReportsScreen() {
        VBox page = page("Reports Screen", "Simple project report and borrowed books list.");
        TextArea report = new TextArea();
        report.setEditable(false);
        report.setPrefHeight(420);

        StringBuilder text = new StringBuilder();
        text.append("Library Management System Report\n\n");
        text.append("Total Books: ").append(library.getBooks().size()).append("\n");
        text.append("Available Books: ").append(library.getAvailableBooksCount()).append("\n");
        text.append("Borrowed Books: ").append(library.getBorrowedBooksCount()).append("\n");
        text.append("Students: ").append(library.getStudents().size()).append("\n\n");
        text.append("Borrow Records:\n");
        for (BorrowRecord record : library.getBorrowRecords()) {
            text.append("Book ID: ").append(record.getBookId())
                    .append(", Student ID: ").append(record.getStudentId())
                    .append(", Date: ").append(record.getBorrowDate()).append("\n");
        }
        report.setText(text.toString());

        Button save = new Button("Save All Data");
        save.setOnAction(e -> new Thread(() -> {
            try {
                library.saveData();
                Platform.runLater(() -> showInfo("Saved", "All data saved successfully using a background thread."));
            } catch (IOException ex) {
                Platform.runLater(() -> showError("File Error", ex.getMessage()));
            }
        }).start());

        page.getChildren().addAll(report, save);
        root.setCenter(page);
    }

    private void validateRequired(TextField... fields) throws LibraryException {
        for (TextField field : fields) {
            if (field.getText().trim().isEmpty()) {
                throw new LibraryException("Please fill all required fields.");
            }
        }
    }

    private void clearFields(TextField... fields) {
        for (TextField field : fields) field.clear();
    }

    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showInfo(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void addCss(Scene scene) {
        String css = getClass().getResource("/com/studentlibrary/style.css").toExternalForm();
        scene.getStylesheets().add(css);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
