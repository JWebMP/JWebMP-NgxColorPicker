package com.jwebmp.plugins.angular.colorpicker;

/**
 * The values accepted by the {@code cpPosition} input of the ngx-color-picker directive.
 */
public enum NgxColorPickerPosition
{
    Auto("auto"),
    Top("top"),
    Bottom("bottom"),
    Left("left"),
    Right("right"),
    TopLeft("top-left"),
    TopRight("top-right"),
    BottomLeft("bottom-left"),
    BottomRight("bottom-right");

    private final String value;

    NgxColorPickerPosition(String value)
    {
        this.value = value;
    }

    @Override
    public String toString()
    {
        return value;
    }
}
