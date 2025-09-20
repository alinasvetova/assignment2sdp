package ui.light;
// package for light theme components

import ui.Checkbox;

/** Concrete product: Light Checkbox */
public final class LightCheckbox implements Checkbox {
    @Override
    public String render() {
        return "( ) Light Checkbox"; // text representation
    }
}