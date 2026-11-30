/*
 * This file is part of the Yildiz-Engine project, licenced under the MIT License  (MIT)
 *  Copyright (c) 2026 Grégory Van den Borre
 *  More infos available: https://engine.yildiz-games.be
 *  Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated
 *  documentation files (the "Software"), to deal in the Software without restriction, including without limitation
 *  the rights to use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies of the Software, and to
 *  permit persons to whom the Software is furnished to do so, subject to the following conditions: The above copyright
 *  notice and this permission notice shall be included in all copies or substantial portions of the  Software.
 *  THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE
 *  WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS
 *  OR COPYRIGHT  HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR
 *  OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 *
 */

package be.yildizgames.common.input;

/**
 * Notify when the controller is updated.
 *
 * @author Grégory Van den Borre
 */
public interface ControllerListener {

    /**
     * Triggered when the controller gets connected.
     */
    default void controllerConnected(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller gets disconnected.
     */
    default void controllerDisconnected(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller button 1 is pressed.
     */
    default void controllerPress1(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller button 1 is released.
     */
    default void controllerRelease1(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller button 2 is pressed.
     */
    default void controllerPress2(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller button 2 is released.
     */
    default void controllerRelease2(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller button 3 is pressed.
     */
    default void controllerPress3(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller button 3 is released.
     */
    default void controllerRelease3(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller button 4 is pressed.
     */
    default void controllerPress4(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller button 4 is released.
     */
    default void controllerRelease4(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller button L1 is pressed.
     */
    default void controllerPressL1(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller button L1 is released.
     */
    default void controllerReleaseL1(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller button R1 is pressed.
     */
    default void controllerPressR1(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller button R1 is released.
     */
    default void controllerReleaseR1(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller button L2 is pressed.
     */
    default void controllerPressL2(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller button L2 is released.
     */
    default void controllerReleaseL2(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller button R2 is pressed.
     */
    default void controllerPressR2(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller button R2 is released.
     */
    default void controllerReleaseR2(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller button start is pressed.
     */
    default void controllerPressStart(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller button start is released.
     */
    default void controllerReleaseStart(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller button select is pressed.
     */
    default void controllerPressSelect(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller button select is released.
     */
    default void controllerReleaseSelect(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller dpad left is pressed.
     */
    default void controllerPressLeft(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller dpad left is released.
     */
    default void controllerReleaseLeft(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller dpad up left is pressed.
     */
    default void controllerPressUpLeft(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller dpad up left is released.
     */
    default void controllerReleaseUpLeft(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller dpad down left is pressed.
     */
    default void controllerPressDownLeft(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller dpad down left is released.
     */
    default void controllerReleaseDownLeft(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller dpad up is pressed.
     */
    default void controllerPressUp(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller dpad up is released.
     */
    default void controllerReleaseUp(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller dpad right is pressed.
     */
    default void controllerPressRight(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller dpad right is released.
     */
    default void controllerReleaseRight(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller dpad up right is pressed.
     */
    default void controllerPressUpRight(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller dpad up right is released.
     */
    default void controllerReleaseUpRight(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller dpad down right is pressed.
     */
    default void controllerPressDownRight(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller dpad down right is released.
     */
    default void controllerReleaseDownRight(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller dpad down is pressed.
     */
    default void controllerPressDown(ControllerDevice controller) {
    }

    /**
     * Triggered when the controller dpad down is released.
     */
    default void controllerReleaseDown(ControllerDevice controller) {
    }

    default void controllerPressLeftStickLeft(ControllerDevice controller) {
    }

    default void controllerReleaseLeftStickLeft(ControllerDevice controller) {
    }

    default void controllerPressLeftStickRight(ControllerDevice controller) {
    }

    default void controllerReleaseLeftStickRight(ControllerDevice controller) {
    }

    default void controllerPressLeftStickUp(ControllerDevice controller) {
    }

    default void controllerReleaseLeftStickUp(ControllerDevice controller) {
    }

    default void controllerPressLeftStickDown(ControllerDevice controller) {
    }

    default void controllerReleaseLeftStickDown(ControllerDevice controller) {
    }
}
