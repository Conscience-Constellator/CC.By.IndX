package CC.Util.IndX;

public class Int_By_IndX_2 extends Int_By_IndX_1
{
	public Int_By_IndX_2(int A,int B)
	{
		super(A);
		this.B=B;
	}

	@Override public int LNg(){return 2;}

	public int B;
	@Override
	public int Get_Int_By_Int(int IndX)
	{
		return switch(IndX)
		{
			case 0->A;
			case 1->B;
			default->0;
		};
	}
	@Override
	public void Set_Int_By_Int(int IndX,int Valu)
	{
		switch(IndX)
		{
			case 0->{A=Valu;}
			case 1->{B=Valu;}
		}
	}
}