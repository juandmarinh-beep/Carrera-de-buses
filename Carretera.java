package Carrera;

import javax.swing.*;
import java.awt.*;

public class Carretera extends JPanel {

    private MovimientoAuto auto1;
    private MovimientoAuto auto2;

    int segundos = 0;

    String arranque = "0";

    Color colorSemaforo = Color.RED;
    Color colorContador = Color.BLACK;

    Timer reloj;

    public Carretera(){
        auto1 = new MovimientoAuto(()->repaint());
        auto2 = new MovimientoAuto(()->repaint());

        reloj = new Timer(1000, evento->{
           segundos++;

           if (segundos <= 6){
               arranque = String.valueOf(segundos);
           }

           if(segundos == 6){
               arranque = "START";
               colorSemaforo = Color.BLUE;
               colorContador = Color.red;

               new Thread(auto1).start();
               new Thread(auto2).start();
           }

           repaint();
        });

        reloj.start();
    }

    @Override
    protected void paintComponent(Graphics graficar){
        super.paintComponent(graficar);


        graficar.setColor(Color.CYAN);
        graficar.fillRect(0,0, 820,620);

        graficar.setColor(Color.darkGray);
        graficar.fillRect(0,300, 820,400);

        graficar.setColor(Color.yellow);
        graficar.fillRect(0,400, 820,35);


        graficar.setColor(Color.green);
        int[] x1 = {0,200,400,0};
        int[] y1 = {300,20,300,300};
        graficar.fillPolygon(x1, y1, 3);

        graficar.setColor(Color.green);
        int[] x2 = {400,600,800,400};
        int[] y2 = {300,20,300,300};
        graficar.fillPolygon(x2, y2, 3);

        Font fuente = new Font("Arial",Font.BOLD, 30);
        graficar.setFont(fuente);

        graficar.setColor(colorSemaforo);
        graficar.fillRect(650,180,200,50);

        graficar.setColor(colorContador);
        graficar.drawString(arranque, 680, 215);

        graficar.setColor(Color.pink);
        graficar.fillRect(auto1.getPosicionX() * 7,335, 80,50);


        graficar.setColor(Color.BLUE);
        graficar.fillRect(auto2.getPosicionX() * 7,480, 80,50);

        graficar.setColor(Color.yellow);
        graficar.fillOval(700,-20,100,100);
    }

}
