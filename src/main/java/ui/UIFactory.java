package ui;
// package for UI abstract factory

/** Abstract Factory: creates a family of UI components */
public interface UIFactory {
    /** @return a Button instance (matching the chosen theme) */
    Button createButton();

    /** @return a Checkbox instance (matching the chosen theme) */
    Checkbox createCheckbox();
}