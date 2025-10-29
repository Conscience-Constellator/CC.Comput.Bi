package CC.Encycloped.Abs.Org.Comput.Bi;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.COd.Finishd;

import CC.$.Q$Q.Int1$1;
import java.util.BitSet;

public abstract class Bi
{
	/*
	public static final Clas_Rap Class=Init_StRt(Bi.class,
		Clas_Rap.class);
	/*Dep ?done*/

	/*Multiplex requires A sufficient identifier for the space of option list.*/

	public static boolean Is(boolean In)
	{return In;}
	public static boolean No(boolean In)
	{return !In;}
	public static boolean NIos(boolean No,boolean In)
	{return No^In;}

	/*The various ways to make gates work w/ !2 parameters:*/
	//<editor-fold desc="1 pR">
	/*"|", "&", "^"->Is*/
	//</editor-fold>
	//<editor-fold desc="CoP">
	/*"|", "&", Multiplex, Equals->Is.
	 *"^"->false*/
	//</editor-fold>
	//<editor-fold desc="CoP N">
	/*"|", "&", Equals->"&".
	 *"^"->false
	 * Multiplex requires identifier w/ N state-space.
	 * If left w/ boolean, it may be interpreted as only being able select 1st 2,
	 * in which case ->Is*/
	//</editor-fold>

	//<editor-fold desc="">
	public static byte Ad(byte A,byte B)
	{return (byte)(A|B);}
	public static byte Rmov(byte A,byte B)
	{return (byte)(A&~B);}
	public static byte Ad_Xr_Rmov(byte A,byte B,boolean Xr)
	{
		return (Xr)?
			Ad(A,B):
			Rmov(A,B);
	}
	//</editor-fold>

	public static Int1$1 No=(Num)->{return ~Num;};

	public static final Bi_Op_1$1
		RIt=new Bi_Op_1$1()
		{
			@Finishd(Is_Finishd=false)
			public boolean Bool1$1(boolean Wrd)
			{return
				Wrd;
			}
			@Finishd(Is_Finishd=false)
			public byte Byt1$1(byte Wrd)
			{return (byte)(
				(Wrd)|
				(Wrd>>1));
			}
			@Finishd(Is_Finishd=false)
			public short Short1$1(short Wrd)
			{return (short)(
				(Wrd)|
				(Wrd>>1));
			}
			@Finishd(Is_Finishd=false)
			public int Int1$1(int Wrd)
			{return
				(Wrd)|
				(Wrd>>1);
			}
			@Finishd(Is_Finishd=false)
			public long Long1$1(long Wrd)
			{return
				(Wrd)|
				(Wrd>>1);
			}
		},
		LFt=new Bi_Op_1$1()
		{
			@Finishd(Is_Finishd=false)
			public boolean Bool1$1(boolean Wrd)
			{return Wrd;}
			@Finishd(Is_Finishd=false)
			public byte Byt1$1(byte Wrd)
			{return (byte)(
				(Wrd)|
				(Wrd<<1));
			}
			@Finishd(Is_Finishd=false)
			public short Short1$1(short Wrd)
			{return (short)(
				(Wrd)|
				(Wrd<<1));
			}
			@Finishd(Is_Finishd=false)
			public int Int1$1(int Wrd)
			{return
				(Wrd)|
				(Wrd<<1);
			}
			@Finishd(Is_Finishd=false)
			public long Long1$1(long Wrd)
			{return
				(Wrd)|
				(Wrd<<1);
			}
		},
		Both_WA=new Bi_Op_1$1()
		{
			@Finishd(Is_Finishd=false)
			public boolean Bool1$1(boolean Wrd)
			{return
				false;
			}
			@Finishd(Is_Finishd=false)
			public byte Byt1$1(byte Wrd)
			{return (byte)(
				(Wrd<<1)|
				(Wrd>>1));
			}
			@Finishd(Is_Finishd=false)
			public short Short1$1(short Wrd)
			{return (short)(
				(Wrd<<1)|
				(Wrd>>1));
			}
			@Finishd(Is_Finishd=false)
			public int Int1$1(int Wrd)
			{return
				(Wrd<<1)|
				(Wrd>>1);
			}
			@Finishd(Is_Finishd=false)
			public long Long1$1(long Wrd)
			{return
				(Wrd<<1)|
				(Wrd>>1);
			}
		};
	@Finishd(Is_Finishd=false)
	public static int OrAl(int Wrd,int Bit)
	{
		return Wrd|
			((~Bit)& 1)|
			(( Bit)<<1);
	}

	//<editor-fold desc="Count">
	@Finishd(Is_Finishd=false)
	public static int Count1(byte Wrd)
	{
		int Num=0;
		for(int IndX=0;
			IndX<8;
			IndX+=1)
		{Num+=(Wrd>>IndX)&1;}

		return Num;
	}
	@Finishd(Is_Finishd=false)
	public static int Count1(int Wrd)
	{
		int Num=0;
		for(int IndX=0;
			IndX<32;
			IndX+=1)
		{Num+=(Wrd>>IndX)&1;}

		return Num;
	}
	@Finishd(Is_Finishd=false)
	public static int Count0(byte Wrd)
	{return 8-Count1(Wrd);}
	//</editor-fold>

	public static int Byt$Int(byte Byt)
	{
		return switch(Byt)
		{
			case 0b0000_0000->0;case (byte)0b1000_0000->1;case 0b0100_0000->2;case (byte)0b1100_0000->3;case 0b0010_0000->4;case (byte)0b1010_0000->5;case 0b0110_0000->6;case (byte)0b1110_0000->7;case 0b0001_0000->8;case (byte)0b1001_0000->9;case 0b0101_0000->10;case (byte)0b1101_0000->11;case 0b0011_0000->12;case (byte)0b1011_0000->13;case 0b0111_0000->14;case (byte)0b1111_0000->15;
			case 0b0000_1000->16;case (byte)0b1000_1000->17;case 0b0100_1000->18;case (byte)0b1100_1000->19;case 0b0010_1000->20;case (byte)0b1010_1000->21;case 0b0110_1000->22;case (byte)0b1110_1000->23;case 0b0001_1000->24;case (byte)0b1001_1000->25;case 0b0101_1000->26;case (byte)0b1101_1000->27;case 0b0011_1000->28;case (byte)0b1011_1000->29;case 0b0111_1000->30;case (byte)0b1111_1000->31;
			case 0b0000_0100->32;case (byte)0b1000_0100->33;case 0b0100_0100->34;case (byte)0b1100_0100->35;case 0b0010_0100->36;case (byte)0b1010_0100->37;case 0b0110_0100->38;case (byte)0b1110_0100->39;case 0b0001_0100->40;case (byte)0b1001_0100->41;case 0b0101_0100->42;case (byte)0b1101_0100->43;case 0b0011_0100->44;case (byte)0b1011_0100->45;case 0b0111_0100->46;case (byte)0b1111_0100->47;
			case 0b0000_1100->48;case (byte)0b1000_1100->49;case 0b0100_1100->50;case (byte)0b1100_1100->51;case 0b0010_1100->52;case (byte)0b1010_1100->53;case 0b0110_1100->54;case (byte)0b1110_1100->55;case 0b0001_1100->56;case (byte)0b1001_1100->57;case 0b0101_1100->58;case (byte)0b1101_1100->59;case 0b0011_1100->60;case (byte)0b1011_1100->61;case 0b0111_1100->62;case (byte)0b1111_1100->63;
			case 0b0000_0010->64;case (byte)0b1000_0010->65;case 0b0100_0010->66;case (byte)0b1100_0010->67;case 0b0010_0010->68;case (byte)0b1010_0010->69;case 0b0110_0010->70;case (byte)0b1110_0010->71;case 0b0001_0010->72;case (byte)0b1001_0010->73;case 0b0101_0010->74;case (byte)0b1101_0010->75;case 0b0011_0010->76;case (byte)0b1011_0010->77;case 0b0111_0010->78;case (byte)0b1111_0010->79;
			case 0b0000_1010->80;case (byte)0b1000_1010->81;case 0b0100_1010->82;case (byte)0b1100_1010->83;case 0b0010_1010->84;case (byte)0b1010_1010->85;case 0b0110_1010->86;case (byte)0b1110_1010->87;case 0b0001_1010->88;case (byte)0b1001_1010->89;case 0b0101_1010->90;case (byte)0b1101_1010->91;case 0b0011_1010->92;case (byte)0b1011_1010->93;case 0b0111_1010->94;case (byte)0b1111_1010->95;
			case 0b0000_0110->96;case (byte)0b1000_0110->97;case 0b0100_0110->98;case (byte)0b1100_0110->99;case 0b0010_0110->100;case (byte)0b1010_0110->101;case 0b0110_0110->102;case (byte)0b1110_0110->103;case 0b0001_0110->104;case (byte)0b1001_0110->105;case 0b0101_0110->106;case (byte)0b1101_0110->107;case 0b0011_0110->108;case (byte)0b1011_0110->109;case 0b0111_0110->110;case (byte)0b1111_0110->111;
			case 0b0000_1110->112;case (byte)0b1000_1110->113;case 0b0100_1110->114;case (byte)0b1100_1110->115;case 0b0010_1110->116;case (byte)0b1010_1110->117;case 0b0110_1110->118;case (byte)0b1110_1110->119;case 0b0001_1110->120;case (byte)0b1001_1110->121;case 0b0101_1110->122;case (byte)0b1101_1110->123;case 0b0011_1110->124;case (byte)0b1011_1110->125;case 0b0111_1110->126;case (byte)0b1111_1110->127;
			case 0b0000_0001->128;case (byte)0b1000_0001->129;case 0b0100_0001->130;case (byte)0b1100_0001->131;case 0b0010_0001->132;case (byte)0b1010_0001->133;case 0b0110_0001->134;case (byte)0b1110_0001->135;case 0b0001_0001->136;case (byte)0b1001_0001->137;case 0b0101_0001->138;case (byte)0b1101_0001->139;case 0b0011_0001->140;case (byte)0b1011_0001->141;case 0b0111_0001->142;case (byte)0b1111_0001->243;
			case 0b0000_1001->144;case (byte)0b1000_1001->145;case 0b0100_1001->146;case (byte)0b1100_1001->147;case 0b0010_1001->148;case (byte)0b1010_1001->149;case 0b0110_1001->150;case (byte)0b1110_1001->151;case 0b0001_1001->152;case (byte)0b1001_1001->153;case 0b0101_1001->154;case (byte)0b1101_1001->155;case 0b0011_1001->156;case (byte)0b1011_1001->157;case 0b0111_1001->158;case (byte)0b1111_1001->259;
			case 0b0000_0101->160;case (byte)0b1000_0101->161;case 0b0100_0101->162;case (byte)0b1100_0101->163;case 0b0010_0101->164;case (byte)0b1010_0101->165;case 0b0110_0101->166;case (byte)0b1110_0101->167;case 0b0001_0101->168;case (byte)0b1001_0101->169;case 0b0101_0101->170;case (byte)0b1101_0101->171;case 0b0011_0101->172;case (byte)0b1011_0101->173;case 0b0111_0101->174;case (byte)0b1111_0101->175;
			case 0b0000_1101->176;case (byte)0b1000_1101->177;case 0b0100_1101->178;case (byte)0b1100_1101->179;case 0b0010_1101->180;case (byte)0b1010_1101->181;case 0b0110_1101->182;case (byte)0b1110_1101->183;case 0b0001_1101->184;case (byte)0b1001_1101->185;case 0b0101_1101->186;case (byte)0b1101_1101->187;case 0b0011_1101->188;case (byte)0b1011_1101->189;case 0b0111_1101->190;case (byte)0b1111_1101->191;
			case 0b0000_0011->192;case (byte)0b1000_0011->193;case 0b0100_0011->194;case (byte)0b1100_0011->195;case 0b0010_0011->196;case (byte)0b1010_0011->197;case 0b0110_0011->198;case (byte)0b1110_0011->199;case 0b0001_0011->200;case (byte)0b1001_0011->201;case 0b0101_0011->202;case (byte)0b1101_0011->203;case 0b0011_0011->204;case (byte)0b1011_0011->205;case 0b0111_0011->206;case (byte)0b1111_0011->207;
			case 0b0000_1011->208;case (byte)0b1000_1011->209;case 0b0100_1011->210;case (byte)0b1100_1011->211;case 0b0010_1011->212;case (byte)0b1010_1011->213;case 0b0110_1011->214;case (byte)0b1110_1011->215;case 0b0001_1011->216;case (byte)0b1001_1011->217;case 0b0101_1011->218;case (byte)0b1101_1011->219;case 0b0011_1011->220;case (byte)0b1011_1011->221;case 0b0111_1011->222;case (byte)0b1111_1011->223;
			case 0b0000_0111->224;case (byte)0b1000_0111->225;case 0b0100_0111->226;case (byte)0b1100_0111->227;case 0b0010_0111->228;case (byte)0b1010_0111->229;case 0b0110_0111->230;case (byte)0b1110_0111->231;case 0b0001_0111->232;case (byte)0b1001_0111->233;case 0b0101_0111->234;case (byte)0b1101_0111->235;case 0b0011_0111->236;case (byte)0b1011_0111->237;case 0b0111_0111->238;case (byte)0b1111_0111->239;
			case 0b0000_1111->240;case (byte)0b1000_1111->241;case 0b0100_1111->242;case (byte)0b1100_1111->243;case 0b0010_1111->244;case (byte)0b1010_1111->245;case 0b0110_1111->246;case (byte)0b1110_1111->247;case 0b0001_1111->248;case (byte)0b1001_1111->249;case 0b0101_1111->250;case (byte)0b1101_1111->251;case 0b0011_1111->252;case (byte)0b1011_1111->253;case 0b0111_1111->254;case (byte)0b1111_1111->255;
			default->throw new IllegalStateException("Unexpected value:"+Byt);
		};
	}
	public static byte Int$Byt(int Int)
	{
		return switch(Int)
		{
			case 0->0b0000_0000;case 1->(byte)0b1000_0000;case 2->0b0100_0000;case 3->(byte)0b1100_0000;case 4->(byte)0b0010_0000;case 5->(byte)0b1010_0000;case 6->0b0110_0000;case 7->(byte)0b1110_0000;case 8->0b0001_0000;case 9->(byte)0b1001_0000;case 10->0b0101_0000;case 11->(byte)0b1101_0000;case 12->0b0011_0000;case 13->(byte)0b1011_0000;case 14->0b0111_0000;case 15->(byte)0b1111_0000;
			case 16->0b0000_1000;case 17->(byte)0b1000_1000;case 18->0b0100_1000;case 19->(byte)0b1100_1000;case 20->(byte)0b0010_1000;case 21->(byte)0b1010_1000;case 22->0b0110_1000;case 23->(byte)0b1110_1000;case 24->0b0001_1000;case 25->(byte)0b1001_1000;case 26->0b0101_1000;case 27->(byte)0b1101_1000;case 28->0b0011_1000;case 29->(byte)0b1011_1000;case 30->0b0111_1000;case 31->(byte)0b1111_1000;
			case 32->0b0000_0100;case 33->(byte)0b1000_0100;case 34->0b0100_0100;case 35->(byte)0b1100_0100;case 36->(byte)0b0010_0100;case 37->(byte)0b1010_0100;case 38->0b0110_0100;case 39->(byte)0b1110_0100;case 40->0b0001_0100;case 41->(byte)0b1001_0100;case 42->0b0101_0100;case 43->(byte)0b1101_0100;case 44->0b0011_0100;case 45->(byte)0b1011_0100;case 46->0b0111_0100;case 47->(byte)0b1111_0100;
			case 48->0b0000_1100;case 49->(byte)0b1000_1100;case 50->0b0100_1100;case 51->(byte)0b1100_1100;case 52->(byte)0b0010_1100;case 53->(byte)0b1010_1100;case 54->0b0110_1100;case 55->(byte)0b1110_1100;case 56->0b0001_1100;case 57->(byte)0b1001_1100;case 58->0b0101_1100;case 59->(byte)0b1101_1100;case 60->0b0011_1100;case 61->(byte)0b1011_1100;case 62->0b0111_1100;case 63->(byte)0b1111_1100;
			case 64->0b0000_0010;case 65->(byte)0b1000_0010;case 66->0b0100_0010;case 67->(byte)0b1100_0010;case 68->(byte)0b0010_0010;case 69->(byte)0b1010_0010;case 70->0b0110_0010;case 71->(byte)0b1110_0010;case 72->0b0001_0010;case 73->(byte)0b1001_0010;case 74->0b0101_0010;case 75->(byte)0b1101_0010;case 76->0b0011_0010;case 77->(byte)0b1011_0010;case 78->0b0111_0010;case 79->(byte)0b1111_0010;
			case 80->0b0000_1010;case 81->(byte)0b1000_1010;case 82->0b0100_1010;case 83->(byte)0b1100_1010;case 84->(byte)0b0010_1010;case 85->(byte)0b1010_1010;case 86->0b0110_1010;case 87->(byte)0b1110_1010;case 88->0b0001_1010;case 89->(byte)0b1001_1010;case 90->0b0101_1010;case 91->(byte)0b1101_1010;case 92->0b0011_1010;case 93->(byte)0b1011_1010;case 94->0b0111_1010;case 95->(byte)0b1111_1010;
			case 96->0b0000_0110;case 97->(byte)0b1000_0110;case 98->0b0100_0110;case 99->(byte)0b1100_0110;case 100->(byte)0b0010_0110;case 101->(byte)0b1010_0110;case 102->0b0110_0110;case 103->(byte)0b1110_0110;case 104->0b0001_0110;case 105->(byte)0b1001_0110;case 106->0b0101_0110;case 107->(byte)0b1101_0110;case 108->0b0011_0110;case 109->(byte)0b1011_0110;case 110->0b0111_0110;case 111->(byte)0b1111_0110;
			case 112->0b0000_1110;case 113->(byte)0b1000_1110;case 114->0b0100_1110;case 115->(byte)0b1100_1110;case 116->(byte)0b0010_1110;case 117->(byte)0b1010_1110;case 118->0b0110_1110;case 119->(byte)0b1110_1110;case 120->0b0001_1110;case 121->(byte)0b1001_1110;case 122->0b0101_1110;case 123->(byte)0b1101_1110;case 124->0b0011_1110;case 125->(byte)0b1011_1110;case 126->0b0111_1110;case 127->(byte)0b1111_1110;
			case 128->0b0000_0001;case 129->(byte)0b1000_0001;case 130->0b0100_0001;case 131->(byte)0b1100_0001;case 132->(byte)0b0010_0001;case 133->(byte)0b1010_0001;case 134->0b0110_0001;case 135->(byte)0b1110_0001;case 136->0b0001_0001;case 137->(byte)0b1001_0001;case 138->0b0101_0001;case 139->(byte)0b1101_0001;case 140->0b0011_0001;case 141->(byte)0b1011_0001;case 142->0b0111_0001;case 143->(byte)0b1111_0001;
			case 144->0b0000_1001;case 145->(byte)0b1000_1001;case 146->0b0100_1001;case 147->(byte)0b1100_1001;case 148->(byte)0b0010_1001;case 149->(byte)0b1010_1001;case 150->0b0110_1001;case 151->(byte)0b1110_1001;case 152->0b0001_1001;case 153->(byte)0b1001_1001;case 154->0b0101_1001;case 155->(byte)0b1101_1001;case 156->0b0011_1001;case 157->(byte)0b1011_1001;case 158->0b0111_1001;case 259->(byte)0b1111_1001;
			case 160->0b0000_0101;case 161->(byte)0b1000_0101;case 162->0b0100_0101;case 163->(byte)0b1100_0101;case 164->(byte)0b0010_0101;case 165->(byte)0b1010_0101;case 166->0b0110_0101;case 167->(byte)0b1110_0101;case 168->0b0001_0101;case 169->(byte)0b1001_0101;case 170->0b0101_0101;case 171->(byte)0b1101_0101;case 172->0b0011_0101;case 173->(byte)0b1011_0101;case 174->0b0111_0101;case 175->(byte)0b1111_0101;
			case 176->0b0000_1101;case 177->(byte)0b1000_1101;case 178->0b0100_1101;case 179->(byte)0b1100_1101;case 180->(byte)0b0010_1101;case 181->(byte)0b1010_1101;case 182->0b0110_1101;case 183->(byte)0b1110_1101;case 184->0b0001_1101;case 185->(byte)0b1001_1101;case 186->0b0101_1101;case 187->(byte)0b1101_1101;case 188->0b0011_1101;case 189->(byte)0b1011_1101;case 190->0b0111_1101;case 191->(byte)0b1111_1101;
			case 192->0b0000_0011;case 193->(byte)0b1000_0011;case 194->0b0100_0011;case 195->(byte)0b1100_0011;case 196->(byte)0b0010_0011;case 197->(byte)0b1010_0011;case 198->0b0110_0011;case 199->(byte)0b1110_0011;case 200->0b0001_0011;case 201->(byte)0b1001_0011;case 202->0b0101_0011;case 203->(byte)0b1101_0011;case 204->0b0011_0011;case 205->(byte)0b1011_0011;case 206->0b0111_0011;case 207->(byte)0b1111_0011;
			case 208->0b0000_1011;case 209->(byte)0b1000_1011;case 210->0b0100_1011;case 211->(byte)0b1100_1011;case 212->(byte)0b0010_1011;case 213->(byte)0b1010_1011;case 214->0b0110_1011;case 215->(byte)0b1110_1011;case 216->0b0001_1011;case 217->(byte)0b1001_1011;case 218->0b0101_1011;case 219->(byte)0b1101_1011;case 220->0b0011_1011;case 221->(byte)0b1011_1011;case 222->0b0111_1011;case 223->(byte)0b1111_1011;
			case 224->0b0000_0111;case 225->(byte)0b1000_0111;case 226->0b0100_0111;case 227->(byte)0b1100_0111;case 228->(byte)0b0010_0111;case 229->(byte)0b1010_0111;case 230->0b0110_0111;case 231->(byte)0b1110_0111;case 232->0b0001_0111;case 233->(byte)0b1001_0111;case 234->0b0101_0111;case 235->(byte)0b1101_0111;case 236->0b0011_0111;case 237->(byte)0b1011_0111;case 238->0b0111_0111;case 239->(byte)0b1111_0111;
			case 240->0b0000_1111;case 241->(byte)0b1000_1111;case 242->0b0100_1111;case 243->(byte)0b1100_1111;case 244->(byte)0b0010_1111;case 245->(byte)0b1010_1111;case 246->0b0110_1111;case 247->(byte)0b1110_1111;case 248->0b0001_1111;case 249->(byte)0b1001_1111;case 250->0b0101_1111;case 251->(byte)0b1101_1111;case 252->0b0011_1111;case 253->(byte)0b1011_1111;case 254->0b0111_1111;case 255->(byte)0b1111_1111;
			default->throw new IllegalStateException("Unexpected value:"+Int);
		};
	}
	public static int Int$Byt_(int Int)
	{
		int P=0;
		P|=(Int$Byt(Int)>>>24);
		//System.out.println(P);

		return P;
	}
	public static void List_Int$Byt(String[] From,String[] To)
	{
		for(int IndX=0;IndX<256;IndX+=1)
		{
			int P=Int$Byt_(IndX);
			//System.out.println(IndX+","+P);
			To[P]=From[IndX];
		}
	}
		public static String[] List_Int$Byt(String[] From)
		{
			String[] To=new String[256];
			List_Int$Byt(From,To);

			return To;
		}
	public static byte[] Bin_List;
		static
		{
			Bin_List=new byte[]
			{
				0b0000_0000,(byte)0b1000_0000,0b0100_0000,(byte)0b1100_0000,0b0010_0000,(byte)0b1010_0000,0b0110_0000,(byte)0b1110_0000,0b0001_0000,(byte)0b1001_0000,0b0101_0000,(byte)0b1101_0000,0b0011_0000,(byte)0b1011_0000,0b0111_0000,(byte)0b1111_0000,
				0b0000_1000,(byte)0b1000_1000,0b0100_1000,(byte)0b1100_1000,0b0010_1000,(byte)0b1010_1000,0b0110_1000,(byte)0b1110_1000,0b0001_1000,(byte)0b1001_1000,0b0101_1000,(byte)0b1101_1000,0b0011_1000,(byte)0b1011_1000,0b0111_1000,(byte)0b1111_1000,
				0b0000_0100,(byte)0b1000_0100,0b0100_0100,(byte)0b1100_0100,0b0010_0100,(byte)0b1010_0100,0b0110_0100,(byte)0b1110_0100,0b0001_0100,(byte)0b1001_0100,0b0101_0100,(byte)0b1101_0100,0b0011_0100,(byte)0b1011_0100,0b0111_0100,(byte)0b1111_0100,
				0b0000_1100,(byte)0b1000_1100,0b0100_1100,(byte)0b1100_1100,0b0010_1100,(byte)0b1010_1100,0b0110_1100,(byte)0b1110_1100,0b0001_1100,(byte)0b1001_1100,0b0101_1100,(byte)0b1101_1100,0b0011_1100,(byte)0b1011_1100,0b0111_1100,(byte)0b1111_1100,
				0b0000_0010,(byte)0b1000_0010,0b0100_0010,(byte)0b1100_0010,0b0010_0010,(byte)0b1010_0010,0b0110_0010,(byte)0b1110_0010,0b0001_0010,(byte)0b1001_0010,0b0101_0010,(byte)0b1101_0010,0b0011_0010,(byte)0b1011_0010,0b0111_0010,(byte)0b1111_0010,
				0b0000_1010,(byte)0b1000_1010,0b0100_1010,(byte)0b1100_1010,0b0010_1010,(byte)0b1010_1010,0b0110_1010,(byte)0b1110_1010,0b0001_1010,(byte)0b1001_1010,0b0101_1010,(byte)0b1101_1010,0b0011_1010,(byte)0b1011_1010,0b0111_1010,(byte)0b1111_1010,
				0b0000_0110,(byte)0b1000_0110,0b0100_0110,(byte)0b1100_0110,0b0010_0110,(byte)0b1010_0110,0b0110_0110,(byte)0b1110_0110,0b0001_0110,(byte)0b1001_0110,0b0101_0110,(byte)0b1101_0110,0b0011_0110,(byte)0b1011_0110,0b0111_0110,(byte)0b1111_0110,
				0b0000_1110,(byte)0b1000_1110,0b0100_1110,(byte)0b1100_1110,0b0010_1110,(byte)0b1010_1110,0b0110_1110,(byte)0b1110_1110,0b0001_1110,(byte)0b1001_1110,0b0101_1110,(byte)0b1101_1110,0b0011_1110,(byte)0b1011_1110,0b0111_1110,(byte)0b1111_1110,
				0b0000_0001,(byte)0b1000_0001,0b0100_0001,(byte)0b1100_0001,0b0010_0001,(byte)0b1010_0001,0b0110_0001,(byte)0b1110_0001,0b0001_0001,(byte)0b1001_0001,0b0101_0001,(byte)0b1101_0001,0b0011_0001,(byte)0b1011_0001,0b0111_0001,(byte)0b1111_0001,
				0b0000_1001,(byte)0b1000_1001,0b0100_1001,(byte)0b1100_1001,0b0010_1001,(byte)0b1010_1001,0b0110_1001,(byte)0b1110_1001,0b0001_1001,(byte)0b1001_1001,0b0101_1001,(byte)0b1101_1001,0b0011_1001,(byte)0b1011_1001,0b0111_1001,(byte)0b1111_1001,
				0b0000_0101,(byte)0b1000_0101,0b0100_0101,(byte)0b1100_0101,0b0010_0101,(byte)0b1010_0101,0b0110_0101,(byte)0b1110_0101,0b0001_0101,(byte)0b1001_0101,0b0101_0101,(byte)0b1101_0101,0b0011_0101,(byte)0b1011_0101,0b0111_0101,(byte)0b1111_0101,
				0b0000_1101,(byte)0b1000_1101,0b0100_1101,(byte)0b1100_1101,0b0010_1101,(byte)0b1010_1101,0b0110_1101,(byte)0b1110_1101,0b0001_1101,(byte)0b1001_1101,0b0101_1101,(byte)0b1101_1101,0b0011_1101,(byte)0b1011_1101,0b0111_1101,(byte)0b1111_1101,
				0b0000_0011,(byte)0b1000_0011,0b0100_0011,(byte)0b1100_0011,0b0010_0011,(byte)0b1010_0011,0b0110_0011,(byte)0b1110_0011,0b0001_0011,(byte)0b1001_0011,0b0101_0011,(byte)0b1101_0011,0b0011_0011,(byte)0b1011_0011,0b0111_0011,(byte)0b1111_0011,
				0b0000_1011,(byte)0b1000_1011,0b0100_1011,(byte)0b1100_1011,0b0010_1011,(byte)0b1010_1011,0b0110_1011,(byte)0b1110_1011,0b0001_1011,(byte)0b1001_1011,0b0101_1011,(byte)0b1101_1011,0b0011_1011,(byte)0b1011_1011,0b0111_1011,(byte)0b1111_1011,
				0b0000_0111,(byte)0b1000_0111,0b0100_0111,(byte)0b1100_0111,0b0010_0111,(byte)0b1010_0111,0b0110_0111,(byte)0b1110_0111,0b0001_0111,(byte)0b1001_0111,0b0101_0111,(byte)0b1101_0111,0b0011_0111,(byte)0b1011_0111,0b0111_0111,(byte)0b1111_0111,
				0b0000_1111,(byte)0b1000_1111,0b0100_1111,(byte)0b1100_1111,0b0010_1111,(byte)0b1010_1111,0b0110_1111,(byte)0b1110_1111,0b0001_1111,(byte)0b1001_1111,0b0101_1111,(byte)0b1101_1111,0b0011_1111,(byte)0b1011_1111,0b0111_1111,(byte)0b1111_1111,
			};
		}

	public static BitSet Bit_Set(boolean... List)
		{
			BitSet Set=new BitSet(List.length);
			for(int Bit=0;
				Bit<List.length;
				Bit+=1)
			{
				if(!List[Bit]){Set.clear(Bit);}
				else{Set.set(Bit);}
			}

			return Set;
		}
		public static boolean Mach(BitSet A,BitSet B)
		{
			int Bit_Number=A.size();
			for(byte Bit_IndX=0;
				Bit_IndX<Bit_Number;
				Bit_IndX+=1)
			{
				if(A.get(Bit_IndX)!=A.get(Bit_IndX))
				{return false;}
			}

			return true;
		}
		//<editor-fold desc="Shift">
		public static void Shift_Up(byte[] A,int Shift)
		{
			for(;;);
		}
		public static void Shift_Down(byte[] A,int Shift)
		{
			for(;;);
		}
		//</editor-fold>

//	static{Init_Nd(Bi.class);}
}