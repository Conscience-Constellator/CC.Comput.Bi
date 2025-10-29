package CC.Encycloped.Abs.Org.Comput.Bi;

import CC.$.Q2$1.Bool2$1;
import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

public abstract class Swich_Havr implements Bool2$1
{
	private boolean Swich;
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final boolean Get_Swich()
		{return Swich;}
		@Lin_DclAr @Neds_Ovrid(NEds=Known_REson) @Finishd(Is_Finishd=true)
		protected void Set_Swich(boolean Swich)
		{this.Swich=Swich;}

	@Finishd(Is_Finishd=true)
	public Swich_Havr(boolean Swich)
	{Set_Swich(Swich);}
}