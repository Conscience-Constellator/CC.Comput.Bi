package CC.Encycloped.Abs.Org.Comput.Bi;

import CC.COd.Finishd;

public class Swap
{
	//<editor-fold desc="LSB">
	@Finishd(Is_Finishd=false)
	public static byte Swap(byte Wrd)
	{
		return (byte)(
			((Wrd&0b01)<<1)|
			((Wrd&0b10)>>1));
	}
	@Finishd(Is_Finishd=false)
	public static short Swap(short Wrd)
	{
		return (short)(
			((Wrd&0b01)<<1)|
			((Wrd&0b10)>>1));
	}
	@Finishd(Is_Finishd=false)
	public static int Swap(int Wrd)
	{
		return
			((Wrd&0b01)<<1)|
			((Wrd&0b10)>>1);
	}
	@Finishd(Is_Finishd=false)
	public static long Swap(long Wrd)
	{
		return
			((Wrd&0b01)<<1)|
			((Wrd&0b10)>>1);
	}
	//</editor-fold>
	public int Swap_PArg(int Wrd,int Swap)
	{
		return
			((Wrd&(Swap   ))>>1)|
			((Wrd&(Swap>>1))<<1);
	}
}