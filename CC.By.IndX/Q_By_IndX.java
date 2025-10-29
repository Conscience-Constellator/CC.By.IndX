package CC.Util.IndX;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.Util.By.Grup.Set_Prim_By_Prim;
import CC.$.Q$.*;
import CC.Util.LNg_Havr;

public interface Q_By_IndX<Valu_Typ,From_Typ> extends
	Set_Prim_By_Prim<Number,Valu_Typ,From_Typ>,LNg_Havr
{
	@Override @Nevr_Neds_Ovrid default int Valu_Num(){return LNg();}
	@Lin_Dclar @Nevr_Neds_Ovrid default boolean Has_Valu_Int(int By){return By<LNg();}
		@Lin_Dclar @Nevr_Neds_Ovrid default boolean Has_Valu_Bool(boolean By){return Has_Valu_Int((By)?1:0);}
		@Lin_Dclar @Nevr_Neds_Ovrid default boolean Has_Valu_ChR(char By){return Has_Valu_Int(By);}
		@Lin_Dclar @Nevr_Neds_Ovrid default boolean Has_Valu_Flot(float By){return Has_Valu_Int((int)By);}
		@Lin_Dclar @Nevr_Neds_Ovrid default boolean Has_Valu_Dubl(double By){return Has_Valu_Int((int)By);}
		@Lin_Dclar @Nevr_Neds_Ovrid default boolean Has_Valu_Byt(byte By){return Has_Valu_Int(By);}
		@Lin_Dclar @Nevr_Neds_Ovrid default boolean Has_Valu_Short(short By){return Has_Valu_Int(By);}
		@Lin_Dclar @Nevr_Neds_Ovrid default boolean Has_Valu_Long(long By){return Has_Valu_Int((int)By);}
		@Override @Nevr_Neds_Ovrid default boolean Has_Valu_Point(Number By){return Has_Valu_Int(By.intValue());}

	@Override @Nevr_Neds_Ovrid default void Itr_Bool(Bool$ In){for(int IndX=0;IndX<LNg();IndX+=1){In.Bool$(Get_Bool_By_Int(IndX));}}
	@Override @Nevr_Neds_Ovrid default void Itr_ChR(ChR$ In){for(int IndX=0;IndX<LNg();IndX+=1){In.ChR$(Get_ChR_By_Int(IndX));}}
	@Override @Nevr_Neds_Ovrid default void Itr_Flot(Flot$ In){for(int IndX=0;IndX<LNg();IndX+=1){In.Flot$(Get_Flot_By_Int(IndX));}}
	@Override @Nevr_Neds_Ovrid default void Itr_Dubl(Dubl$ In){for(int IndX=0;IndX<LNg();IndX+=1){In.Dubl$(Get_ChR_By_Int(IndX));}}
	@Override @Nevr_Neds_Ovrid default void Itr_Byt(Byt$ In){for(int IndX=0;IndX<LNg();IndX+=1){In.Byt$(Get_Byt_By_Int(IndX));}}
	@Override @Nevr_Neds_Ovrid default void Itr_Short(Short$ In){for(int IndX=0;IndX<LNg();IndX+=1){In.Short$(Get_Short_By_Int(IndX));}}
	@Override @Nevr_Neds_Ovrid default void Itr_Int(Int$ In){for(int IndX=0;IndX<LNg();IndX+=1){In.Int$(Get_Int_By_Int(IndX));}}
	@Override @Nevr_Neds_Ovrid default void Itr_Long(Long$ In){for(int IndX=0;IndX<LNg();IndX+=1){In.Long$(Get_Long_By_Int(IndX));}}
	@Override @Nevr_Neds_Ovrid default void Itr_Point(Point$<Valu_Typ> In){for(int IndX=0;IndX<LNg();IndX+=1){In.Point$(Get_Point_By_Int(IndX));}}

//	@Lin_Dclar @Nevr_Neds_Ovrid default void Set_Lit_StRt(int IndX,Valu_Typ Valu){Set_Lit_Rang(IndX,LNg(),Valu);}
//	@Lin_Dclar @Nevr_Neds_Ovrid default void Set_Lit_Nd(int Nd,Valu_Typ Valu){Set_Lit_Rang(0,Nd,Valu);}
//	@Lin_Dclar @Nevr_Neds_Ovrid default void Set_Sorc_StRt(int IndX,Get_Prim_By_Int<Valu_Typ> Sorc){Set_Sorc_Rang(IndX,LNg(),Sorc);}
//	@Lin_Dclar @Nevr_Neds_Ovrid default void Set_Sorc_Nd(int Nd,Get_Prim_By_Int<Valu_Typ> Sorc){Set_Sorc_Rang(0,Nd,Sorc);}
}