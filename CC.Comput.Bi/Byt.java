package CC.Encycloped.Abs.Org.Comput.Bi;

/**There are 4 word lengths.
 * Therefore 3 transitions between.
 * */
public class Byt
{
	//<editor-fold desc="Compositn">
	//<editor-fold desc="2$1">
	short Byt2$Short(
		byte A,
		byte B)
	{
		return (short)(
			((A&0xFF)<<8)|
			((B&0xFF)   ));
	}
	int Short2$Int(
		short A,
		short B)
	{
		return
			((A&0xFFFF)<<16)|
				((B&0xFFFF)    );
	}
	long Int2$Long(int A,int B)
	{
		return
			(((long)A)<<32        )|
			((      B&0xFFFF_FFFFL));
	}
	//</editor-fold>
	//<editor-fold desc="4$1">
	int Byt4$Int(
		byte A,byte B,
		byte C,byte D)
	{
		return
			((A&0xFF)<<24)|
			((B&0xFF)<<16)|
			((C&0xFF)<<8 )|
			((D&0xFF)    );
	}
	long Short4$Long(
		short A,short B,
		short C,short D)
	{
		return
			(((long)A&0xFFFF)<<48)|
			(((long)B&0xFFFF)<<32)|
			(((long)C&0xFFFF)<<16)|
			(((long)D&0xFFFF)    );
	}
	//</editor-fold>
	//<editor-fold desc="8$1">
	public static long Byt8$Long(
		byte A, byte B,
		byte C, byte D,
		byte E, byte F,
		byte G, byte H)
	{
		return
			((long)(A&0xFF)<<56)|
			((long)(B&0xFF)<<48)|
			((long)(C&0xFF)<<40)|
			((long)(D&0xFF)<<32)|
			((long)(E&0xFF)<<24)|
			((long)(F&0xFF)<<16)|
			((long)(G&0xFF)<<8 )|
			((long)(H&0xFF)    );
	}
	//</editor-fold>
	//</editor-fold>
	//<editor-fold desc="Sectn">
	//<editor-fold desc="2">
	public static byte Get_8A(short Wrd){return (byte)(Wrd>>>8);}
	public static byte Get_8B(short Wrd){return (byte)(Wrd    );}

	public static short Get_16A(int Wrd){return (short)(Wrd>>>16);}
	public static short Get_16B(int Wrd){return (short)(Wrd     );}

	public static int Get_32A(long Wrd){return (int)(Wrd>>>32);}
	public static int Get_32B(long Wrd){return (int)(Wrd)     ;}
	//</editor-fold>
	//<editor-fold desc="4">
	public static byte Get_8A(int Wrd){return (byte)(Wrd>>>24);}
	public static byte Get_8B(int Wrd){return (byte)(Wrd>>>16);}
	public static byte Get_8C(int Wrd){return (byte)(Wrd>>>8 );}
	public static byte Get_8D(int Wrd){return (byte)(Wrd     );}

	public static short Get_0A(long Wrd){return (short)(Wrd>>>48);}
	public static short Get_1B(long Wrd){return (short)(Wrd>>>32);}
	public static short Get_2C(long Wrd){return (short)(Wrd>>>16);}
	public static short Get_3D(long Wrd){return (short)(Wrd     );}
	//</editor-fold>
	//<editor-fold desc="8">
	public static byte Get_8A(long Wrd){return (byte)((Wrd>>>56)&0xFF);}
	public static byte Get_8B(long Wrd){return (byte)((Wrd>>>48)&0xFF);}
	public static byte Get_8C(long Wrd){return (byte)((Wrd>>>40)&0xFF);}
	public static byte Get_8D(long Wrd){return (byte)((Wrd>>>32)&0xFF);}
	public static byte Get_8E(long Wrd){return (byte)((Wrd>>>24)&0xFF);}
	public static byte Get_8F(long Wrd){return (byte)((Wrd>>>16)&0xFF);}
	public static byte Get_8G(long Wrd){return (byte)((Wrd>>>8 )&0xFF);}
	public static byte Get_8H(long Wrd){return (byte)((Wrd     )&0xFF);}
	//</editor-fold>
	//</editor-fold>

	// Get lower/upper halves
	byte getByteHalf(byte b,boolean upper)
	{
		return (byte) ((b >>> (upper ? 4 : 0)) & 0xF);
	}
	short getShortHalf(short s, boolean upper)
	{
		return (short) ((s >>> (upper ? 8 : 0)) & 0xFF);
	}
	int getIntHalf(int i, boolean upper) {
		return (i >>> (upper ? 16 : 0)) & 0xFFFF;
	}
	long getLongHalf(long l, boolean upper)
	{
		return (l >>> (upper ? 32 : 0)) & 0xFFFF_FFFFL;
	}
	byte getByteFromInt(int i, int index) {
		return (byte) ((i >>> (8 * (3 - index))) & 0xFF);
	}
	short getShortFromLong(long l, int index) {
		return (short) ((l >>> (16 * (3 - index))) & 0xFFFF);
	}
	byte getByteFromLong(long l, int index) {
		return (byte) ((l >>> (8 * (7 - index))) & 0xFF);
	}
}