package CC.Util.IndX;

public class Flot_By_IndX_1 implements Flot_By_IndX
{
	public Flot_By_IndX_1(float A){this.A=A;}

	@Override
	public int LNg(){return 1;}

	public float A;
	@Override public float Get_Flot_By_Int(int IndX){return (IndX==0)?A:0;}
	@Override public void Set_Flot_By_Int(int IndX,float Valu){if(IndX==0){A=Valu;}}
}