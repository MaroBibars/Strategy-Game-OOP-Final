/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exceptions;

/**
 *
 * @author kenzyelsebaie
 */
// thrown when the player wants to train or buy something but has no food or gold
public class NotEnoughResourcesException extends Exception {

    public NotEnoughResourcesException() {
        super();
    }

    public NotEnoughResourcesException(String s) {
        super(s);
    }
}
