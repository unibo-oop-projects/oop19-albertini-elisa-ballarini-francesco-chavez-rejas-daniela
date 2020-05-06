package sound;

/**
 * This class has methods to reproduce a sound and to enable and disable sounds
 * reproduction.
 */
public interface Sound {

    /**
     * This method reproduces the sound specified by the parameter.
     * 
     * @param soundName specifies the name of the proper sound to reproduce.
     */
    void play(String soundName);

    /**
     * This method set the sound reproduction enable or disable.
     * 
     * @param isEnabled
     * It specified if the sound must be enabled or disabled.
     */
    void setEnable(boolean isEnabled);

    /**
     * This method check if sound is enabled.
     * 
     * @return true if sound is enabled, otherwise it returns false.
     */
    boolean isEnabled();
}
