package Interface;
@FunctionalInterface
public interface Phone {
	void calling(int rate);
	default void msg()
	{
		System.out.println("2 Rs");
	}
}
