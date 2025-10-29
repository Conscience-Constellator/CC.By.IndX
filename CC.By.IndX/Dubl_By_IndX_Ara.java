package CC.Util.IndX;

public class Dubl_By_IndX_Ara
		implements Dubl_By_IndX
{
	public Dubl_By_IndX_Ara(double... List){this.List=List;}

	public double[] List;
		@Override public int LNg(){return List.length;}
		@Override public double Get_Dubl_By_Int(int IndX){return List[IndX];}
		@Override public void Set_Dubl_By_Int(int IndX,double Valu){List[IndX]=Valu;}
}