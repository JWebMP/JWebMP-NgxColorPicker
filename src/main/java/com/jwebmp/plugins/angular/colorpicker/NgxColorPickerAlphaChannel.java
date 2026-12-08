package com.jwebmp.plugins.angular.colorpicker;

import java.util.Locale;

/**
 * The values accepted by the {@code cpAlphaChannel} input of the ngx-color-picker directive.
 */
public enum NgxColorPickerAlphaChannel
{
    Enabled,
    Disabled,
    Always,
    Forced;

    @Override
    public String toString()
    {
        return name().toLowerCase(Locale.ROOT);
    }
}
