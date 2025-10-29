package CC.Encycloped.Abs.Org.Comput.Bi;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.COd.Finishd;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import static CC.Util.Prim.Primitive.Prim_Num.A;

public interface No extends Bi_Op_1$1
{
	/*
	public static final Clas_Rap Class=Init_StRt(No.class,
		Clas_Rap.class);
	/*Dep ?done*/

	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true) default boolean Bool1$1(boolean A){return !A;}
	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true) default byte Byt1$1(byte A){return (byte)~A;}
	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true) default short Short1$1(short A){return (short)~A;}
	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true) default int Int1$1(int A){return ~A;}
	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true) default long Long1$1(long A){return ~A;}

//	static{Init_Nd(No.class);}
}