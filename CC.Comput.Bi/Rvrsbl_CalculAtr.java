package CC.Encycloped.Abs.Org.Comput.Bi;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.$.Q2$1.Bool2$1;

@Finishd(Is_Finishd=true)
public abstract class Rvrsbl_CalculAtr
{
	@Finishd(Is_Finishd=true)
	private int Out_Num;

	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	public abstract void Rvrs(Bool2$1 Fun,
		boolean A,boolean B,
		boolean[] Out);
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final boolean[] Rvrs(Bool2$1 Fun,
			boolean A,boolean B)
		{
			boolean[] Out=new boolean[Out_Num];

			Rvrs(Fun,A,B,Out);

			return Out;
		}

	@Finishd(Is_Finishd=true)
	public Rvrsbl_CalculAtr(int Out_Num)
	{this.Out_Num=Out_Num;}
}