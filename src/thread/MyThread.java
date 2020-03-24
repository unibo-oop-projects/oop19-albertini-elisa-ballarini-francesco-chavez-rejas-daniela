package thread;

import speed.*;

/*
 * this class is supposed to manage the thread of the current piece on the playground
 */
public class MyThread extends Thread {

	private final Speed speed;
	private Thread thread = new Thread();
	private boolean finished = false;
	
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//private // TODO mi serve il pezzo (il current piece)												//
	//																									//
	//MyThread( /* TODO passagli il current piece */, Speed speed) {	//								
	//	/* TODO qui assegni al campo "pezzo" il current piece che gli è stato passato */				//
	//	this.speed = speed;														//
	//}																									//
	//////////////////////////////////////////////////////////////////////////////////////////////////////

	public MyThread(Speed speed){ //gli passo speed in modo che l'oggetto velocità possa essergli passato da remoto e MODIFICATO 
		
		this.speed = speed;
	}
	
	/**
	 * this method defines the body of the specific thread (that for us represent a
	 * piece)
	 */
	public void run() {

		this.finished = false;
		while (this.finished) {
			try {
				Thread.sleep(this.speed.getPause());
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
			///////////////////////////////
			// TODO/*oggetto.goDown();*/ //
            ///////////////////////////////
			this.finished = true;
		}
	}
	
}
