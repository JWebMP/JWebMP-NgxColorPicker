package com.jwebmp.plugins.angular.colorpicker;

import java.util.Locale;

/**
 * The values accepted by the {@code cpDialogDisplay} input of the ngx-color-picker directive.
 */
public enum NgxColorPickerDialogDisplay
{
    Popup,
    Inline;

    @Override
    public String toString()
    {
        return name().toLowerCase(Locale.ROOT);
    }
}
