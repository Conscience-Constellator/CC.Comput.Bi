package CC.Encycloped.Abs.Org.Comput.Bi;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;
import static CC.Encycloped.Abs.Org.Comput.Bi.MultiplXr.MultiplX;

public class AB_Invrtbl extends Swich_Havr
{
	@Finishd(Is_Finishd=true)
	private boolean Invrt;
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		protected void Set_Invrtd(boolean Is)
		{Invrt=Is;}

	public static boolean P(boolean Swich,
		boolean A,boolean B,
		boolean Invrt)
	{return MultiplX(Swich,A,B)^Invrt;}
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public boolean Bool2$1(boolean A,boolean B)
	{return P(Get_Swich(),A,B,Invrt);}

	@Finishd(Is_Finishd=true)
	public AB_Invrtbl(boolean Swich,boolean Invrt)
	{
		super(Swich);
		this.Invrt=Invrt;
	}

	@Finishd(Is_Finishd=true)
	public static final AB_Invrtbl
		A=new AB_Invrtbl(false,false),
		NA=new AB_Invrtbl(false,true),
		B=new AB_Invrtbl(true,false),
		NB=new AB_Invrtbl(true,true);

	@Finishd(Is_Finishd=true)
	public static
		class Mutbl_AB_Invrtbl
		extends AB_Invrtbl
	{
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public void Set_Swich(boolean Swich)
		{super.Set_Swich(Swich);}
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public void Set_Invrtd(boolean Is)
		{super.Set_Invrtd(Is);}

		@Finishd(Is_Finishd=true)
		public Mutbl_AB_Invrtbl(boolean Swich,boolean Invrt)
		{super(Swich,Invrt);}
	}
}