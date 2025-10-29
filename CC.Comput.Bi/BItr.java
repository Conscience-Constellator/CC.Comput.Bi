package CC.Encycloped.Abs.Org.Comput.Bi;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import static CC.Encycloped.Abs.Org.Comput.Bi.Bit.Get_Bit_LFt;
import static CC.Encycloped.Abs.Org.Comput.Bi.Bit.Get_Bit_RIt;
import CC.$.Q$.Bool$;

public interface BItr
{
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	void Itr(Bool$ FrEch,byte Wrd);

	interface BItr_IndX extends BItr
	{
		@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
		boolean Get_Bit(byte Wrd,
			int IndX);
		@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
		boolean Get_Bit(short Wrd,
			int IndX);
		@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
		boolean Get_Bit(int Wrd,
			int IndX);
		@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
		boolean Get_Bit(long Wrd,
			int IndX);

		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default void Itr_StRNd(Bool$ Fun,byte Wrd,
			int IndX,int Nd)
		{
			for(;IndX<Nd
				;IndX+=1)
			{Fun.Bool$(Get_Bit(Wrd,IndX));}
		}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default void Itr_StRNd(Bool$ Fun,short Wrd,
			int IndX,int Nd)
		{
			for(;IndX<Nd
				;IndX+=1)
			{Fun.Bool$(Get_Bit(Wrd,IndX));}
		}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default void Itr_StRNd(Bool$ Fun,int Wrd,
			int IndX,int Nd)
		{
			for(;IndX<Nd
				;IndX+=1)
			{Fun.Bool$(Get_Bit(Wrd,IndX));}
		}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default void Itr_StRNd(Bool$ Fun,long Wrd,
			int IndX,int Nd)
		{
			for(;IndX<Nd
				;IndX+=1)
			{Fun.Bool$(Get_Bit(Wrd,IndX));}
		}
			@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			default void Itr_Nd(Bool$ Fun,byte Wrd,
				int Nd)
			{Itr_StRNd(Fun,Wrd,0,Nd);}
			@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			default void Itr_Nd(Bool$ Fun,short Wrd,
				int Nd)
			{Itr_StRNd(Fun,Wrd,0,Nd);}
			@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			default void Itr_Nd(Bool$ Fun,int Wrd,
				int Nd)
			{Itr_StRNd(Fun,Wrd,0,Nd);}
			@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			default void Itr_Nd(Bool$ Fun,long Wrd,
				int Nd)
			{Itr_StRNd(Fun,Wrd,0,Nd);}
			@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			default void Itr_StRt(Bool$ Fun,byte Wrd,
				int IndX)
			{Itr_StRNd(Fun,Wrd,IndX,8);}
			@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			default void Itr_StRt(Bool$ Fun,short Wrd,
				int IndX)
			{Itr_StRNd(Fun,Wrd,IndX,16);}
			@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			default void Itr_StRt(Bool$ Fun,int Wrd,
				int IndX)
			{Itr_StRNd(Fun,Wrd,IndX,32);}
			@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			default void Itr_StRt(Bool$ Fun,long Wrd,
				int IndX)
			{Itr_StRNd(Fun,Wrd,IndX,64);}
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				default void Itr(Bool$ Fun,byte Wrd)
				{Itr_StRt(Fun,Wrd,0);}
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				default void Itr(Bool$ Fun,short Wrd)
				{Itr_StRt(Fun,Wrd,0);}
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				default void Itr(Bool$ Fun,int Wrd)
				{Itr_StRt(Fun,Wrd,0);}
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				default void Itr(Bool$ Fun,long Wrd)
				{Itr_StRt(Fun,Wrd,0);}

		BItr_IndX
			LFt=new BItr_IndX()
			{
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				public boolean Get_Bit(byte Wrd,
					int IndX)
				{return Get_Bit_LFt(Wrd,IndX);}
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				public boolean Get_Bit(short Wrd,
					int IndX)
				{return Get_Bit_LFt(Wrd,IndX);}
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				public boolean Get_Bit(int Wrd,
					int IndX)
				{return Get_Bit_LFt(Wrd,IndX);}
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				public boolean Get_Bit(long Wrd,
					int IndX)
				{return Get_Bit_LFt(Wrd,IndX);}
			},
			RIt=new BItr_IndX()
			{
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				public boolean Get_Bit(byte Wrd,
					int IndX)
				{return Get_Bit_RIt(Wrd,IndX);}
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				public boolean Get_Bit(short Wrd,
					int IndX)
				{return Get_Bit_RIt(Wrd,IndX);}
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				public boolean Get_Bit(int Wrd,
					int IndX)
				{return Get_Bit_RIt(Wrd,IndX);}
				@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				public boolean Get_Bit(long Wrd,
					int IndX)
				{return Get_Bit_RIt(Wrd,IndX);}
			};
	}
}