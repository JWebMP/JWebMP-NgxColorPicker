package com.jwebmp.plugins.angular.colorpicker.implementations;

import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.services.IPage;
import com.jwebmp.core.services.IPageConfigurator;

/**
 * Declares the npm dependency for the standalone {@code ColorPickerDirective}. The 20.1.x line declares peer
 * ranges of {@code >=19.0.0} for Angular common, core and forms, which covers the Angular 22 target of the
 * JWebMP Angular generator; upstream has not published an explicit Angular 22 verification.
 */
@TsDependency(value = "ngx-color-picker", version = "^20.1.1")
public class NgxColorPickerPageConfigurator implements IPageConfigurator<NgxColorPickerPageConfigurator>
{
    @Override
    public IPage<?> configure(IPage<?> page)
    {
        return page;
    }

    @Override
    public boolean enabled()
    {
        return true;
    }
}
