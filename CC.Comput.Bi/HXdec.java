package CC.Encycloped.Abs.Org.Comput.Bi;

public class HXdec
{
	public static char HXdec_Up(char Dig)
	{
		return switch(Dig)
		{
			case '0'->'1';
			case '1'->'2';
			case '2'->'3';
			case '3'->'4';
			case '4'->'5';
			case '5'->'6';
			case '6'->'7';
			case '7'->'8';
			case '8'->'9';
			case '9'->'A';
			case 'A'->'B';
			case 'B'->'C';
			case 'C'->'D';
			case 'D'->'E';
			case 'E'->'F';
			case 'F'->'0';
			default->throw new IllegalStateException("Unexpected value: "+Dig);
		};
	}
}