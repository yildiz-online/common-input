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
 * Possible input on the keyboard.
 *
 * @author Grégory Van den Borre
 */
public enum KeyboardInput {

    /**
     * None.
     */
    NOTHING,

    /**
     * Main enter.
     */
    ENTER,

    /**
     * Control.
     */
    CTRL,

    /**
     * Shift, left or right.
     */
    SHIFT,

    /**
     * Escape.
     */
    ESC,

    /**
     * Tabulation.
     */
    TAB,

    /**
     * Arrow up.
     */
    UP,

    /**
     * Arrow down.
     */
    DOWN,

    /**
     * Arrow left.
     */
    LEFT,

    /**
     * Arrow right.
     */
    RIGHT,
    END,
    INSERT,
    F1,
    F2,
    F3,
    F4,
    F5,
    F6,
    F7,
    F8,
    F9,
    F10,
    F11,
    F12,
    PRINT_SCREEN,
    HOME,
    PAGE_UP,
    PAGE_DOWN,
    BREAK,
    ALT,
    AT,
    PAUSE,
    A,
    Q,
    W,
    E,
    R,
    T,
    Y,
    U,
    I,
    O,
    P,
    OPEN_BRACKET,
    CLOSE_BRACKET,
    BACK_SLASH,
    S,
    D,
    F,
    G,
    H,
    J,
    K,
    L,
    SEMICOLON,
    QUOTE,
    Z,
    X,
    C,
    V,
    B,
    N,
    M,
    COMMA,
    PERIOD,
    SLASH,
    BACK_QUOTE,
    DIGIT1,
    DIGIT2,
    DIGIT3,
    DIGIT4,
    DIGIT5,
    DIGIT6,
    DIGIT7,
    DIGIT8,
    DIGIT9,
    DIGIT0,
    SUBTRACT,
    EQUALS,
    SPACE,
    BACK_SPACE,
    EXCLAMATION,
    INTERROGATION,
    PLUS,
    MINUS,
    STAR,
    AMPERSAND,
    DOLLAR,
    DELETE,
    UNDERSCORE, PIPE;

    public static KeyboardInput fromChar(char c) {
        return switch (c) {
            case 'q' -> KeyboardInput.Q;
            case 'w' -> KeyboardInput.W;
            case 'e' -> KeyboardInput.E;
            case 'r' -> KeyboardInput.R;
            case 't' -> KeyboardInput.T;
            case 'y' -> KeyboardInput.Y;
            case 'u' -> KeyboardInput.U;
            case 'i' -> KeyboardInput.I;
            case 'o' -> KeyboardInput.O;
            case 'p' -> KeyboardInput.P;
            case 'a' -> KeyboardInput.A;
            case 's' -> KeyboardInput.S;
            case 'd' -> KeyboardInput.D;
            case 'f' -> KeyboardInput.F;
            case 'g' -> KeyboardInput.G;
            case 'h' -> KeyboardInput.H;
            case 'j' -> KeyboardInput.J;
            case 'k' -> KeyboardInput.K;
            case 'm' -> KeyboardInput.M;
            case 'n' -> KeyboardInput.N;
            case '0' -> KeyboardInput.DIGIT0;
            case '1' -> KeyboardInput.DIGIT1;
            case '2' -> KeyboardInput.DIGIT2;
            case '3' -> KeyboardInput.DIGIT3;
            case '4' -> KeyboardInput.DIGIT4;
            case '5' -> KeyboardInput.DIGIT5;
            case '6' -> KeyboardInput.DIGIT6;
            case '7' -> KeyboardInput.DIGIT7;
            case '8' -> KeyboardInput.DIGIT8;
            case '9' -> KeyboardInput.DIGIT9;
            case '-' -> KeyboardInput.SUBTRACT;
            case '_' -> KeyboardInput.UNDERSCORE;
            case '.' -> KeyboardInput.PERIOD;
            case '?' -> KeyboardInput.INTERROGATION;
            case ',' -> KeyboardInput.COMMA;
            case '!' -> KeyboardInput.EXCLAMATION;
            case '+' -> KeyboardInput.PLUS;
            case '*' -> KeyboardInput.STAR;
            case '/' -> KeyboardInput.SLASH;
            case '=' -> KeyboardInput.EQUALS;
            case '\\' -> KeyboardInput.BACK_SLASH;
            case '|' -> KeyboardInput.PIPE;
            case '$' -> KeyboardInput.DOLLAR;
            case '&' -> KeyboardInput.AMPERSAND;
            //FIXME add missing entries
            default -> KeyboardInput.NOTHING;
        };
    }
}
