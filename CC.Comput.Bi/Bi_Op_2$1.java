package CC.Encycloped.Abs.Org.Comput.Bi;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.COd.Finishd;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.Util.Op_2$1;
import static java.lang.Double.doubleToRawLongBits;
import static java.lang.Double.longBitsToDouble;
import static java.lang.Float.floatToRawIntBits;
import static java.lang.Float.intBitsToFloat;

public
	interface Bi_Op_2$1
	extends Op_2$1
{
	/*
	public static final Clas_Rap Class=Init_StRt(Bi_Op_2$1.class,
		Clas_Rap.class);
	/*Dep ?done*/

	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default char ChR2$1(char A,char B)
	{return (char)Short2$1((short)A,(short)B);}
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default float FlOt2$1(float A,float B)
	{
		return
			intBitsToFloat(Int2$1(
			floatToRawIntBits(A),
			floatToRawIntBits(B)));
	}
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default double Dubl2$1(double A,double B)
	{
		return
			longBitsToDouble(Long2$1(
			doubleToRawLongBits(A),
			doubleToRawLongBits(B)));
	}

//	static{Init_Nd(Bi_Op_2$1.class);}
}