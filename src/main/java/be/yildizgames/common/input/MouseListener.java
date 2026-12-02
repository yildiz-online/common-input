/*
 * This file is part of the Yildiz-Engine project, licenced under the MIT License  (MIT)
 *
 *  Copyright (c) 2026 Grégory Van den Borre
 *
 *  More infos available: https://engine.yildiz-games.be
 *
 *  Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated
 *  documentation files (the "Software"), to deal in the Software without restriction, including without
 *  limitation the rights to use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies
 *  of the Software, and to permit persons to whom the Software is furnished to do so,
 *  subject to the following conditions:
 *
 *  The above copyright notice and this permission notice shall be included in all copies or substantial
 *  portions of the Software.
 *
 *  THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE
 *  WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS
 *  OR COPYRIGHT  HOLDERS BE LIABLE FOR ANY CLAIM,
 *  DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 *  OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE  SOFTWARE.
 *
 */

package be.yildizgames.common.input;

/**
 * Listener notified when a mouse event occurs.
 *
 * @author Grégory Van den Borre
 */
public interface MouseListener {

    /**
     * Called when the mouse is moved.
     *
     * @param x Current mouse x position.
     * @param y Current mouse y position.
     */
    void move(int x, int y);


    /**
     * Called when the left button of the mouse is pressed.
     */
    default void clickLeft() {

    }

    /**
     * Called when the right button of the mouse is pressed.
     *
     * @param x Mouse x position when the click is done.
     * @param y Mouse y position when the click is done.
     */
    default void clickRight(int x, int y) {

    }

    /**
     * Called when the left button of the mouse is pressed.
     * The default implementation is empty.
     *
     * @param x Mouse x position when the click is done.
     * @param y Mouse y position when the click is done.
     */
    default void clickLeftAt(int x, int y) {
        //Default empty implementation.
    }

    /**
     * Called when left button of the mouse is released.
     *
     * @param x Mouse x position when the click is release.
     * @param y Mouse y position when the click is release.
     */
    default void mouseLeftReleased(int x, int y) {
        //Default empty implementation.
    }

    /**
     * Called when right button of the mouse is released.
     *
     * @param x Mouse x position when the click is release.
     * @param y Mouse y position when the click is release.
     */
    default void mouseRightReleased(int x, int y) {
        //Default empty implementation.
    }

    /**
     * Method called when the wheel is scrolled.
     *
     * @param x     Mouse x position while the wheel is scrolled.
     * @param y     Mouse y position while the wheel is scrolled.
     * @param count How many times the wheel is rolled.
     */
    default void scroll(int x, int y, int count) {

    }
}
