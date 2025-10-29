package CC.Util.IndX;

public class Int_By_IndX_1 implements Int_By_IndX
{
	public Int_By_IndX_1(int A){this.A=A;}

	@Override public int LNg(){return 1;}

	public int A;
	@Override public int Get_Int_By_Int(int IndX){return (IndX==0)?A:0;}
	@Override public void Set_Int_By_Int(int IndX,int Valu){if(IndX==0){A=Valu;}}
}