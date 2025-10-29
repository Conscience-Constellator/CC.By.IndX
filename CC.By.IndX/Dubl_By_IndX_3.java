package CC.Util.IndX;

public class Dubl_By_IndX_3 extends Dubl_By_IndX_2
{
	public Dubl_By_IndX_3(double A,double B,double C)
	{
		super(A,B);
		this.C=C;
	}

	@Override
	public int LNg(){return 3;}

	public double C;
	@Override
	public double Get_Dubl_By_Int(int IndX)
	{
		return switch(IndX)
		{
			case 0->A;
			case 1->B;
			case 2->C;
			default->0;
		};
	}
	@Override
	public void Set_Dubl_By_Int(int IndX,double ValU)
	{
		switch(IndX)
		{
			case 0->{A=ValU;}
			case 1->{B=ValU;}
			case 2->{C=ValU;}
		}
	}
}