package CC.Util.IndX;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.X.Nevr_Neds_Ovrid;

public class Point_By_IndX_1<Valu_Typ> implements Point_By_IndX<Valu_Typ>
{
	public Point_By_IndX_1(Valu_Typ A){this.A=A;}

	public Valu_Typ A;
	@Override
	public Valu_Typ Get_Point_By_Int(int IndX)
	{
		if(IndX==0){return A;}
		else{return null;}
	}
	@Override
	@Nevr_Neds_Ovrid
	public void Set_Point_By_Int(int IndX,Valu_Typ Valu)
	{
		if(IndX==0){A=Valu;}
	}
}