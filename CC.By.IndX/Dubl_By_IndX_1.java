package CC.Util.IndX;

public class Dubl_By_IndX_1
	implements Dubl_By_IndX
{
	@Override
	public int LNg()
	{return 1;}

	public double A;
		@Override
		public double Get_Dubl_By_Int(int IndX)
		{
			switch(IndX)
			{
				case 0:{return A;}
				default:return 0;
			}
		}
		@Override
		public void Set_Dubl_By_Int(int IndX,double ValU)
		{
			switch(IndX)
			{
				case 0:
				{
					A=ValU;
					break;
				}
				default:
				{}
			}
		}

	public Dubl_By_IndX_1(double A)
	{this.A=A;}
	public Dubl_By_IndX_1()
	{this(0);}
}