package CC.Encycloped.Abs.Org.Comput.Bi;

import CC.COd.Finishd;

public class Rvrs_Segmnt
{
	@Finishd(Is_Finishd=false)
	public static byte Rvrs_Segmnt(byte Wrd,int N)
	{
		byte Rsult=0;
		for(int IndX=0;
			IndX<8;
			IndX+=N)
		{Rsult|=Rvrs((byte)((Wrd>>IndX)&((1<<N)-1)),N)<<IndX;}

		return Rsult;
	}
	@Finishd(Is_Finishd=false)
	public static byte Rvrs(byte Wrd,int N)
	{
		byte Rsult=0;
		for(int IndX=0;
			IndX<N;
			IndX+=1)
		{Rsult|=((Wrd>>IndX)&1)<<(N-1-IndX);}

		return Rsult;
	}
	@Finishd(Is_Finishd=false)
	public static short Rvrs_Segmnt(short Wrd,int N)
	{
		short Rsult=0;
		for(int IndX=0;
			IndX<16;
			IndX+=N)
		{Rsult|=Rvrs((short)((Wrd>>IndX)&((1<<N)-1)),N)<<IndX;}

		return Rsult;
	}
	@Finishd(Is_Finishd=false)
	public static short Rvrs(short Wrd,int N)
	{
		short Rsult=0;
		for(int IndX=0;
			IndX<N;
			IndX+=1)
		{Rsult|=((Wrd>>IndX)&1)<<(N-1-IndX);}

		return Rsult;
	}
	@Finishd(Is_Finishd=false)
	public static int Rvrs_Segmnt(int Wrd,int N)
	{
		int Rsult=0;
		for(int IndX=0;
			IndX<32;
			IndX+=N)
		{Rsult|=Rvrs((Wrd>>IndX)&((1<<N)-1),N)<<IndX;}

		return Rsult;
	}
	@Finishd(Is_Finishd=false)
	private static int Rvrs(int ValU,int N)
	{
		int Rsult=0;
		for(int IndX=0;
			IndX<N;
			IndX+=1)
		{Rsult|=((ValU>>IndX)&1)<<(N-1-IndX);}

		return Rsult;
	}
	@Finishd(Is_Finishd=false)
	public static long Rvrs_Segmnt(long Wrd,int N)
	{
		long Rsult=0;
		for(int IndX=0;
			IndX<64;
			IndX+=N)
		{Rsult|=Rvrs((Wrd>>IndX)&((1L<<N)-1),N)<<IndX;}

		return Rsult;
	}
	@Finishd(Is_Finishd=false)
	private static long Rvrs(long Wrd,int N)
	{
		long Rsult=0;
		for(int IndX=0;
			IndX<N;
			IndX+=1)
		{Rsult|=((Wrd>>IndX)&1)<<(N-1-IndX);}

		return Rsult;
	}
	//</editor-fold>
}