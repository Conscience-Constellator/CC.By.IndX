package CC.Util.IndX;

public class Long_By_IndX_3 extends Long_By_IndX_2
{
	public Long_By_IndX_3(long A,long B,long C)
	{
		super(A,B);
		this.C=C;
	}

	@Override public int LNg(){return 3;}

	public long C;
	@Override
	public long Get_Long_By_Int(int IndX)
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
	public void Set_Long_By_Int(int IndX,long Valu)
	{
		switch(IndX)
		{
			case 0->{A=Valu;}
			case 1->{B=Valu;}
			case 2->{C=Valu;}
		}
	}
}