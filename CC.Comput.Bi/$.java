package CC.Encycloped.Abs.Org.Comput.Bi;

public class $
{
	//<editor-fold desc="Bool↔Byt">
	public static byte Bool$Byt(boolean Wrd)
	{return (byte)(Wrd?1:0);}
	public static boolean Byt$Bool(byte Wrd)
	{return (Wrd&0x01)!=0;}
	//</editor-fold>
	//<editor-fold desc="ChR↔Short">
	public static short ChR$Short(char Wrd)
	{return (short)(Wrd&0xFFFF);}
	public static char Short$ChR(short Wrd)
	{return (char)(Wrd&0xFFFF);}
	//</editor-fold>
	//<editor-fold desc="FlOt↔Int">
	public static int FlOt$Int(float Wrd)
	{return Float.floatToRawIntBits(Wrd);}
	public static float Int$FlOt(int Wrd)
	{return Float.intBitsToFloat(Wrd);}
	//</editor-fold>
	//<editor-fold desc="Dubl↔Long">
	public static long Dubl$Long(double Wrd)
	{return Double.doubleToRawLongBits(Wrd);}
	public static double Long$Dubl(long Wrd)
	{return Double.longBitsToDouble(Wrd);}
	//</editor-fold>
	/**
	public static Methg Prim_Conv_List=new Methg("Prim_Conv_List",new Purpose("Functions that convert primitives into another with same number of bytes."),
		Memory.class,"Bool$Byt",boolean.class,"Bool$Byt",
		Memory.class,"Byt$Bool",byte.class,"Byt$Bool",
		Memory.class,"ChR$Short",char.class,"ChR$Short",
		Memory.class,"Short$ChR",short.class,"Short$ChR",
		Float.class,"intBitsToFloat",int.class,"Int$FlOt",
		Float.class,"floatToRawIntBits",float.class,"FlOt$Int",
		Float.class,"floatToIntBits",float.class,"FlOt$Int_Unprecise",
		Double.class,"longBitsToDouble",long.class,"Long$Dubl",
		Double.class,"doubleToRawLongBits",double.class,"Dubl$Long",
		Double.class,"doubleToLongBits",double.class,"Dubl$Long_Unprecise",
		Memory.class,"Long$Point",long.class,"Long$Point",
		Memory.class,"Point$Long",Object.class,"Point$Long",
		Memory.class,"Dubl$Point",double.class,"Dubl$Point",
		Memory.class,"Point$Dubl",Object.class,"Point$Dubll");/**/
}