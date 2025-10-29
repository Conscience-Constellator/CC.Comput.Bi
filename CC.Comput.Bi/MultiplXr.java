package CC.Encycloped.Abs.Org.Comput.Bi;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.$.Q3$1.Bool3$1;

import static CC.Math.Calculatr.Invrt1;
import static CC.Math.Cyclr.Cyclcl_ConfInr;

/**There are DOFs,
 * 3(switch position),
 * 2(whether switch identifies track affinely),
 * 2(whether each track is inverted)*/
public class MultiplXr implements Bool3$1
{
	//<editor-fold desc="Fun">
	/**Base multiplex functions.
	 * Useful for outside contexts,
	 * w/ conditionaless branching,
	 * to choose between precalculated values.*/
	@Finishd(Is_Finishd=true)
	public static boolean MultiplX(boolean Swich,
		boolean A,boolean B)
	{
		return
			(A&(!Swich))|
			(B&( Swich));
	}
	@Finishd(Is_Finishd=true)
	public static int MultiplX(int Swich,
		int A,int B)
	{
		return
			(A*(Invrt1(Swich))|
			(B*(	   Swich)));
	}
	/**Wraps to instance vr,
	 * applying instance inversions.*/
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=false)
	public boolean MultiplX_(boolean Swich,
		boolean A,boolean B)
	{
		return MultiplX(Swich^Swap,
			A^Invrt_A,B^Invrt_B);
	}
	/**Wraps, selecting boolean to be used as switch.*/
	@Finishd(Is_Finishd=true)
	public static boolean MultiplX(byte Swich,
		boolean A,boolean B,boolean C)
	{
		return switch(Swich)
		{
			case 0->MultiplX(A,B,C);
			case 1->MultiplX(B,A,C);
			case 2->MultiplX(C,A,B);
			default->throw new IllegalStateException("Unexpected value: "+Swich);
		};
	}
	/**Wraps to instance.*/
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=false)
	public boolean MultiplX_(byte Swich,
		boolean A,boolean B,boolean C)
	{
		return switch(Swich)
		{
			case 0->MultiplX_(A,B,C);
			case 1->MultiplX_(B,A,C);
			case 2->MultiplX_(C,A,B);
			default->throw new IllegalStateException("Unexpected value: "+Swich);
		};
	}
	//</editor-fold>

	@Finishd(Is_Finishd=true)
	private byte Swich;
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final byte Get_Swich()
		{return Swich;}
	public static byte To_Valid_Swich(byte Swich)
	{return Cyclcl_ConfInr.ConfIn(Swich,(byte)3);}
	@Finishd(Is_Finishd=true)
	private boolean Swap,
		Invrt_A,
		Invrt_B;
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final boolean Get_Swap()
		{return Swap;}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final boolean Get_Invrt_A()
		{return Invrt_A;}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final boolean Get_Invrt_B()
		{return Invrt_B;}
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	protected void Set(byte Swich,boolean Swap,
		boolean Invrt_A,boolean Invrt_B)
	{
		this.Swich=Swich;
		this.Swap=Swap;
		this.Invrt_A=Invrt_A;
		this.Invrt_B=Invrt_B;
	}

	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public boolean Bool3$1(boolean A,boolean B,boolean C)
	{return MultiplX_(Swich,A,B,C);}

	public MultiplXr(byte Swich,boolean Swap,
		boolean Invrt_A,
		boolean Invrt_B)
	{Set(Swich,Swap,Invrt_A,Invrt_B);}

	//<editor-fold desc="Get">
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	public MultiplXr Swich_Up()
	{return Get_MultiplXr((byte)(Get_Swich()+1),Get_Swap(),Get_Invrt_A(),Get_Invrt_B());}
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	public MultiplXr Swich_Down()
	{return Get_MultiplXr((byte)(Get_Swich()-1),Get_Swap(),Get_Invrt_A(),Get_Invrt_B());}
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	public MultiplXr Swapd()
	{return Get_MultiplXr(Get_Swich(),!Get_Swap(),Get_Invrt_A(),Get_Invrt_B());}
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	public MultiplXr A_Invrtd()
	{return Get_MultiplXr(Get_Swich(),Get_Swap(),!Get_Invrt_A(),Get_Invrt_B());}
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	public MultiplXr B_Invrtd()
	{return Get_MultiplXr(Get_Swich(),Get_Swap(),Get_Invrt_A(),!Get_Invrt_B());}

	@Finishd(Is_Finishd=true)
	public static final MultiplXr
		MultiplX_A=new MultiplXr((byte)0,false,false,false),
		MultiplX_A_NB=new MultiplXr((byte)0,false,true,false),
		MultiplX_A_NC=new MultiplXr((byte)0,false,false,true),
		MultiplX_A_NBC=new MultiplXr((byte)0,false,true,true),
		MultiplX_A_Swap=new MultiplXr((byte)0,true,false,false),
		MultiplX_A_Swap_NB=new MultiplXr((byte)0,true,true,false),
		MultiplX_A_Swap_NC=new MultiplXr((byte)0,true,false,true),
		MultiplX_A_Swap_NBC=new MultiplXr((byte)0,true,true,true),
		MultiplX_B=new MultiplXr((byte)1,false,false,false),
		MultiplX_B_NA=new MultiplXr((byte)1,false,true,false),
		MultiplX_B_NC=new MultiplXr((byte)1,false,false,true),
		MultiplX_B_NAC=new MultiplXr((byte)1,false,true,true),
		MultiplX_B_Swap=new MultiplXr((byte)1,true,false,false),
		MultiplX_B_Swap_NA=new MultiplXr((byte)1,true,true,false),
		MultiplX_B_Swap_NC=new MultiplXr((byte)1,true,false,true),
		MultiplX_B_Swap_NAC=new MultiplXr((byte)1,true,true,true),
		MultiplX_C=new MultiplXr((byte)2,false,false,false),
		MultiplX_C_NA=new MultiplXr((byte)2,false,true,false),
		MultiplX_C_NB=new MultiplXr((byte)2,false,false,true),
		MultiplX_C_NAB=new MultiplXr((byte)2,false,true,true),
		MultiplX_C_Swap=new MultiplXr((byte)2,true,false,false),
		MultiplX_C_Swap_NA=new MultiplXr((byte)2,true,true,false),
		MultiplX_C_Swap_NB=new MultiplXr((byte)2,true,false,true),
		MultiplX_C_Swap_NAB=new MultiplXr((byte)2,true,true,true);
	@Finishd(Is_Finishd=true)
	public static final MultiplXr[]
		RO={MultiplX_A,MultiplX_B,MultiplX_C},
		RO_NA={MultiplX_A_NB,MultiplX_B_NA,MultiplX_C_NA},
		RO_NB={MultiplX_A_NC,MultiplX_B_NC,MultiplX_C_NB},
		RO_NAB={MultiplX_A_NBC,MultiplX_B_NAC,MultiplX_C_NAB},
		RO_Swap={MultiplX_A_Swap,MultiplX_B_Swap,MultiplX_C_Swap},
		RO_Swap_NA={MultiplX_A_Swap_NB,MultiplX_B_Swap_NA,MultiplX_C_Swap_NA},
		RO_Swap_NB={MultiplX_A_Swap_NC,MultiplX_B_Swap_NC,MultiplX_C_Swap_NB},
		RO_Swap_NAB={MultiplX_A_Swap_NBC,MultiplX_B_Swap_NAC,MultiplX_C_Swap_NAB};

	@Finishd(Is_Finishd=true)
	public static MultiplXr[] Get_Swich_RO(boolean Swap,
		boolean Invrt_A,boolean Invrt_B)
	{
		return (Swap)?
			(Invrt_B)?
				(Invrt_A)?
					RO_Swap_NAB:
					RO_Swap_NB:
				(Invrt_A)?
					RO_Swap_NA:
					RO_Swap:
			(Invrt_B)?
				(Invrt_A)?
					RO_NAB:
					RO_NB:
				(Invrt_A)?
					RO_NA:
					RO;
	}
	@Finishd(Is_Finishd=true)
	public static MultiplXr Get_MultiplXr(byte Swich,boolean Swap,
		boolean Invrt_A,boolean Invrt_B)
	{return Get_Swich_RO(Swap,Invrt_A,Invrt_B)[Swich];}
	//</editor-fold>

	public static
		class Mutbl_MultiplXr
		extends MultiplXr
	{
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public void Set(byte Swich,boolean Swap,
			boolean Invrt_A,boolean Invrt_B)
		{super.Set(Swich,Swap,Invrt_A,Invrt_B);}

		@Finishd(Is_Finishd=true)
		public Mutbl_MultiplXr(byte Swich,boolean Swap,
			boolean Invrt_A,boolean Invrt_B)
		{super(Swich,Swap,Invrt_A,Invrt_B);}

		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public Mutbl_MultiplXr Swich_Up()
		{return new Mutbl_MultiplXr((byte)(Get_Swich()+1),Get_Swap(),Get_Invrt_A(),Get_Invrt_B());}
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public Mutbl_MultiplXr Swich_Down()
		{return new Mutbl_MultiplXr((byte)(Get_Swich()-1),Get_Swap(),Get_Invrt_A(),Get_Invrt_B());}
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public Mutbl_MultiplXr Swapd()
		{return new Mutbl_MultiplXr(Get_Swich(),!Get_Swap(),Get_Invrt_A(),Get_Invrt_B());}
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public Mutbl_MultiplXr A_Invrtd()
		{return new Mutbl_MultiplXr(Get_Swich(),Get_Swap(),!Get_Invrt_A(),Get_Invrt_B());}
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public Mutbl_MultiplXr B_Invrtd()
		{return new Mutbl_MultiplXr(Get_Swich(),Get_Swap(),!Get_Invrt_A(),Get_Invrt_B());}
	}
}