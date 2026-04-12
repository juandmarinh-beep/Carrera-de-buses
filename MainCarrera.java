package Carrera;

import javax.swing.*;

public class MainCarrera extends JFrame {

    public MainCarrera (){

        setTitle("Mi primera ventana");

        //Tamaño en pixeles de la ventana
        setSize(800, 600);

        //Centrar ventana
        setLocationRelativeTo(null);

        //Cerrar ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        //Paso 3.1: Agregar el panel al JFrame

        Carretera panel = new Carretera();
        add(panel);

        //Mostrar ventana
        setVisible(true);


    }

    public static void main(String[] args){
        new MainCarrera();
    }

}
