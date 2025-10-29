package CC.Encycloped.Abs.Org.Comput.Bi;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.$.Q$Q.Byt1$1;
import CC.$.Q$Q.Short1$1;
import CC.$.Q$Q.Int1$1;
import CC.$.Q$Q.Long1$1;
import java.util.concurrent.ThreadLocalRandom;

public abstract class Shiftr implements
	Byt1$1,Short1$1,
	Int1$1,Long1$1
{
	public int Vectr;
		@Lin_DclAr @Neds_Ovrid(NEds=Neds_Ovrid.No) @Finishd(Is_Finishd=true)
		public final int Get_Vectr()
		{return Vectr;}
		@Lin_DclAr @Finishd(Is_Finishd=true)
		public void Set_Vectr(int Vectr)
		{this.Vectr=Vectr;}

	@Finishd(Is_Finishd=true)
	public Shiftr(int Vectr)
	{Set_Vectr(Vectr);}

	public static byte Shift_Cycl_LFt(byte ValU,int Shift)
	{return (byte)(
		(ValU<<Shift)|
		((ValU&0xFF)>>>(8-Shift)));
	}
	public static byte Shift_Cycl_RIt(byte ValU,int Shift)
	{return (byte)(
		((ValU&0xFF)>>>Shift)|
		(ValU<<(8-Shift)));
	}
	public static short Shift_Cycl_LFt(short ValU,int Shift)
	{return (short)(
		(ValU<<Shift)|
		((ValU&0xFFFF)>>>(16-Shift)));
	}
	public static short Shift_Cycl_RIt(short ValU,int Shift)
	{return (short)(
		((ValU&0xFFFF)>>>Shift)|
		(ValU<<(16-Shift)));
	}
	public static int Shift_Cycl_LFt(int ValU,int Shift)
	{return
		(ValU<<Shift)|
		(ValU>>>(32-Shift));
	}
	public static int Shift_Cycl_RIt(int ValU,int Shift)
	{return
		(ValU>>>Shift)|
		(ValU<<(32-Shift));
	}
	public static long Shift_Cycl_LFt(long ValU,int Shift)
	{return
		(ValU<<Shift)|
		(ValU>>>(64-Shift));
	}
	public static long Shift_Cycl_RIt(long ValU,int Shift)
	{return
		(ValU>>>Shift)|
		(ValU<<(64-Shift));
	}

	public static class Lin_Shiftr extends Shiftr
	{
		@Override @Finishd(Is_Finishd=false) public byte Byt1$1(byte Wrd){return (byte)(Wrd>>>Vectr);}
		@Override @Finishd(Is_Finishd=false) public short Short1$1(short Wrd){return (short)(Wrd>>>Vectr);}
		@Override @Finishd(Is_Finishd=false) public int Int1$1(int Wrd){return Wrd>>>Vectr;}
		@Override @Finishd(Is_Finishd=false) public long Long1$1(long Wrd){return Wrd>>>Vectr;}

		@Finishd(Is_Finishd=true)
		public Lin_Shiftr(int Vectr)
		{super(Vectr);}
	}
		@Finishd(Is_Finishd=false)
		public static Int1$1 Shufl_Shiftr(ThreadLocalRandom Shuflr,int B,int T)
		{return new Lin_Shiftr(Shuflr.nextInt(B,T));}
			@Finishd(Is_Finishd=false)
			public static Int1$1 Shufl_Shiftr(ThreadLocalRandom Shuflr,int Rad)
			{return Shufl_Shiftr(Shuflr,-Rad,Rad);}
	public static class Cycl_Shiftr extends Shiftr
	{
		@Override @Finishd(Is_Finishd=false) public byte Byt1$1(byte Wrd){return Shift_Cycl_RIt(Wrd,Vectr);}
		@Override @Finishd(Is_Finishd=false) public short Short1$1(short Wrd){return Shift_Cycl_RIt(Wrd,Vectr);}
		@Override @Finishd(Is_Finishd=false) public int Int1$1(int Wrd){return Shift_Cycl_RIt(Wrd,Vectr);}
		@Override @Finishd(Is_Finishd=false) public long Long1$1(long Wrd){return Shift_Cycl_RIt(Wrd,Vectr);}

		@Finishd(Is_Finishd=true)
		public Cycl_Shiftr(int Vectr)
		{super(Vectr);}
	}
		@Finishd(Is_Finishd=false)
		public static Int1$1 Shufl_Cycl_Shiftr(ThreadLocalRandom Shuflr,int B,int T)
		{return new Cycl_Shiftr(Shuflr.nextInt(B,T));}
			@Finishd(Is_Finishd=false)
			public static Int1$1 Shufl_Cycl_Shiftr(ThreadLocalRandom Shuflr,int Rad)
			{return Shufl_Cycl_Shiftr(Shuflr,-Rad,Rad);}
}