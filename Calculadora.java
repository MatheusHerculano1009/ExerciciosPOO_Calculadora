
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class Calculadora extends Application {

    public void start (Stage stage){

        Pane p = new Pane();
        Scene scen = new Scene(p, 150, 150);

        TextField txtResultado = new TextField();
        Button btnClean = new Button("CE");
        Button btn1 = new Button("1");
        Button btn2 = new Button("2");
        Button btn3 = new Button("3");
        Button btn4 = new Button("4");
        Button btn5 = new Button("5");
        Button btn6 = new Button("6");
        Button btn7 = new Button("7");
        Button btn8 = new Button("8");
        Button btn9 = new Button("9");
        Button btn0 = new Button("0");
        Button btnSoma = new Button("+");
        Button btnSubtracao = new Button("-");
        Button btnMultiplicacao = new Button("*");
        Button btnDivisao = new Button("/");
        Button btnVirgula = new Button(",");
        Button btnIgual = new Button("=");

        txtResultado.setPrefSize(75, 25);

        txtResultado.relocate(25, 25);
        btnClean.relocate(100, 25);
        btn1.relocate(25, 50);
        btn2.relocate(50, 50);
        btn3.relocate(75, 50);
        btnSoma.relocate(100, 50);
        btn4.relocate(25, 75);
        btn5.relocate(50, 75);
        btn6.relocate(75, 75);
        btnSubtracao.relocate(100, 75);
        btn7.relocate(25, 100);
        btn8.relocate(50, 100);
        btn9.relocate(75, 100);
        btnMultiplicacao.relocate(100, 100);
        btnVirgula.relocate(25, 125);
        btn0.relocate(50,125);
        btnIgual.relocate(75, 125);
        btnDivisao.relocate(100, 125);

        // btn1.setPrefSize(35,35);
        //btn2.setPrefSize(35,35);
        //btn3.setPrefSize(35,35);
        //btn4.setPrefSize(35,35);
        //btn5.setPrefSize(35,35);
        //btn6.setPrefSize(35,35);
        //btn7.setPrefSize(35,35);
        //btn8.setPrefSize(35,35);
        //btn9.setPrefSize(35,35);
        //btn0.setPrefSize(35,35);
        //btnSoma.setPrefSize(35,35);
        //btnSubtracao.setPrefSize(35,35);
        //btnMultiplicacao.setPrefSize(35,35);
        //btnDivisao.setPrefSize(35,35);
        //btnClean.setPrefSize(35,35);
        //btnIgual.setPrefSize(35,35);
        //btnVirgula.setPrefSize(35,35);

        p.getChildren().addAll(txtResultado, btnClean, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9, btn0, btnVirgula, btnSoma, btnSubtracao, btnMultiplicacao, btnDivisao, btnIgual);

        stage.setTitle("Calculator");
        stage.setScene(scen);
        stage.show();
    }

    public static void main (String [] args){
        Application.launch(Calculadora.class, args);
    }

    
}