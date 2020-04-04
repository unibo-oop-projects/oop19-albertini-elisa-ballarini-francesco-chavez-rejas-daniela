package holdbox;

public class HoldboxImpl implements Holdbox {
	private boolean commandAccess;
	private boolean status;
	
	public HoldboxImpl() {
		this.commandAccess=true;
		this.status=false;
	}
	
	@Override
	public boolean canBeActivated() {
		return this.commandAccess;
	}

	@Override
	public void deactivateAccess() {
		this.commandAccess=false;
	}

	@Override
	public void activateAccess() {
		this.commandAccess=true;
	}

	@Override
	public boolean isActivated() {
		return this.status;
	}

	@Override
	public void deactivate() {
		this.status=false;
	}

	@Override
	public void activate() {
		this.status=true;
	}

}
