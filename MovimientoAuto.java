package Carrera;

public class MovimientoAuto implements Runnable {

    private int posicionX = 0;
    private Runnable actualizarPosicionX;

    public MovimientoAuto(Runnable actualizarPosicionX) {
        this.actualizarPosicionX = actualizarPosicionX;
    }

    public int getPosicionX() {
        return posicionX;
    }

    @Override
    public void run(){
        while (posicionX < 800){
            posicionX++;
            actualizarPosicionX.run();

            try {
                Thread.sleep((int)(Math.random()*300));
            }catch (Exception e){
                System.err.println(Thread.currentThread().getName() + ": Error en proceso de carga");
            }
        }

    }
}
