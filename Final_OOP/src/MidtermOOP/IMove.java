/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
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
