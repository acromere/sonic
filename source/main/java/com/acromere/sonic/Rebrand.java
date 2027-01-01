package com.acromere.sonic;

import com.acromere.sonic.icon.SonicCandleIcon;
import com.acromere.xenon.Rebrandable;
import com.acromere.xenon.XenonProgram;

public class Rebrand implements Rebrandable {

	public void register( XenonProgram xenon ) {
		// Register rebranding resources like fonts, colors, and icons
		xenon.getIconLibrary().register( "soniccandle", new SonicCandleIcon() );
	}

	public void unregister( XenonProgram xenon) {
		xenon.getIconLibrary().unregister( "soniccandle", new SonicCandleIcon() );
	}

}
