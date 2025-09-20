package ui.dark;
// package for dark theme factory

import ui.*;

/** Concrete Factory: DarkUIFactory */
public final class DarkUIFactory implements UIFactory {
    @Override
    public Button createButton() {
        return new DarkButton(); // produces a dark button
    }

    @Override
    public Checkbox createCheckbox() {
        return new DarkCheckbox(); // produces a dark checkbox
    }
}