package CC.Util.IndX;

public class Long_By_IndX_1 implements Long_By_IndX
{
	public Long_By_IndX_1(long A){this.A=A;}

	@Override public int LNg(){return 1;}

	public long A;
	@Override public long Get_Long_By_Int(int IndX){return (IndX==0)?A:0;}
	@Override public void Set_Long_By_Int(int IndX,long Valu){if(IndX==0){A=Valu;}}
}