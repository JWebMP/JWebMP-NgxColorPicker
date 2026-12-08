package com.jwebmp.plugins.angular.colorpicker;

import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.services.IPageConfigurator;
import com.jwebmp.plugins.angular.colorpicker.implementations.NgxColorPickerPageConfigurator;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NgxColorPickerRenderingTest
{
    @Test
    void rendersTheColorPickerDirectiveWithTwoWayBinding()
    {
        var picker = new NgxColorPicker<>();
        assertSame(picker, picker.bind("favouriteColour"));
        picker.setCpOutputFormat(NgxColorPickerOutputFormats.Hex)
              .setCpAlphaChannel(NgxColorPickerAlphaChannel.Disabled)
              .setCpPosition(NgxColorPickerPosition.TopLeft)
              .setCpDialogDisplay(NgxColorPickerDialogDisplay.Inline)
              .setCpWidth(300)
              .setCpPositionOffset(10d)
              .setCpOkButton(true)
              .setCpOkButtonClass("btn btn-primary")
              .setCpFallbackColor("#336699")
              .setCpPresetColors(List.of("#ff0000", "rgba(0, 128, 0, 0.5)"))
              .setShowBackground(true);

        String markup = picker.toString(true);

        assertTrue(markup.contains("<input"), markup);
        assertTrue(markup.contains("[(colorPicker)]=\"favouriteColour\""), markup);
        assertTrue(markup.contains("[value]=\"favouriteColour\""), markup);
        assertTrue(markup.contains("[style.background]=\"favouriteColour\""), markup);
        assertTrue(markup.contains("[cpOutputFormat]=\"'hex'\""), markup);
        assertTrue(markup.contains("[cpAlphaChannel]=\"'disabled'\""), markup);
        assertTrue(markup.contains("[cpPosition]=\"'top-left'\""), markup);
        assertTrue(markup.contains("[cpDialogDisplay]=\"'inline'\""), markup);
        assertTrue(markup.contains("[cpWidth]=\"'300px'\""), markup);
        assertTrue(markup.contains("[cpPositionOffset]=\"'10.0%'\""), markup);
        assertTrue(markup.contains("[cpOKButton]=\"true\""), markup);
        assertTrue(markup.contains("[cpOKButtonClass]=\"'btn btn-primary'\""), markup);
        assertTrue(markup.contains("[cpFallbackColor]=\"'#336699'\""), markup);
        assertTrue(markup.contains("[cpPresetColors]=\"['#ff0000', 'rgba(0, 128, 0, 0.5)']\""), markup);
        assertEquals(1, markup.split("\\[style\\.background\\]", -1).length - 1, markup);
        assertFalse(markup.contains("type=\"color\""), markup);
        assertFalse(markup.contains("cpOkButton"), markup);
        assertEquals(markup, picker.toString(true));
    }

    @Test
    void leavesUnconfiguredInputsUnset()
    {
        String markup = new NgxColorPicker<>().bind("colour").toString(true);

        assertTrue(markup.contains("[(colorPicker)]=\"colour\""), markup);
        assertFalse(markup.contains("[cpOutputFormat]"), markup);
        assertFalse(markup.contains("[cpFallbackColor]"), markup);
        assertFalse(markup.contains("[style.background]"), markup);
    }

    @Test
    void escapesFreeTextInsideTheAttributeAndTheStringLiteral()
    {
        var picker = new NgxColorPicker<>().bind("colour")
                                           .setCpPresetLabel("Owner's \"palette\"");

        String markup = picker.toString(true);

        assertTrue(markup.contains("[cpPresetLabel]=\"'Owner\\'s &quot;palette&quot;'\""), markup);
    }

    @Test
    void suppliesTheStandaloneDirectiveImportAndNpmDependency()
    {
        assertTrue(Arrays.stream(NgxColorPicker.class.getAnnotationsByType(NgImportReference.class))
                         .anyMatch(annotation -> "ColorPickerDirective".equals(annotation.value())
                                                 && "ngx-color-picker".equals(annotation.reference())));
        assertTrue(Arrays.stream(NgxColorPicker.class.getAnnotationsByType(NgImportModule.class))
                         .anyMatch(annotation -> "ColorPickerDirective".equals(annotation.value())));
        assertTrue(Arrays.stream(NgxColorPicker.class.getAnnotationsByType(NgImportReference.class))
                         .noneMatch(annotation -> "ColorPickerModule".equals(annotation.value())));
        assertTrue(new NgxColorPicker<>().standaloneOverride());

        TsDependency dependency = NgxColorPickerPageConfigurator.class.getAnnotation(TsDependency.class);
        assertNotNull(dependency);
        assertEquals("ngx-color-picker", dependency.value());
        assertEquals("^20.1.1", dependency.version());
    }

    @Test
    void registersThePageConfiguratorForDiscovery()
    {
        var descriptor = NgxColorPicker.class.getModule().getDescriptor();
        assertNotNull(descriptor, "the plugin must be tested as a named JPMS module");
        assertTrue(descriptor.provides()
                             .stream()
                             .anyMatch(provides -> provides.service().equals(IPageConfigurator.class.getName())
                                                   && provides.providers().contains(NgxColorPickerPageConfigurator.class.getName())));
        assertTrue(new NgxColorPickerPageConfigurator().enabled());
    }

    @Test
    void rejectsUnsupportedOutputFormats()
    {
        var picker = new NgxColorPicker<>();

        var cmyk = assertThrows(IllegalArgumentException.class, () -> picker.setCpOutputFormat("cmyk"));
        assertTrue(cmyk.getMessage().contains("cmyk"), cmyk.getMessage());
        assertThrows(IllegalArgumentException.class, () -> picker.setCpOutputFormat(""));
        assertNull(picker.getCpOutputFormat());
        assertFalse(picker.toString(true).contains("[cpOutputFormat]"));

        var accepted = new NgxColorPicker<>().setCpOutputFormat(" HEX ");
        assertEquals(NgxColorPickerOutputFormats.Hex, accepted.getCpOutputFormat());
        assertTrue(accepted.toString(true).contains("[cpOutputFormat]=\"'hex'\""));
    }

    @Test
    void rejectsInvalidColoursAndKeepsThePreviousValue()
    {
        var picker = new NgxColorPicker<>().setCpFallbackColor("#abc");

        for (String invalid : List.of("", "red", "#12", "#12345", "#gggggg", "rgb(1,2)", "url(x)", "'; alert(1); '"))
        {
            assertFalse(NgxColorPicker.isValidColour(invalid), invalid);
            assertThrows(IllegalArgumentException.class, () -> picker.setCpFallbackColor(invalid), invalid);
        }
        assertThrows(IllegalArgumentException.class, () -> picker.setCpPresetColors(List.of("#fff", "not-a-colour")));
        assertEquals("#abc", picker.getCpFallbackColor());
        assertNull(picker.getCpPresetColors());

        for (String valid : List.of("#fff", "#336699", "#33669980", "rgb(1, 2, 3)", "rgba(1,2,3,0.5)", "hsl(10, 20%, 30%)", "hsla(10,20%,30%,1)"))
        {
            assertTrue(NgxColorPicker.isValidColour(valid), valid);
        }
        picker.setCpFallbackColor(null);
        assertNull(picker.getCpFallbackColor());
        assertFalse(picker.bind("c").toString(true).contains("[cpFallbackColor]"));
    }
}
