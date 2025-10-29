package CC.Util.IndX;

import CC.COd.Lin_DclAr;

import CC.Util.By.Set.Set_Point_By_Int;
import CC.$.Q$Q_Grup.Prim$Prim;
import CC.$.Q$Q.Int$Point;

public interface Point_By_IndX<Valu_Typ> extends
	Set_Point_By_Int<Valu_Typ,Int$Point<Valu_Typ>>,
	Q_By_IndX<Valu_Typ,Int$Point<Valu_Typ>>
{
	@Lin_DclAr
	default void Set_Point_By_Long_Rang_Sorc(long IndX,long Nd,Prim$Prim Sorc)
	{
		for(;IndX<Nd;IndX+=1){}
	}
		@Lin_DclAr
		default void Set_Sorc_StRt(long StRt,Prim$Prim Sorc){Set_Point_By_Long_Rang_Sorc(StRt,LNg(),Sorc);}
		@Lin_DclAr
		default void Set_Sorc_Nd(long Nd,Prim$Prim Sorc){Set_Point_By_Long_Rang_Sorc(0,Nd,Sorc);}
//	@Override
//	@Nevr_Neds_Ovrid
//	default void Set_Sorc(Prim$Prim<Integer,Valu_Typ> Sorc)
//	{
//		Set_Sorc_StRt(0,Sorc);
//	}
}