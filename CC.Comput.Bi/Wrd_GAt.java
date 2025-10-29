package CC.Encycloped.Abs.Org.Comput.Bi;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.$.Q2$1.Bool2$1;
import CC.$.Q$Q.Prim$Bool;
import static CC.Encycloped.Abs.Org.Comput.Bi.Bit.Get_Bit_LFt;
import static CC.Encycloped.Abs.Org.Comput.Bi.Bit.Get_Bit_RIt;
import static java.lang.Float.floatToRawIntBits;
import static java.lang.Double.doubleToRawLongBits;

/**This class has to do w/ treating words as boolean lists.*/
public interface Wrd_GAt extends Prim$Bool
{
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default boolean ChR$Bool(char Wrd)
	{return Short$Bool((short)Wrd);}
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default boolean FlOt$Bool(float Wrd)
	{return Int$Bool(floatToRawIntBits(Wrd));}
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default boolean Dubl$Bool(double Wrd)
	{return Long$Bool(doubleToRawLongBits(Wrd));}

	interface Maskbl_Wrd_GAt extends Wrd_GAt
	{
		@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
		boolean Byt$Bool(byte Wrd,byte Bitg);
		@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
		boolean Short$Bool(short Wrd,short Bitg);
		@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
		boolean Int$Bool(int Wrd,int Bitg);
		@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
		boolean Long$Bool(long Wrd,long Bitg);
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default boolean ChR$Bool(char Wrd,short Bitg)
		{return Short$Bool((short)Wrd,Bitg);}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default boolean FlOt$Bool(float Wrd,int Bitg)
		{return Int$Bool(floatToRawIntBits(Wrd));}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default boolean Dubl$Bool(double Wrd,long Bitg)
		{return Long$Bool(doubleToRawLongBits(Wrd),Bitg);}
	}
	Maskbl_Wrd_GAt
		Or=new Maskbl_Wrd_GAt()
		{
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public boolean Bool1$1(boolean Wrd)
			{return Wrd;}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public boolean Byt$Bool(byte Wrd)
			{return Wrd!=0;}
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				public boolean Byt$Bool(byte Wrd,byte Bitg)
				{return Byt$Bool((byte)(Wrd&Bitg));}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public boolean Short$Bool(short Wrd)
			{return Wrd!=0;}
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				public boolean Short$Bool(short Wrd,short Bitg)
				{return Short$Bool((short)(Wrd&Bitg));}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public boolean Int$Bool(int Wrd)
			{return Wrd!=0;}
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				public boolean Int$Bool(int Wrd,int Bitg)
				{return Int$Bool(Wrd&Bitg);}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public boolean Long$Bool(long Wrd)
			{return Wrd!=0;}
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				public boolean Long$Bool(long Wrd,long Bitg)
				{return Long$Bool(Wrd&Bitg);}
		},
		Al=new Maskbl_Wrd_GAt()
		{
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public boolean Bool1$1(boolean Wrd)
			{return Wrd;}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public boolean Byt$Bool(byte Wrd)
			{return Wrd==-1;}
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				public boolean Byt$Bool(byte Wrd,byte Bitg)
				{return Byt$Bool((byte)(Wrd|~Bitg));}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public boolean Short$Bool(short Wrd)
			{return Wrd==-1;}
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				public boolean Short$Bool(short Wrd,short Bitg)
				{return Short$Bool((short)(Wrd|~Bitg));}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public boolean Int$Bool(int Wrd)
			{return Wrd==-1;}
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				public boolean Int$Bool(int Wrd,int Bitg)
				{return Int$Bool(Wrd|~Bitg);}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public boolean Long$Bool(long Wrd)
			{return Wrd==-1;}
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				public boolean Long$Bool(long Wrd,long Bitg)
				{return Long$Bool(Wrd|~Bitg);}
		},
		Xr=new Maskbl_Wrd_GAt()
		{
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public boolean Bool1$1(boolean Wrd)
			{return Wrd;}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public boolean Byt$Bool(byte Wrd)
			{return Int$Bool(Wrd);}
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				public boolean Byt$Bool(byte Wrd,byte Bitg)
				{return Byt$Bool((byte)(Wrd|~Bitg));}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public boolean Short$Bool(short Wrd)
			{return Int$Bool(Wrd);}
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				public boolean Short$Bool(short Wrd,short Bitg)
				{return Short$Bool((short)(Wrd|~Bitg));}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public boolean Int$Bool(int Wrd)
			{return Integer.bitCount(Wrd)==1;}
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				public boolean Int$Bool(int Wrd,int Bitg)
				{return Int$Bool(Wrd|~Bitg);}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public boolean Long$Bool(long Wrd)
			{return Long.bitCount(Wrd)==1;}
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				public boolean Long$Bool(long Wrd,long Bitg)
				{return Long$Bool(Wrd|~Bitg);}
		};

	static boolean Gap_Branch(byte Wrd,Bool2$1 Fun)
	{
		return Fun.Bool2$1(
			Fun.Bool2$1(
				Fun.Bool2$1(
					Get_Bit_RIt(Wrd,0),
					Get_Bit_RIt(Wrd,1)),
				Fun.Bool2$1(
					Get_Bit_RIt(Wrd,2),
					Get_Bit_RIt(Wrd,3))),
			Fun.Bool2$1(
				Fun.Bool2$1(
					Get_Bit_RIt(Wrd,4),
					Get_Bit_RIt(Wrd,5)),
				Fun.Bool2$1(
					Get_Bit_RIt(Wrd,6),
					Get_Bit_RIt(Wrd,7))));
	}
}