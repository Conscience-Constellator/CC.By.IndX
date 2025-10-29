package CC.Util.IndX;

public class Flot_By_IndX_2 extends Flot_By_IndX_1
{
	public Flot_By_IndX_2(float A,float B)
	{
		super(A);
		this.B=B;
	}

	@Override public int LNg(){return 2;}

	public float B;
	@Override
	public float Get_Flot_By_Int(int IndX)
	{
		return switch(IndX)
		{
			case 0->A;
			case 1->B;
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
		}
	}
}