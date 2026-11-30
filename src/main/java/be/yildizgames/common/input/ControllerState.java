package be.yildizgames.common.input;

/**
 * @author Grégory Van den Borre
 */
public interface ControllerState {

    boolean pressed(ControllerInput input);
}
