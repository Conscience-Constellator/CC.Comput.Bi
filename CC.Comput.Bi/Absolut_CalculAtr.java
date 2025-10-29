package CC.Encycloped.Abs.Org.Comput.Bi;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import static CC.Encycloped.Abs.Org.Comput.Bi.MultiplXr.MultiplX;
import CC.$.$Q.Bool_SOrc;
import java.util.NoSuchElementException;

public interface Absolut_CalculAtr
{
	/**{@code X}: the state where, A parameter being in it, means counter absolute.*/
	@Finishd(Is_Finishd=true)
	static boolean OArl(
		boolean X,
		boolean A,boolean B)
	{
		return MultiplX(X,
			!(A&B),
			 (A|B));
	}
	/**{@code Counter}: Whether to invert result.*/
	@Finishd(Is_Finishd=true)
	static boolean Absolut(
		boolean Countr,boolean X,
		boolean A,boolean B)
	{return OArl(X,A,B)==Countr;}
		@Finishd(Is_Finishd=true)
		static boolean Absolut(
			boolean Countr,boolean X,
			boolean A,Bool_SOrc B)
		{return Absolut(Countr,X,A,B.$Bool());}

	/*DOFs of calculation:
	 *Whether any parameters are required.
	 *	True:
	 *		How to complete:
	 *			Throw NoSuchElementException
	 *			return
	 *				absolute
	 *				default
	 *					absolute
	 *Whether short-circuited.
	 *?.
	 **/
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	boolean CalculAt(Bool_SOrc SOrc,boolean X,boolean Countr)throws NoSuchElementException;
	Absolut_CalculAtr
		Short1=(SOrc,X,Countr)->
		{
			do
			{
				if(SOrc.$Bool()==X)
				{return Countr;}
			}
			while(SOrc.Has_Bool());
			return !Countr;
		},
		Long1=(SOrc,X,Countr)->
		{
			boolean Rsult=SOrc.$Bool();

			while(SOrc.Has_Bool())
			{Rsult=Absolut(Countr,X,Rsult,SOrc);}

			return Rsult;
		},
		Short=(SOrc,X,Countr)->
		{
			while(SOrc.Has_Bool())
			{
				if(SOrc.$Bool()==X)
				{return Countr;}
			}
			return !Countr;
		},
		Long=(SOrc,X,Countr)->
		{
			boolean Rsult=!X;

			while(SOrc.Has_Bool())
			{Rsult=Absolut(Countr,X,Rsult,SOrc);}

			return Rsult;
		};
}
