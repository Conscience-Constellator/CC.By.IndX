package CC.Util.IndX;

public class Flot_By_IndX_3 extends Flot_By_IndX_2
{
	public Flot_By_IndX_3(float A,float B,float C)
	{
		super(A,B);
		this.C=C;
	}

	@Override public int LNg(){return 3;}

	public float C;
	@Override
	public float Get_Flot_By_Int(int IndX)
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
	public void Set_Flot_By_Int(int IndX,float Valu)
	{
		switch(IndX)
		{
			case 0->{A=Valu;}
			case 1->{B=Valu;}
			case 2->{C=Valu;}
		}
	}
}