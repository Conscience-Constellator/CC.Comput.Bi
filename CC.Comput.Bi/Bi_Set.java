package CC.Encycloped.Abs.Org.Comput.Bi;

import java.util.ArrayList;

public class Bi_Set
{
//	public static final Clas_Rap Class=Init_StRt(Bi_Set.class,Bi.Class);
//	/*Dep done*/

	public byte Byte;
	public String Unsigned;
	public char BrAl;
	public String HXdec;
		public void Set(byte Byt,String UnsInd,char BrAl,String HXdec)
		{
			this.Byte=Byt;
			this.Unsigned=UnsInd;
			this.BrAl=BrAl;
			this.HXdec=HXdec;
		}

	public Bi_Set(byte Byt,String UnsInd,char BrAl,String HXdec)
	{Set(Byt,UnsInd,BrAl,HXdec);}
	public Bi_Set()
	{}

	public static ArrayList List=new ArrayList();
		public static void Add()
		{List.add(null);}
		static
		{
			char A=0,B=0;
			Add();
		}

//	static{Init_Nd(Bi_Set.class);}
}