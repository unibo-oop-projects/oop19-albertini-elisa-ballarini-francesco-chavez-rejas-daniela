package holdbox;

public interface Holdbox {
	/**
     * Returns true if the user can press the button to activate the holdbox
     * (once he does this, the holdbox can't be activated untill the death of the next piece)
     * 
     * @return true if the holdbox can be activated, false otherwise
     */
	public boolean canBeActivated();
	
	/**
     * Signals that the user can't press the button to activate the holdbox, so it sets the canBeActivated() to false
     * 
     */
	public void deactivateAccess();
	
	/**
     * Signals that the user can now press the button to activate the holdbox, so it sets the canBeActivated() to true
     * 
     */
	public void activateAccess();
	
	/**
     * Returns true if the holdbox is activated.
     * 
     * @return true if the holdbox has been activated, false otherwise
     */
	public boolean isActivated();
	
	/**
     * Signals the holdbox to deactivate, so it sets the isActivated() to false
     * 
     */
	public void deactivate();
	
	/**
     * Signals the holdbox to activate, so it sets the isActivated() to true
     * 
     */
	public void activate();
}
