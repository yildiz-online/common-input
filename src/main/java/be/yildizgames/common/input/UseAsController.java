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
 * Simulate a controller with another device.
 * @param <F> Real device to use.
 *
 * @author Grégory Van den Borre
 */
public abstract class UseAsController<F> implements UseAs<F, ControllerInput> {

    @Override
    public ControllerInput from(F from) {
        if(from == left()) {
            return ControllerInput.LEFT;
        } else if (from == right()) {
            return ControllerInput.RIGHT;
        } else if (from == up()) {
            return ControllerInput.UP;
        } else if (from == down()) {
            return ControllerInput.DOWN;
        } else if (from == button1()) {
            return ControllerInput.BUTTON1;
        } else if (from == button2()) {
            return ControllerInput.BUTTON2;
        } else if (from == button3()) {
            return ControllerInput.BUTTON3;
        } else if (from == button4()) {
            return ControllerInput.BUTTON4;
        } else if (from == buttonL1()) {
            return ControllerInput.BUTTON_L1;
        } else if (from == buttonL2()) {
            return ControllerInput.BUTTON_L2;
        } else if (from == buttonR1()) {
            return ControllerInput.BUTTON_R1;
        } else if (from == buttonR2()) {
            return ControllerInput.BUTTON_R2;
        } else if (from == buttonStart()) {
            return ControllerInput.START;
        } else if(from == buttonSelect()) {
            return ControllerInput.SELECT;
        }
        return ControllerInput.NOTHING;
    }

    protected abstract F left();
    protected abstract F right();
    protected abstract F up();
    protected abstract F down();
    protected abstract F start();
    protected abstract F select();
    protected abstract F button1();
    protected abstract F button2();
    protected abstract F button3();
    protected abstract F button4();
    protected abstract F buttonL1();
    protected abstract F buttonL2();
    protected abstract F buttonR1();
    protected abstract F buttonR2();
    protected abstract F buttonStart();
    protected abstract F buttonSelect();

}
