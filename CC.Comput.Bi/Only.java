package CC.Encycloped.Abs.Org.Comput.Bi;

import CC.COd.Finishd;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

/**DOF: 2,2=4.*/
public class Only extends Swich_Havr
{
	public boolean Invrt;

	public static boolean Only(boolean Of,boolean On)
	{return (!Of)&On;}
		public static boolean Only(boolean Of,boolean On,
			boolean Swich)
		{
			return Only(
				(!Swich)&Of,
				( Swich)&On);
		}
	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	public boolean Bool2$1(boolean A,boolean B)
	{return Only(A,B,Get_Swich())^Invrt;}

	@Finishd(Is_Finishd=true)
	public Only(boolean Swich,boolean Invrt)
	{
		super(Swich);
		this.Invrt=Invrt;
	}

	public static final Only
		Only_A=new Only(false,false),
		N_Only_A=new Only(false,true),
		Only_B=new Only(true,false),
		N_Only_B=new Only(true,true);
}