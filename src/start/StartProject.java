package start;

import manager.ControllerManagerImpl;

/**
 *
 */
public final class StartProject {
    private StartProject() {
    }

    /**
     * @param args 
     */
    public static void main(final String[] args) {
        new ControllerManagerImpl();
    }

}
