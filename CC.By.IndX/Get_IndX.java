package CC.Util.IndX;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import java.util.Collection;
import CC.Util.LNg_Havr;

public interface Get_IndX<Typ> extends LNg_Havr
{
//	Clas_Rap Class=Init_StRt_Nd(Get_IndX.class,
//		Clas_Rap.class,
//		Collection.class,
//		$Point.class,
//		List.class,
//		LNg_Havr.class
//	);/*Dep done*/

	Typ Get(int IndX);
		default Typ Out()
		{return Get(0);}

	@Lin_DclAr @Neds_Ovrid(NEds=Nutrl) @Finishd(Is_Finishd=false)
	default void Ad(Collection<Typ> To,int IndX,int Nd)
	{
		for(;IndX<Nd
			;IndX+=1)
		{To.add(Get(IndX));}
	}
		@Lin_DclAr @Neds_Ovrid(NEds=Nutrl) @Finishd(Is_Finishd=false)
		default void Ad_Nd(Collection<Typ> To,int Nd)
		{Ad(To,0,Nd);}
		@Lin_DclAr @Neds_Ovrid(NEds=Nutrl) @Finishd(Is_Finishd=false)
		default void Ad_StRt(Collection<Typ> To,int IndX)
		{Ad(To,IndX,LNg());}
		default void Ad(Collection<Typ> To)
		{Ad_Nd(To,0);}
}