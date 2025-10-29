package CC.Encycloped.Abs.Org.Comput.Bi;

import CC.$.Q2$1.Bool2$1;

import static CC.Encycloped.Abs.Org.Comput.Bi.AB_Invrtbl.*;
import static CC.Encycloped.Abs.Org.Comput.Bi.MultiplXr.MultiplX;
import static CC.Encycloped.Abs.Org.Comput.Bi.Only.*;

/**Like module $, this table includes items of varying significance.
 * In this case, from places of varying significance,
 * all brought together, to equal position in table.*/
public class Tabl_2$1
{
	public static final Bool2$1
		OOOO=(A,B)->{return false;},IOOO=(A,B)->{return !(A|B);},OIOO=Only_A,IIOO=NB,
		OOIO=Only_B,IOIO=NA,OIIO=Xr.Inst,IIIO=(A,B)->{return !(A&B);},
		OOOI=Al.Inst,IOOI=(A,B)->{return A==B;},OIOI=A,IIOI=N_Only_B,
		OOII=NA,IOII=N_Only_A,OIII=(A,B)->{return A|B;},IIII=(A,B)->{return true;};
	public static boolean Ny_2$1(
		boolean ID0,boolean ID1,
		boolean ID2,boolean ID3,
		boolean A,boolean B)
	{
		return MultiplX(ID3,
			MultiplX(ID2,
				MultiplX(ID1,
					(ID0)&&!(A|B),
					MultiplX(ID0,
						A&(!B),
						B)),
				MultiplX(ID1,
					MultiplX(ID0,
						A^B,
						!(A&B)),
					MultiplX(ID0,
						(!A)&B,
						!A))),
			MultiplX(ID2,
				MultiplX(ID1,
					MultiplX(ID0,
						A&B,
						A==B),
					MultiplX(ID0,
						A,
						A|(!B))),
				MultiplX(ID1,
					MultiplX(ID0,
						B,
						(!A)|B),
					(ID0)||(A|B)))
			);
	}
}