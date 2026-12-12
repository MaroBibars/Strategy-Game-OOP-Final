package MidtermOOP;

/**
 *
 * @author marwanbibars
 */
public interface IMove {
    public void Move(int x, int y);
    public void Move(Entity target);
    public void Stop();
}
