package CC.Encycloped.Abs.Org.Comput.Bi;

import CC.$.Q$Q.Long1$1;

public class Long_Byt_Modr
{
	public Long1$1 Mod;

	public Long_Byt_Modr(Long1$1 Mod)
	{this.Mod=Mod;}

	public static long Get_Byt0_Long(long Long)
	{return (Long>>56)&0xFF;}
		public static byte Get_Byt0(long Long)
		{return (byte)Get_Byt0_Long(Long);}
	public static long Set_Byt0(long Long,byte Byt)
	{
		return
			(Long&0x00FFFFFFFFFFFFFFL)|
			((Byt&0xFF)<<56);
	}
		public static long Set_Byt0(long Long,long Byt)
		{return Set_Byt0(Long,(byte)Byt);}
	public static long Mod_Byt0(long Long,Long1$1 Mod)
	{return Set_Byt0(Long,Mod.Long1$1(Get_Byt0_Long(Long)));}
	public static long Get_Byt1_Long(long Long)
	{return (Long>>48)&0xFF;}
		public static byte Get_Byt1(long Long)
		{return (byte)Get_Byt1_Long(Long);}
	public static long Set_Byt1(long Long,byte Byt)
	{
		return
			(Long&0xFF00FFFFFFFFFFFFL)|
			((Byt&0xFF)<<48);
	}
		public static long Set_Byt1(long Long,long Byt)
		{return Set_Byt1(Long,(byte)Byt);}
	public static long Mod_Byt1(long Long,Long1$1 Mod)
	{return Set_Byt1(Long,Mod.Long1$1(Get_Byt1_Long(Long)));}
	public static long Get_Byt2_Long(long Long)
	{return (Long>>40)&0xFF;}
		public static byte Get_Byt2(long Long)
		{return (byte)Get_Byt2_Long(Long);}
	public static long Set_Byt2(long Long,byte Byt)
	{
		return
			(Long&0xFFFF00FFFFFFFFFFL)|
			((Byt&0xFF)<<40);
	}
		public static long Set_Byt2(long Long,long Byt)
		{return Set_Byt2(Long,(byte)Byt);}
	public static long Mod_Byt2(long Long,Long1$1 Mod)
	{return Set_Byt2(Long,Mod.Long1$1(Get_Byt2_Long(Long)));}
	public static long Get_Byt3_Long(long Long)
	{return (Long>>32)&0xFF;}
		public static byte Get_Byt3(long Long)
		{return (byte)Get_Byt3_Long(Long);}
	public static long Set_Byt3(long Long,byte Byt)
	{
		return
			(Long&0xFFFFFF00FFFFFFFFL)|
			((Byt&0xFF)<<32);
	}
		public static long Set_Byt3(long Long,long Byt)
		{return Set_Byt3(Long,(byte)Byt);}
	public static long Mod_Byt3(long Long,Long1$1 Mod)
	{return Set_Byt3(Long,Mod.Long1$1(Get_Byt3_Long(Long)));}
	public static long Get_Byt4_Long(long Long)
	{return (Long>>24)&0xFF;}
		public static byte Get_Byt4(long Long)
		{return (byte)Get_Byt4_Long(Long);}
	public static long Set_Byt4(long Long,byte Byt)
	{
		return
			(Long&0xFFFFFFFF00FFFFFFL)|
			((Byt&0xFF)<<24);
	}
		public static long Set_Byt4(long Long,long Byt)
		{return Set_Byt4(Long,(byte)Byt);}
	public static long Mod_Byt4(long Long,Long1$1 Mod)
	{return Set_Byt4(Long,Mod.Long1$1(Get_Byt4_Long(Long)));}
	public static long Get_Byt5_Long(long Long)
	{return (Long>>16)&0xFF;}
		public static byte Get_Byt5(long Long)
		{return (byte)Get_Byt5_Long(Long);}
	public static long Set_Byt5(long Long,byte Byt)
	{
		return
			(Long&0xFFFFFFFFFF00FFFFL)|
			((Byt&0xFF)<<16);
	}
		public static long Set_Byt5(long Long,long Byt)
		{return Set_Byt5(Long,(byte)Byt);}
	public static long Mod_Byt5(long Long,Long1$1 Mod)
	{return Set_Byt5(Long,Mod.Long1$1(Get_Byt5_Long(Long)));}
	public static long Get_Byt6_Long(long Long)
	{return (Long>>8)&0xFF;}
		public static byte Get_Byt6(long Long)
		{return (byte)Get_Byt6_Long(Long);}
	public static long Set_Byt6(long Long,byte Byt)
	{
		return
			(Long&0xFFFFFFFFFFFF00FFL)|
			((Byt&0xFF)<<8);
	}
		public static long Set_Byt6(long Long,long Byt)
		{return Set_Byt6(Long,(byte)Byt);}
	public static long Mod_Byt6(long Long,Long1$1 Mod)
	{return Set_Byt6(Long,Mod.Long1$1(Get_Byt6_Long(Long)));}
	public static long Get_Byt7_Long(long Long)
	{return Long&0xFF;}
		public static byte Get_Byt7(long Long)
		{return (byte)Get_Byt7_Long(Long);}
	public static long Set_Byt7(long Long,byte Byt)
	{
		return
			(Long&0xFFFFFFFFFFFFFF00L)|
			(Byt&0xFF);
	}
		public static long Set_Byt7(long Long,long Byt)
		{return Set_Byt7(Long,(byte)Byt);}
	public static long Mod_Byt7(long Long,Long1$1 Mod)
	{return Set_Byt7(Long,Mod.Long1$1(Get_Byt7_Long(Long)));}
	public static long Long_From_ABCDEFGH(
		long A,long B,
		long C,long D,
		long E,long F,
		long G,long H)
	{
		return
			((A&0xFF)<<56)|((B&0xFF)<<48)|
			((C&0xFF)<<40)|((D&0xFF)<<32)|
			((E&0xFF)<<24)|((F&0xFF)<<16)|
			((G&0xFF)<<8)|(H&0xFF);
	}
		public static long Long_From_ABCDEFGH(
			byte A,byte B,
			byte C,byte D,
			byte E,byte F,
			byte G,byte H)
		{
			return Long_From_ABCDEFGH(
				A&0xFF,B&0xFF,
				C&0xFF,D&0xFF,
				E&0xFF,F&0xFF,
				G&0xFF,H&0xFF);
		}
}