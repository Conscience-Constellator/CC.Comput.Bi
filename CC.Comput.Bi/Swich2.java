package CC.Encycloped.Abs.Org.Comput.Bi;

public class Swich2
{
	public boolean Swich;

	public boolean Bool2$1(boolean A,boolean B)
	{
		return
			(Swich&!A)|
			(Swich&B);
	}

	public Swich2(boolean Swich,
		boolean Invrt_A,boolean Invrt_B)
	{
		this.Swich=Swich;
	}
}