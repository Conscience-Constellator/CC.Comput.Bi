package CC.Encycloped.Abs.Org.Comput.Bi;

public class Gap
{
	public static final byte
		Gap8A=(byte)0b1010_1010,
		Gap8B=Gap8A>>1;
	public static final short
		Gap16A=(short)Gap8A|(Gap8A<<8),
		Gap16B=Gap16A>>1;
	public static final int
		Gap32A=Gap16A|(Gap16A<<16),
		Gap32B=Gap32A>>1;
	public static final long
		Gap64A=Gap32A|(Gap32A<<32),
		Gap64B=Gap64A>>1;
}