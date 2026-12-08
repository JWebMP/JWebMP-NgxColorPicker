package com.jwebmp.plugins.angular.colorpicker;

import java.util.Locale;

/**
 * The values accepted by the {@code cpColorMode} input of the ngx-color-picker directive.
 */
public enum NgxColorPickerColorMode
{
    Color,
    Grayscale,
    Presets;

    @Override
    public String toString()
    {
        return name().toLowerCase(Locale.ROOT);
    }
}
