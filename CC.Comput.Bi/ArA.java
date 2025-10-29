package CC.Encycloped.Abs.Org.Comput.Bi;

import CC.COd.Finishd;

public class ArA
{
	@Finishd(Is_Finishd=false)
	public static void To_Bool_ArA(byte Wrd,boolean[] Rsult)
	{
		for(int IndX=0;
			IndX<8;
			IndX+=1)
		{Rsult[IndX]=(Wrd&(1<<(7-IndX)))!=0;}
	}
	@Finishd(Is_Finishd=false)
	public static boolean[] To_Bool_ArA(byte Wrd)
	{
		boolean[] Rsult=new boolean[8];
		To_Bool_ArA(Wrd,Rsult);

		return Rsult;
	}
	@Finishd(Is_Finishd=false)
	public static void To_Bool_ArA(short Wrd,boolean[] Rsult)
	{
		for(int IndX=0;
			IndX<16;
			IndX+=1)
		{Rsult[IndX]=(Wrd&(1<<(15-IndX)))!=0;}
	}
	@Finishd(Is_Finishd=false)
	public static boolean[] To_Bool_ArA(short Wrd)
	{
		boolean[] Rsult=new boolean[16];
		To_Bool_ArA(Wrd,Rsult);

		return Rsult;
	}
	@Finishd(Is_Finishd=false)
	public static void To_Bool_ArA(int Wrd,boolean[] Rsult)
	{
		for(int IndX=0;
			IndX<32;
			IndX+=1)
		{Rsult[IndX]=(Wrd&(1<<(31-IndX)))!=0;}
	}
	@Finishd(Is_Finishd=false)
	public static boolean[] To_Bool_ArA(int Wrd)
	{
		boolean[] Rsult=new boolean[32];
		To_Bool_ArA(Wrd,Rsult);

		return Rsult;
	}
	@Finishd(Is_Finishd=false)
	public static void To_Bool_ArA(long Wrd,boolean[] Rsult)
	{
		for(int IndX=0;
			IndX<64;
			IndX+=1)
		{Rsult[IndX]=(Wrd&(1L<<(63-IndX)))!=0;}
	}
	@Finishd(Is_Finishd=false)
	public static boolean[] To_Bool_ArA(long Wrd)
	{
		boolean[] Rsult=new boolean[64];
		To_Bool_ArA(Wrd,Rsult);

		return Rsult;
	}
}