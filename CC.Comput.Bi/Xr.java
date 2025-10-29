package CC.Encycloped.Abs.Org.Comput.Bi;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.Init_Nd;
import CC.COd.Finishd;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

public interface Xr extends Bi_Op_2$1
{
//	public static final Clas_Rap Class=Init_StRt(Xr.class);

	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true) default boolean Bool2$1(boolean A,boolean B){return false;}
	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true) default byte Byt2$1(byte A,byte B){return (byte)(A^B);}
	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true) default short Short2$1(short A,short B){return (short)(A^B);}
	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true) default int Int2$1(int A,int B){return A^B;}
	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true) default long Long2$1(long A,long B){return A^B;}

	Xr Inst=new Xr(){};

//	static{Init_Nd(Xr.class);}
}