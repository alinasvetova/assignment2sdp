package ui.dark;
// package for dark theme components

import ui.Checkbox;

/** Concrete product: Dark Checkbox */
public final class DarkCheckbox implements Checkbox {
    @Override
    public String render() {
        return "[x] Dark Checkbox"; // text representation
    }
}