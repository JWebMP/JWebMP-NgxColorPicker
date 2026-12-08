package com.jwebmp.plugins.angular.colorpicker;

import com.google.common.base.Strings;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.angular.client.services.interfaces.INgComponent;
import com.jwebmp.core.base.html.inputs.InputColourType;
import lombok.Getter;

import java.util.List;
import java.util.regex.Pattern;

/**
 * An input element carrying the {@code colorPicker} directive of ngx-color-picker.
 * <p>
 * Since ngx-color-picker 18 the library exports a standalone {@code ColorPickerDirective}; this wrapper adds it to
 * the {@code imports} array of the generated standalone component instead of importing the removed
 * {@code ColorPickerModule}. {@link #bind(String)} renders the two-way binding {@code [(colorPicker)]="variable"}.
 * <p>
 * Inputs that are restricted by the directive (output format, alpha channel, colours) are validated when set, and an
 * unsupported value is rejected with an {@link IllegalArgumentException} rather than rendered into the template.
 */
@NgImportReference(value = "ColorPickerDirective", reference = "ngx-color-picker")
@NgImportModule("ColorPickerDirective")
@Getter
public class NgxColorPicker<J extends NgxColorPicker<J>> extends InputColourType<J> implements INgComponent<J>
{
    /**
     * Hex (3, 6 or 8 digits), rgb(a) and hsl(a) strings, the formats the directive's string parser understands.
     */
    private static final Pattern COLOUR = Pattern.compile(
            "#(?:[0-9a-fA-F]{3}|[0-9a-fA-F]{6}|[0-9a-fA-F]{8})"
            + "|rgba?\\(\\s*\\d{1,3}\\s*,\\s*\\d{1,3}\\s*%?\\s*,\\s*\\d{1,3}\\s*%?\\s*(?:,\\s*\\d+(?:\\.\\d+)?\\s*)?\\)"
            + "|hsla?\\(\\s*\\d{1,3}\\s*,\\s*\\d{1,3}\\s*%\\s*,\\s*\\d{1,3}\\s*%\\s*(?:,\\s*\\d+(?:\\.\\d+)?\\s*)?\\)");

    private String colorBind;
    private String value;
    private Boolean showBackground;

    /**
     * Width of the dialog in pixels, rendered as e.g. {@code '230px'}.
     */
    private Integer cpWidth;
    /**
     * Height of the dialog in pixels, rendered as e.g. {@code '320px'}.
     */
    private Integer cpHeight;
    private Boolean cpToggle;
    private Boolean cpDisabled;
    private Boolean cpCmykEnabled;
    private NgxColorPickerOutputFormats cpOutputFormat;
    private NgxColorPickerAlphaChannel cpAlphaChannel;
    private NgxColorPickerColorMode cpColorMode;
    private NgxColorPickerDialogDisplay cpDialogDisplay;
    private String cpFallbackColor;
    private NgxColorPickerPosition cpPosition;
    /**
     * Dialog offset as a percentage, rendered as e.g. {@code '10%'}.
     */
    private Double cpPositionOffset;
    private Boolean cpPositionRelativeToArrow;
    private String cpPresetLabel;
    private List<String> cpPresetColors;
    private Boolean cpDisableInput;
    /**
     * Angular expression resolving to the elements that must not close the dialog, passed through unquoted.
     */
    private String cpIgnoredElements;
    private Boolean cpSaveClickOutside;
    private Boolean cpCloseClickOutside;
    private Boolean cpEyeDropper;

    private Boolean cpCancelButton;
    private String cpCancelButtonText;
    private String cpCancelButtonClass;

    private Boolean cpOkButton;
    private String cpOkButtonText;
    private String cpOkButtonClass;

    private Boolean cpAddColorButton;
    private String cpAddColorButtonText;
    private String cpAddColorButtonClass;

    public NgxColorPicker()
    {

    }

    @Override
    protected void init()
    {
        if (Boolean.TRUE.equals(showBackground) && !Strings.isNullOrEmpty(colorBind))
        {
            addAttribute("[style.background]", colorBind);
        }
        expression("cpWidth", cpWidth == null ? null : "'" + cpWidth + "px'");
        expression("cpHeight", cpHeight == null ? null : "'" + cpHeight + "px'");
        expression("cpToggle", cpToggle);
        expression("cpDisabled", cpDisabled);
        expression("cpCmykEnabled", cpCmykEnabled);
        expression("cpOutputFormat", literal(cpOutputFormat));
        expression("cpAlphaChannel", literal(cpAlphaChannel));
        expression("cpColorMode", literal(cpColorMode));
        expression("cpDialogDisplay", literal(cpDialogDisplay));
        expression("cpFallbackColor", cpFallbackColor == null ? null : "'" + cpFallbackColor + "'");
        expression("cpPosition", literal(cpPosition));
        expression("cpPositionOffset", cpPositionOffset == null ? null : "'" + cpPositionOffset + "%'");
        expression("cpPositionRelativeToArrow", cpPositionRelativeToArrow);
        expression("cpPresetLabel", quote(cpPresetLabel));
        if (cpPresetColors != null)
        {
            StringBuilder presets = new StringBuilder("[");
            for (int i = 0; i < cpPresetColors.size(); i++)
            {
                presets.append(i == 0 ? "" : ", ")
                       .append("'")
                       .append(cpPresetColors.get(i))
                       .append("'");
            }
            expression("cpPresetColors", presets.append("]"));
        }
        expression("cpDisableInput", cpDisableInput);
        expression("cpIgnoredElements", cpIgnoredElements);
        expression("cpSaveClickOutside", cpSaveClickOutside);
        expression("cpCloseClickOutside", cpCloseClickOutside);
        expression("cpEyeDropper", cpEyeDropper);
        expression("cpCancelButton", cpCancelButton);
        expression("cpCancelButtonText", quote(cpCancelButtonText));
        expression("cpCancelButtonClass", quote(cpCancelButtonClass));
        expression("cpOKButton", cpOkButton);
        expression("cpOKButtonText", quote(cpOkButtonText));
        expression("cpOKButtonClass", quote(cpOkButtonClass));
        expression("cpAddColorButton", cpAddColorButton);
        expression("cpAddColorButtonText", quote(cpAddColorButtonText));
        expression("cpAddColorButtonClass", quote(cpAddColorButtonClass));
        expression("value", value);
        super.init();
    }

    private void expression(String input, Object expression)
    {
        if (expression != null)
        {
            addAttribute("[" + input + "]", expression.toString());
        }
    }

    private static String literal(Object enumValue)
    {
        return enumValue == null ? null : "'" + enumValue + "'";
    }

    /**
     * Renders free text as an Angular string literal that is safe inside a double quoted attribute.
     */
    private static String quote(String text)
    {
        if (text == null)
        {
            return null;
        }
        return "'" + text.replace("\\", "\\\\")
                         .replace("'", "\\'")
                         .replace("&", "&amp;")
                         .replace("\"", "&quot;")
                         .replace("<", "&lt;") + "'";
    }

    /**
     * Checks a colour string against the formats the directive can parse.
     *
     * @param colour the candidate colour
     * @return true for a hex (3, 6 or 8 digit), rgb(a) or hsl(a) colour
     */
    public static boolean isValidColour(String colour)
    {
        return colour != null && COLOUR.matcher(colour.trim())
                                       .matches();
    }

    private static String requireColour(String colour, String what)
    {
        if (!isValidColour(colour))
        {
            throw new IllegalArgumentException("Invalid " + what + " '" + colour + "', expected hex, rgb(a) or hsl(a)");
        }
        return colour.trim();
    }

    @Override
    protected void preConfigure()
    {
        super.preConfigure();
        removeAttribute("type");
    }

    @Override
    @SuppressWarnings("unchecked")
    public J bind(String variableName)
    {
        addAttribute("[(colorPicker)]", variableName);
        setColorBind(variableName);
        setValue(variableName);
        return (J) this;
    }

    @Override
    public Boolean standaloneOverride()
    {
        return true;
    }

    @SuppressWarnings("unchecked")
    public J setValue(String value)
    {
        this.value = value;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setColorBind(String colorBind)
    {
        this.colorBind = colorBind;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpHeight(Integer cpHeight)
    {
        this.cpHeight = cpHeight;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpWidth(Integer cpWidth)
    {
        this.cpWidth = cpWidth;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpToggle(Boolean cpToggle)
    {
        this.cpToggle = cpToggle;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpDisabled(Boolean cpDisabled)
    {
        this.cpDisabled = cpDisabled;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpCmykEnabled(Boolean cpCmykEnabled)
    {
        this.cpCmykEnabled = cpCmykEnabled;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpOutputFormat(NgxColorPickerOutputFormats cpOutputFormat)
    {
        this.cpOutputFormat = cpOutputFormat;
        return (J) this;
    }

    /**
     * Sets the output format by name.
     *
     * @throws IllegalArgumentException for a format the directive does not support (for example {@code cmyk})
     */
    public J setCpOutputFormat(String cpOutputFormat)
    {
        return setCpOutputFormat(cpOutputFormat == null ? null : NgxColorPickerOutputFormats.parse(cpOutputFormat));
    }

    @SuppressWarnings("unchecked")
    public J setCpAlphaChannel(NgxColorPickerAlphaChannel cpAlphaChannel)
    {
        this.cpAlphaChannel = cpAlphaChannel;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpColorMode(NgxColorPickerColorMode cpColorMode)
    {
        this.cpColorMode = cpColorMode;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpDialogDisplay(NgxColorPickerDialogDisplay cpDialogDisplay)
    {
        this.cpDialogDisplay = cpDialogDisplay;
        return (J) this;
    }

    /**
     * Sets the colour used when the bound value cannot be parsed.
     *
     * @param cpFallbackColor a hex, rgb(a) or hsl(a) colour, or null to clear
     * @throws IllegalArgumentException when the colour is not in a format the directive can parse
     */
    @SuppressWarnings("unchecked")
    public J setCpFallbackColor(String cpFallbackColor)
    {
        this.cpFallbackColor = cpFallbackColor == null ? null : requireColour(cpFallbackColor, "fallback colour");
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpPosition(NgxColorPickerPosition cpPosition)
    {
        this.cpPosition = cpPosition;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpPositionOffset(Double cpPositionOffset)
    {
        this.cpPositionOffset = cpPositionOffset;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpPositionRelativeToArrow(Boolean cpPositionRelativeToArrow)
    {
        this.cpPositionRelativeToArrow = cpPositionRelativeToArrow;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpPresetLabel(String cpPresetLabel)
    {
        this.cpPresetLabel = cpPresetLabel;
        return (J) this;
    }

    /**
     * Sets the preset colours offered by the dialog.
     *
     * @param cpPresetColors hex, rgb(a) or hsl(a) colours, or null to clear
     * @throws IllegalArgumentException when any colour is not in a format the directive can parse
     */
    @SuppressWarnings("unchecked")
    public J setCpPresetColors(List<String> cpPresetColors)
    {
        this.cpPresetColors = cpPresetColors == null ? null : cpPresetColors.stream()
                                                                            .map(colour -> requireColour(colour, "preset colour"))
                                                                            .toList();
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpDisableInput(Boolean cpDisableInput)
    {
        this.cpDisableInput = cpDisableInput;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpIgnoredElements(String cpIgnoredElements)
    {
        this.cpIgnoredElements = cpIgnoredElements;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpSaveClickOutside(Boolean cpSaveClickOutside)
    {
        this.cpSaveClickOutside = cpSaveClickOutside;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpCloseClickOutside(Boolean cpCloseClickOutside)
    {
        this.cpCloseClickOutside = cpCloseClickOutside;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpEyeDropper(Boolean cpEyeDropper)
    {
        this.cpEyeDropper = cpEyeDropper;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpCancelButton(Boolean cpCancelButton)
    {
        this.cpCancelButton = cpCancelButton;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpCancelButtonText(String cpCancelButtonText)
    {
        this.cpCancelButtonText = cpCancelButtonText;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpCancelButtonClass(String cpCancelButtonClass)
    {
        this.cpCancelButtonClass = cpCancelButtonClass;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpOkButton(Boolean cpOkButton)
    {
        this.cpOkButton = cpOkButton;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpOkButtonText(String cpOkButtonText)
    {
        this.cpOkButtonText = cpOkButtonText;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpOkButtonClass(String cpOkButtonClass)
    {
        this.cpOkButtonClass = cpOkButtonClass;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpAddColorButton(Boolean cpAddColorButton)
    {
        this.cpAddColorButton = cpAddColorButton;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpAddColorButtonText(String cpAddColorButtonText)
    {
        this.cpAddColorButtonText = cpAddColorButtonText;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCpAddColorButtonClass(String cpAddColorButtonClass)
    {
        this.cpAddColorButtonClass = cpAddColorButtonClass;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setShowBackground(Boolean showBackground)
    {
        this.showBackground = showBackground;
        return (J) this;
    }
}
