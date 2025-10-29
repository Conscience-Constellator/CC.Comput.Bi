package CC.Encycloped.Abs.Org.Comput.Bi;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.$.Q2$1.Bool2$1;

public class Absolut implements Bool2$1
{
	public boolean Absolut,Invrt;
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public boolean Bool2$1(boolean A,boolean B)
	{
		return (
			(A^Absolut)|
			(B^Absolut));
	}

	public Absolut(boolean Absolut,boolean Invrt)
	{
		this.Absolut=Absolut;
		this.Invrt=Invrt;
	}
}