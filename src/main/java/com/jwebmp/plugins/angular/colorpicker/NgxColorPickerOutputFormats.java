package com.jwebmp.plugins.angular.colorpicker;

import java.util.Locale;

/**
 * The values accepted by the {@code cpOutputFormat} input of the ngx-color-picker directive.
 */
public enum NgxColorPickerOutputFormats
{
    Auto,
    Hex,
    Rgba,
    Hsla;

    /**
     * Resolves an output format by name, ignoring case.
     *
     * @param value the format name, e.g. {@code "hex"}
     * @return the matching format
     * @throws IllegalArgumentException when the value is blank or not a supported output format (for example {@code cmyk})
     */
    public static NgxColorPickerOutputFormats parse(String value)
    {
        if (value != null)
        {
            String normalized = value.trim()
                                     .toLowerCase(Locale.ROOT);
            for (NgxColorPickerOutputFormats format : values())
            {
                if (format.toString()
                          .equals(normalized))
                {
                    return format;
                }
            }
        }
        throw new IllegalArgumentException("Unsupported ngx-color-picker output format '" + value + "', expected one of auto, hex, rgba, hsla");
    }

    @Override
    public String toString()
    {
        return name().toLowerCase(Locale.ROOT);
    }
}
