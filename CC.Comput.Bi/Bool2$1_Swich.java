package CC.Encycloped.Abs.Org.Comput.Bi;

import CC.$.Trakg_Havr;
import CC.$.Q2$1.Bool2$1;
import CC.$.Q3$1.Bool3$1;
import static CC.Encycloped.Abs.Org.Comput.Bi.MultiplXr.MultiplX;

public class Bool2$1_Swich
	extends Trakg_Havr<Bool2$1>
	implements Bool3$1
{
	public static boolean Swich(boolean Swich,Bool2$1 Fun0,Bool2$1 Fun1,
		boolean A,boolean B)
	{
		return MultiplX(Swich,
			Fun0.Bool2$1(A,B),
			Fun1.Bool2$1(A,B));
	}
	public boolean Bool3$1(boolean A,boolean B,boolean C)
	{return Swich(C,this.Trak_A,this.Trak_B,A,B);}

	public Bool2$1_Swich(Bool2$1 A,Bool2$1 B)
	{super(A,B);}
}