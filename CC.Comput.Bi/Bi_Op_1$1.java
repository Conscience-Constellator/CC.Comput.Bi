package CC.Encycloped.Abs.Org.Comput.Bi;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.COd.Finishd;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.Util.Op_1$1;
import static CC.Encycloped.Abs.Org.Comput.Bi.$.*;
import static CC.Encycloped.Abs.Org.Comput.Bi.Bit.Bool1$1;
import static java.lang.Double.doubleToRawLongBits;
import static java.lang.Double.longBitsToDouble;
import static java.lang.Float.floatToRawIntBits;
import static java.lang.Float.intBitsToFloat;

public
	interface Bi_Op_1$1
	extends Op_1$1
{
//	public static final Clas_Rap Class=Init_StRt(Un_Op.class);

	default byte Op_$Byt(boolean A)
	{return Bool$Byt(Bool1$1(A));}
	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default byte Byt1$1(byte A)
	{return Bit.Bool1$1(A,this);}
	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default char ChR1$1(char A)
	{return (char)Short1$1((short)A);}
	default short Short1$1(short A)
	{return Bit.Bool1$1(A,this);}
	default int Int1$1(int A)
	{return Bit.Bool1$1(A,this);}
	default long Long1$1(long A)
	{return Bit.Bool1$1(A,this);}
	default float FlOt1$1(float Wrd)
	{return intBitsToFloat(Int1$1(floatToRawIntBits(Wrd)));}
	default double Dubl1$1(double A)
	{return longBitsToDouble(Long1$1(doubleToRawLongBits(A)));}

//	static{Init_Nd(Un_Op.class);}
}