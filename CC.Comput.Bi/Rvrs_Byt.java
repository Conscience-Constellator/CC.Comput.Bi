package CC.Encycloped.Abs.Org.Comput.Bi;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Met.Methg;
//import CC.Encycloped.Concept.Solut.Purpose;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Meth_Rap.Try_Get_Meth;
import CC.COd.Finishd;
import CC.COd.Neds_Ovrid;

import static CC.COd.Neds_Ovrid.Ok;
import static java.lang.Double.doubleToRawLongBits;
import static java.lang.Double.longBitsToDouble;
import static java.lang.Float.floatToRawIntBits;
import static java.lang.Float.intBitsToFloat;
import static java.lang.Character.reverseBytes;
import static java.lang.Short.reverseBytes;
import static java.lang.Integer.reverseBytes;
import static java.lang.Long.reverseBytes;

public interface Rvrs_Byt extends Bi_Op_1$1
{
	/*
	public static final Clas_Rap Class=Init_StRt(Rev_Byt.class,
		Clas_Rap.class);
	/*Dep ?done*/

	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true) default boolean Bool1$1(boolean Boolean){return Boolean;}
	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true) default byte Byt1$1(byte Num){return Num;}
	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true) default short Short1$1(short Num){return reverseBytes(Num);}
	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true) default int Int1$1(int Num){return reverseBytes(Num);}
	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true) default long Long1$1(long Num){return reverseBytes(Num);}

//	public static Methg Rev_Byt_List=new Methg("Rev_Byt_List",new Purpose("Reverse byte order."),
//		Bi.class,"Rev",byte.class,"Byte",
//		Short.class,"reverseBytes",short.class,"Short",
//		Integer.class,"reverseBytes",int.class,"Int",
//		Long.class,"reverseBytes",long.class,"Long");

//	static{Init_Nd(Rev_Byt.class);}
}