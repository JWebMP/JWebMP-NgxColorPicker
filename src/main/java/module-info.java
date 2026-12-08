import com.guicedee.client.services.config.IGuiceScanModuleInclusions;
import com.jwebmp.core.services.IPageConfigurator;
import com.jwebmp.plugins.angular.colorpicker.implementations.NgxColorPickerModuleInclusion;
import com.jwebmp.plugins.angular.colorpicker.implementations.NgxColorPickerPageConfigurator;

module com.jwebmp.plugins.angular.colorpicker {

    exports com.jwebmp.plugins.angular.colorpicker;

    requires transitive com.jwebmp.core.base.angular.client;
    requires transitive com.jwebmp.client;
    requires transitive com.jwebmp.core;
    requires static com.jwebmp.core.angular;
    requires static lombok;

    provides IPageConfigurator with NgxColorPickerPageConfigurator;
    provides IGuiceScanModuleInclusions with NgxColorPickerModuleInclusion;

    opens com.jwebmp.plugins.angular.colorpicker to
            tools.jackson.databind,
            com.google.guice,
            com.jwebmp.core,
            com.jwebmp.core.angular;
    opens com.jwebmp.plugins.angular.colorpicker.implementations to
            tools.jackson.databind,
            com.google.guice,
            com.jwebmp.core,
            com.jwebmp.core.angular;
}
