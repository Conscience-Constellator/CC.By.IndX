package CC.Util.IndX;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.X.Nevr_Neds_Ovrid;
import CC.Util.By.Get.Get_Dubl_By_Int;
import CC.Util.By.LMNt.Set_Stord_Dubl_By_Q;

public interface Dubl_By_IndX extends
		Q_By_IndX<Double,Get_Dubl_By_Int>,
		Set_Stord_Dubl_By_Q
{
	@Override
	@Nevr_Neds_Ovrid
	default Double Get_Point_By_Bool(boolean By){return Get_Dubl_By_Int((By)?1:0);}
}