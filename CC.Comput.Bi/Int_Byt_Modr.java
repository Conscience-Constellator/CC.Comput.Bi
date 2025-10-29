package CC.Encycloped.Abs.Org.Comput.Bi;

import CC.$.Q$Q.Int1$1;

public abstract class Int_Byt_Modr implements Int1$1
{
	public Int1$1 Mod;

	public Int_Byt_Modr(Int1$1 Mod)
	{this.Mod=Mod;}

	public static int Get_Byt0_As_Int(int Int)
	{return (Int>>24)&0xFF;}
		public static byte Get_Byt0(int Int)
		{return (byte)Get_Byt0_As_Int(Int);}
	public static int Set_Byt0(int Int,byte Byt)
	{
		return (Int&0x00FFFFFF)|
			  ((Byt&0xFF)<<24);
	}
		public static int Set_Byt0(int Int,int Byt)
		{return Set_Byt0(Int,(byte)Byt);}
	public static int Mod_Byt0(int Int,Int1$1 Mod)
	{return Set_Byt0(Int,Mod.Int1$1(Get_Byt0_As_Int(Int)));}
	public static int Get_Byt1_As_Int(int Int)
	{return (Int>>16)&0xFF;}
		public static byte Get_Byt1(int Int)
		{return (byte)Get_Byt1_As_Int(Int);}
	public static int Set_Byt1(int Int,byte Byt)
	{
		return (Int&0xFF00FFFF)|
			  ((Byt&0xFF)<<16);
	}
		public static int Set_Byt1(int Int,int Byt)
		{return Set_Byt1(Int,(byte)Byt);}
	public static int Mod_Byt1(int Int,Int1$1 Mod)
	{return Set_Byt1(Int,Mod.Int1$1(Get_Byt1_As_Int(Int)));}
	public static int Get_Byt2_As_Int(int Int)
	{return (Int>>8)&0xFF;}
		public static byte Get_Byt2(int Int)
		{return (byte)Get_Byt2_As_Int(Int);}
	public static int Set_Byt2(int Int,byte Byt)
	{
		return (Int&0xFFFF00FF)|
			  ((Byt&0xFF)<<8);
	}
		public static int Set_Byt2(int Int,int Byt)
		{return Set_Byt2(Int,(byte)Byt);}
	public static int Mod_Byt2(int Int,Int1$1 Mod)
	{return Set_Byt2(Int,Mod.Int1$1(Get_Byt2_As_Int(Int)));}
	public static int Get_Byt3_As_Int(int Int)
	{return Int&0xFF;}
		public static byte Get_Byt3(int Int)
		{return (byte)Get_Byt3_As_Int(Int);}
	public static int Set_Byt3(int Int,byte Byt)
	{
		return (Int&0xFFFFFF00)|
				Byt&0xFF;
	}
		public static int Set_Byt3(int Int,int Byt)
		{return Set_Byt3(Int,(byte)Byt);}
	public static int Mod_Byt3(int Int,Int1$1 Mod)
	{return Set_Byt3(Int,Mod.Int1$1(Get_Byt3_As_Int(Int)));}

	public static int ABCD$Int(int A,int B,
							   int C,int D)
	{
		return ((A&0xFF)<<24)|((B&0xFF)<<16)|
			   ((C&0xFF)<<8 )| (D&0xFF)		;
	}
	public static int ABCD$Int(
		int[] ABCD)
	{
		return ABCD$Int(ABCD[0],
						ABCD[1],
						ABCD[2],
						ABCD[3]);
	}
		public static int ABCD$Int(byte A,byte B,
								   byte C,byte D)
		{
			return ABCD$Int(A&0xFF,B&0xFF,
							C&0xFF,D&0xFF);
		}
		public static int ABCD$Int(byte[] ABCD)
		{
			return ABCD$Int(ABCD[0],
							ABCD[1],
							ABCD[2],
							ABCD[3]);
		}
}
