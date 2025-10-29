package CC.Encycloped.Abs.Org.Comput.Bi;

import CC.$.Q$Q_Grup.*;
import CC.COd.Alias;
import CC.COd.Finishd;

public interface Bool$$Num extends
	Bool$Integr,
	Integr$Bool
{
	@Override byte Bool$Byt(boolean Bool);
	@Override int Bool$Int(boolean Bool);
	@Override long Bool$Long(boolean Bool);
	@Override short Bool$Short(boolean Bool);
	@Override boolean Byt$Bool(byte Num);
	@Override boolean Int$Bool(int Num);
	@Override boolean Long$Bool(long Num);
	@Override boolean Short$Bool(short Num);

	@Finishd(Is_Finishd=true)
	interface Statc
	{
		@Finishd(Is_Finishd=true)
		static byte Bool$Byt(boolean Bool)
		{return (byte)Bool$Int(Bool);}
		@Finishd(Is_Finishd=true)
		static short Bool$Short(boolean Bool)
		{return (byte)Bool$Int(Bool);}
		@Finishd(Is_Finishd=true)
		static int Bool$Int(boolean Bool)
		{return (Bool)?1:0;}
		@Finishd(Is_Finishd=true)
		static long Bool$Long(boolean Bool)
		{return (Bool)?1:0;}
		@Finishd(Is_Finishd=true)
		static boolean Byt$Bool(byte Bit)
		{return Bit!=0;}
			@Alias @Finishd(Is_Finishd=true)
			static boolean Num$Bool(byte Bit)
			{return Byt$Bool(Bit);}
		@Finishd(Is_Finishd=true)
		static boolean Short$Bool(short Bit)
		{return Bit!=0;}
			@Alias @Finishd(Is_Finishd=true)
			static boolean Num$Bool(short Bit)
			{return Short$Bool(Bit);}
		@Finishd(Is_Finishd=true)
		static boolean Int$Bool(int Bit)
		{return Bit!=0;}
			@Alias @Finishd(Is_Finishd=true)
			static boolean Num$Bool(int Bit)
			{return Int$Bool(Bit);}
		@Finishd(Is_Finishd=true)
		static boolean Long$Bool(long Bit)
		{return Bit!=0;}
			@Alias @Finishd(Is_Finishd=true)
			static boolean Num$Bool(long Bit)
			{return Long$Bool(Bit);}
	}
	interface Num1_Tranr extends Bool$$Num
	{}
	class Is_N implements Num1_Tranr
	{
		public double Of,On;
		public int Of_Int,On_Int;
		public long Of_Long,On_Long;
		public void Set_Onf(
			double Of,
			double On)
		{
			this.Of=Of;
			this.On=On;
			this.Of_Int=(int)Of;
			this.On_Int=(int)On;
			this.Of_Long=(long)Of;
			this.On_Long=(long)On;
		}

		@Override
		public byte Bool$Byt(boolean Bool)
		{return (byte)((Bool)?On:Of);}
		@Override
		public short Bool$Short(boolean Bool)
		{return (short)((Bool)?On:Of);}
		@Override
		public int Bool$Int(boolean Bool)
		{return (Bool)?On_Int:Of_Int;}
		@Override
		public long Bool$Long(boolean Bool)
		{return (Bool)?On_Long:Of_Long;}

		@Override
		public boolean Byt$Bool(byte Num)
		{return Num==On;}
		@Override
		public boolean Short$Bool(short Num)
		{return Num==On;}
		@Override
		public boolean Int$Bool(int Num)
		{return Num==On;}
		@Override
		public boolean Long$Bool(long Num)
		{return Num==On;}

		public Is_N(
			double Of,
			double On)
		{Set_Onf(Of,On);}
	}
	Bool$$Num
		Is_Pos1=new Is_N(0,1),
		Is_Neg1=new Is_N(0,-1),
		Is_1=Is_Pos1,
		Isnt_0=new Bool$$Num()
		{
			@Override
			public byte Bool$Byt(boolean Bool)
			{return (byte)((Bool)?1:0);}
			@Override
			public int Bool$Int(boolean In)
			{return 0;}
			@Override
			public long Bool$Long(boolean In)
			{return 0;}
			@Override
			public short Bool$Short(boolean In)
			{return 0;}
			@Override
			public boolean Byt$Bool(byte In)
			{return false;}
			@Override
			public boolean Int$Bool(int In)
			{return false;}
			@Override
			public boolean Long$Bool(long In)
			{return false;}
			@Override
			public boolean Short$Bool(short In)
			{return false;}
		};
}