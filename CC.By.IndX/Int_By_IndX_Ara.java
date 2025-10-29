package CC.Util.IndX;

public class Int_By_IndX_Ara implements Int_By_IndX
{
	public Int_By_IndX_Ara(int... List){this.List=List;}

	public int[] List;
		@Override public int LNg(){return List.length;}
		@Override public int Get_Int_By_Int(int IndX){return List[IndX];}
		@Override public void Set_Int_By_Int(int IndX,int Valu){List[IndX]=Valu;}
}