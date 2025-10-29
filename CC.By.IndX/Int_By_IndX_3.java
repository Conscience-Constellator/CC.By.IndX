package CC.Util.IndX;

public class Int_By_IndX_3 extends Int_By_IndX_2
{
	public Int_By_IndX_3(int A,int B,int C)
	{
		super(A,B);
		this.C=C;
	}

	@Override public int LNg(){return 3;}

	public int C;
	@Override
	public int Get_Int_By_Int(int IndX)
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
	public void Set_Int_By_Int(int IndX,int Valu)
	{
		switch(IndX)
		{
			case 0->{A=Valu;}
			case 1->{B=Valu;}
			case 2->{C=Valu;}
		}
	}
}