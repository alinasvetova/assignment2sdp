package ui.dark;
// package for dark theme components

import ui.Button;

/** Concrete product: Dark Button */
public final class DarkButton implements Button {
    @Override
    public String render() {
        return "[Dark Button]"; // text representation
    }
}