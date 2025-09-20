package ui.light;
// package for light theme factory

import ui.*;

/** Concrete Factory: LightUIFactory */
public final class LightUIFactory implements UIFactory {
    @Override
    public Button createButton() {
        return new LightButton(); // produces a light button
    }

    @Override
    public Checkbox createCheckbox() {
        return new LightCheckbox(); // produces a light checkbox
    }
}
