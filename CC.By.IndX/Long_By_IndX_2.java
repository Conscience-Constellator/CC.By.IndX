package CC.Util.IndX;

public class Long_By_IndX_2 extends Long_By_IndX_1
{
	public Long_By_IndX_2(long A,long B)
	{
		super(A);
		this.B=B;
	}

	@Override public int LNg(){return 2;}

	public long B;
	@Override
	public long Get_Long_By_Int(int IndX)
	{
		return switch(IndX)
				{
					case 0->A;
					case 1->B;
					default->0;
				};
	}
	@Override
	public void Set_Long_By_Int(int IndX,long Valu)
	{
		switch(IndX)
		{
			case 0->{A=Valu;}
			case 1->{B=Valu;}
		}
	}
}