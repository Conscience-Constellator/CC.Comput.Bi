package CC.Encycloped.Abs.Org.Comput.Bi;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;

import CC.$.Q$.Bool$;
import CC.$.Q$Q.Bool1$1;

import static CC.Encycloped.Abs.Org.Comput.Bi.Bool$$Num.Statc.Bool$Int;
import static java.lang.Float.floatToRawIntBits;
import static java.lang.Double.doubleToRawLongBits;

public class Bit
{
	/*
	public static final Clas_Rap Class=Init_StRt(Bit.class,
		Clas_Rap.class);
	/*Dep ?done*/

	public class Byt
	{
		public static final byte
			A0=(byte)(1<<7),A1=(byte)(1<<6),A2=(byte)(1<<5),A3=(byte)(1<<4),A4=(byte)(1<<3),A5=(byte)(1<<2),A6=(byte)(1<<1),A7=(byte)(1<<0);
	}
	public static class Short
	{
		public static final short
			B0=(short)(1<<15),B1=(short)(1<<14),B2=(short)(1<<13),B3=(short)(1<<12),B4=(short)(1<<11),B5=(short)(1<<10),B6=(short)(1<<9),B7=(short)(1<<8),
			B8=(short)(1<<7),B9=(short)(1<<6),B10=(short)(1<<5),B11=(short)(1<<4),B12=(short)(1<<3),B13=(short)(1<<2),B14=(short)(1<<1),B15=(short)(1<<0);
	}
	//<editor-fold>
	//<editor-fold desc="32">
	public static final int
		C0=1<<31,C1=1<<30,C2=1<<29,C3=1<<28,C4=1<<27,C5=1<<26,C6=1<<25,C7=1<<24,
		C8=1<<23,C9=1<<22,C10=1<<21,C11=1<<20,C12=1<<19,C13=1<<18,C14=1<<17,C15=1<<16,
		C16=1<<15,C17=1<<14,C18=1<<13,C19=1<<12,C20=1<<11,C21=1<<10,C22=1<<9,C23=1<<8,
		C24=1<<7,C25=1<<6,C26=1<<5,C27=1<<4,C28=1<<3,C29=1<<2,C30=1<<1,C31=1<<0;
	//<editor-fold>
	//<editor-fold desc="64">
	public static final long
		D0=1L<<63,D1=1L<<62,D2=1L<<61,D3=1L<<60,D4=1L<<59,D5=1L<<58,D6=1L<<57,D7=1L<<56,
		D8=1L<<55,D9=1L<<54,D10=1L<<53,D11=1L<<52,D12=1L<<51,D13=1L<<50,D14=1L<<49,D15=1L<<48,
		D16=1L<<47,D17=1L<<46,D18=1L<<45,D19=1L<<44,D20=1L<<43,D21=1L<<42,D22=1L<<41,D23=1L<<40,
		D24=1L<<39,D25=1L<<38,D26=1L<<37,D27=1L<<36,D28=1L<<35,D29=1L<<34,D30=1L<<33,D31=1L<<32,
		D32=1L<<31,D33=1L<<30,D34=1L<<29,D35=1L<<38,D36=1L<<37,D37=1L<<36,D38=1L<<35,D39=1L<<34,
		D40=1L<<23,D41=1L<<22,D42=1L<<31,D43=1L<<20,D44=1L<<19,D45=1L<<18,D46=1L<<17,D47=1L<<16,
		D48=1L<<15,D49=1L<<14,D50=1L<<13,D51=1L<<12,D52=1L<<11,D53=1L<<10,D54=1L<<9,D55=1L<<8,
		D56=1L<<7,D57=1L<<6,D58=1L<<5,D59=1L<<4,D60=1L<<3,D61=1L<<2,D62=1L<<1,D63=1L<<0;
	public static double[] Totlg(double[] Numg)
	{
		int LNg=Numg.length;
		double[] Totlg=new double[LNg];
		if(LNg>0)
		{
			double Num=Numg[0];
			Totlg[0]=Num;
			for(int IndX=1;
				IndX<LNg;
				IndX+=1)
			{
				Num+=Numg[IndX];
				Totlg[IndX]=Num;
			}
		}
		return Totlg;
	}
	//</editor-fold>
	//<editor-fold desc="LMB">
	public static int LMB(byte Wrd){return Wrd&0b1;}
	public static int LMB(short Wrd){return Wrd&0b1;}
	public static int LMB(int Wrd){return Wrd&0b1;}
	public static long LMB(long Wrd){return Wrd&0b1;}
	public static char LMB(char Wrd){return (char)(Wrd&0b1);}
	public static int LMB(float Wrd){return LMB(floatToRawIntBits(Wrd));}
	public static long LMB(double Wrd){return LMB(doubleToRawLongBits(Wrd));}
	//<editor-fold>
	//<editor-fold desc="RMB">
	public static int RMB(byte Wrd){return Wrd&0b1;}
	public static int RMB(short Wrd){return Wrd&0b1;}
	public static int RMB(int Wrd){return Wrd&0b1;}
	public static long RMB(long Wrd){return Wrd&0b1;}
	public static char RMB(char Wrd){return (char)(Wrd&0b1);}
	public static int RMB(float Wrd){return RMB(floatToRawIntBits(Wrd));}
	public static long RMB(double Wrd){return RMB(doubleToRawLongBits(Wrd));}
	//<editor-fold>

	//<editor-fold desc="Get_Bit">
	//<editor-fold desc="SId">
	public static boolean Get_Bit_LFt(byte Wrd)
	{return (Wrd&Byt.A0)==Byt.A0;}
	public static boolean Get_Bit_LFt(short Wrd)
	{return (Wrd&Short.B0)==Short.B0;}
	public static boolean Get_Bit_LFt(int Wrd)
	{return (Wrd&C0)==C0;}
	public static boolean Get_Bit_LFt(long Wrd)
	{return (Wrd&D0)==D0;}
	public static boolean Get_Bit_RIt(byte Wrd)
	{return (Wrd&1)==1;}
	public static boolean Get_Bit_RIt(short Wrd)
	{return (Wrd&1)==1;}
	public static boolean Get_Bit_RIt(int Wrd)
	{return (Wrd&1)==1;}
	public static boolean Get_Bit_RIt(long Wrd)
	{return (Wrd&1)==1;}
	//</editor-fold>
	//<editor-fold desc="Ofset">
	public static boolean Get_Bit_LFt(byte Wrd,int IndX)
	{return ((Wrd<<IndX)&Byt.A0)==Byt.A0;}
	public static boolean Get_Bit_LFt(short Wrd,int IndX)
	{return ((Wrd<<IndX)&Short.B0)==Short.B0;}
	public static boolean Get_Bit_LFt(int Wrd,int IndX)
	{return ((Wrd<<IndX)&C0)==C0;}
	public static boolean Get_Bit_LFt(long Wrd,int IndX)
	{return ((Wrd<<IndX)&D0)==D0;}
	public static boolean Get_Bit_RIt(byte Wrd,int IndX)
	{return ((Wrd>>IndX)&1)==1;}
	public static boolean Get_Bit_RIt(short Wrd,int IndX)
	{return ((Wrd>>IndX)&1)==1;}
	public static boolean Get_Bit_RIt(int Wrd,int IndX)
	{return ((Wrd>>IndX)&1)==1;}
	public static boolean Get_Bit_RIt(long Wrd,int IndX)
	{return ((Wrd>>IndX)&1)==1;}
	//</editor-fold>
	//</editor-fold>

	public interface Bit_Itr
	{
		void Itr(Bool$ Fun,char Wrd,
			int IndX,int Nd);
		void Itr(Bool$ Fun,double Wrd,
			int IndX,int Nd);
		void Itr(Bool$ Fun,float Wrd,
			int IndX,int Nd);
		void Itr(Bool$ Fun,byte Wrd,
			int IndX,int Nd);
		void Itr(Bool$ Fun,short Wrd,
			int IndX,int Nd);
		void Itr(Bool$ Fun,int Wrd,
			int IndX,int Nd);
		void Itr(Bool$ Fun,long Wrd,
			int IndX,int Nd);
	}

	public static byte assembleByte(
		boolean A,boolean B,boolean C,boolean D,boolean E,boolean F,boolean G,boolean H)
	{
		return (byte) (
			(Bool$Int(A)<<7)|(Bool$Int(B)<<6)|(Bool$Int(C)<<5)|(Bool$Int(D)<<4)|(Bool$Int(E)<<3)|(Bool$Int(F)<<2)|(Bool$Int(G)<<1)|(Bool$Int(H)   )
		);
	}
	public static short assembleShort(
		boolean b15,boolean b14,boolean b13,boolean b12,boolean b11,boolean b10,boolean b9,boolean b8,
		boolean b7,boolean b6,boolean b5,boolean b4,boolean b3,boolean b2,boolean b1,boolean b0)
	{
		return (short)(
			(b15?1<<15:0)|
				(b14 ? 1 << 14 : 0) |
				(b13 ? 1 << 13 : 0) |
				(b12 ? 1 << 12 : 0) |
				(b11 ? 1 << 11 : 0) |
				(b10 ? 1 << 10 : 0) |
				(b9  ? 1 << 9  : 0) |
				(b8  ? 1 << 8  : 0) |
				(b7  ? 1 << 7  : 0) |
				(b6  ? 1 << 6  : 0) |
				(b5  ? 1 << 5  : 0) |
				(b4  ? 1 << 4  : 0) |
				(b3  ? 1 << 3  : 0) |
				(b2  ? 1 << 2  : 0) |
				(b1  ? 1 << 1  : 0) |
				(b0  ? 1       : 0)
		);
	}
	public static int assembleInt(
		boolean b31,boolean b30,boolean b29,boolean b28,boolean b27,boolean b26,boolean b25,boolean b24,
		boolean b23,boolean b22,boolean b21,boolean b20,boolean b19,boolean b18,boolean b17,boolean b16,
		boolean b15,boolean b14,boolean b13,boolean b12,boolean b11,boolean b10,boolean b9,boolean b8,
		boolean b7,boolean b6,boolean b5,boolean b4,boolean b3,boolean b2,boolean b1,boolean b0
	)
	{
		return
			(b31 ? 1 << 31 : 0) |
				(b30 ? 1 << 30 : 0) |
				(b29 ? 1 << 29 : 0) |
				(b28 ? 1 << 28 : 0) |
				(b27 ? 1 << 27 : 0) |
				(b26 ? 1 << 26 : 0) |
				(b25 ? 1 << 25 : 0) |
				(b24 ? 1 << 24 : 0) |
				(b23 ? 1 << 23 : 0) |
				(b22 ? 1 << 22 : 0) |
				(b21 ? 1 << 21 : 0) |
				(b20 ? 1 << 20 : 0) |
				(b19 ? 1 << 19 : 0) |
				(b18 ? 1 << 18 : 0) |
				(b17 ? 1 << 17 : 0) |
				(b16 ? 1 << 16 : 0) |
				(b15 ? 1 << 15 : 0) |
				(b14 ? 1 << 14 : 0) |
				(b13 ? 1 << 13 : 0) |
				(b12 ? 1 << 12 : 0) |
				(b11 ? 1 << 11 : 0) |
				(b10 ? 1 << 10 : 0) |
				(b9  ? 1 << 9  : 0) |
				(b8  ? 1 << 8  : 0) |
				(b7  ? 1 << 7  : 0) |
				(b6  ? 1 << 6  : 0) |
				(b5  ? 1 << 5  : 0) |
				(b4  ? 1 << 4  : 0) |
				(b3  ? 1 << 3  : 0) |
				(b2  ? 1 << 2  : 0) |
				(b1  ? 1 << 1  : 0) |
				(b0  ? 1       : 0);
	}
	public static long assembleLong(
		boolean b63,boolean b62,boolean b61,boolean b60,boolean b59,boolean b58,boolean b57,boolean b56,
		boolean b55,boolean b54,boolean b53,boolean b52,boolean b51,boolean b50,boolean b49,boolean b48,
		boolean b47,boolean b46,boolean b45,boolean b44,boolean b43,boolean b42,boolean b41,boolean b40,
		boolean b39,boolean b38,boolean b37,boolean b36,boolean b35,boolean b34,boolean b33,boolean b32,
		boolean b31,boolean b30,boolean b29,boolean b28,boolean b27,boolean b26,boolean b25,boolean b24,
		boolean b23,boolean b22,boolean b21,boolean b20,boolean b19,boolean b18,boolean b17,boolean b16,
		boolean b15,boolean b14,boolean b13,boolean b12,boolean b11,boolean b10,boolean b9,boolean b8,
		boolean b7,boolean b6,boolean b5,boolean b4,boolean b3,boolean b2,boolean b1,boolean b0)
	{
		return
			(b63 ? 1L << 63 : 0) | (b62 ? 1L << 62 : 0) |
				(b61 ? 1L << 61 : 0) | (b60 ? 1L << 60 : 0) |
				(b59 ? 1L << 59 : 0) | (b58 ? 1L << 58 : 0) |
				(b57 ? 1L << 57 : 0) | (b56 ? 1L << 56 : 0) |
				(b55 ? 1L << 55 : 0) | (b54 ? 1L << 54 : 0) |
				(b53 ? 1L << 53 : 0) | (b52 ? 1L << 52 : 0) |
				(b51 ? 1L << 51 : 0) | (b50 ? 1L << 50 : 0) |
				(b49 ? 1L << 49 : 0) | (b48 ? 1L << 48 : 0) |
				(b47 ? 1L << 47 : 0) | (b46 ? 1L << 46 : 0) |
				(b45 ? 1L << 45 : 0) | (b44 ? 1L << 44 : 0) |
				(b43 ? 1L << 43 : 0) | (b42 ? 1L << 42 : 0) |
				(b41 ? 1L << 41 : 0) | (b40 ? 1L << 40 : 0) |
				(b39 ? 1L << 39 : 0) | (b38 ? 1L << 38 : 0) |
				(b37 ? 1L << 37 : 0) | (b36 ? 1L << 36 : 0) |
				(b35 ? 1L << 35 : 0) | (b34 ? 1L << 34 : 0) |
				(b33 ? 1L << 33 : 0) | (b32 ? 1L << 32 : 0) |
				(b31 ? 1L << 31 : 0) | (b30 ? 1L << 30 : 0) |
				(b29 ? 1L << 29 : 0) | (b28 ? 1L << 28 : 0) |
				(b27 ? 1L << 27 : 0) | (b26 ? 1L << 26 : 0) |
				(b25 ? 1L << 25 : 0) | (b24 ? 1L << 24 : 0) |
				(b23 ? 1L << 23 : 0) | (b22 ? 1L << 22 : 0) |
				(b21 ? 1L << 21 : 0) | (b20 ? 1L << 20 : 0) |
				(b19 ? 1L << 19 : 0) | (b18 ? 1L << 18 : 0) |
				(b17 ? 1L << 17 : 0) | (b16 ? 1L << 16 : 0) |
				(b15 ? 1L << 15 : 0) | (b14 ? 1L << 14 : 0) |
				(b13 ? 1L << 13 : 0) | (b12 ? 1L << 12 : 0) |
				(b11 ? 1L << 11 : 0) | (b10 ? 1L << 10 : 0) |
				(b9  ? 1L << 9  : 0) | (b8  ? 1L << 8  : 0) |
				(b7  ? 1L << 7  : 0) | (b6  ? 1L << 6  : 0) |
				(b5  ? 1L << 5  : 0) | (b4  ? 1L << 4  : 0) |
				(b3  ? 1L << 3  : 0) | (b2  ? 1L << 2  : 0) |
				(b1  ? 1L << 1  : 0) | (b0  ? 1L       : 0);
	}
	public static byte Bool1$1(byte Wrd,Bool1$1 Fun)
	{
		return assembleByte(Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false));
	}
	public static short Bool1$1(short Wrd,Bool1$1 Fun)
	{
		return assembleShort(
			Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),
			Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false));
	}
	public static int Bool1$1(int Wrd,Bool1$1 Fun)
	{
		return assembleInt(
			Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),
			Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),
			Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),
			Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false));
	}
	public static long Bool1$1(long Wrd,Bool1$1 Fun)
	{
		return assembleLong(
			Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),
			Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),
			Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),
			Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),
			Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),
			Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),
			Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),
			Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false),Fun.Bool1$1(false));
	}

//	static{Init_Nd(Bit.class);}
}