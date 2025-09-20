package ui.light;
// package for light theme components

import ui.Button;

/** Concrete product: Light Button */
public final class LightButton implements Button {
    @Override
    public String render() {
        return "[Light Button]"; // text representation
    }
}