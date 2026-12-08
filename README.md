# JWebMP-NgxColorPicker

JWebMP wrapper for [ngx-color-picker](https://github.com/zefoy/ngx-color-picker), generating the standalone
`ColorPickerDirective` for the Angular 22 JWebMP generator (Java 25, Vert.x 5, JPMS).

```java
var picker = new NgxColorPicker<>()
        .bind("favouriteColour")                       // [(colorPicker)]="favouriteColour"
        .setCpOutputFormat(NgxColorPickerOutputFormats.Hex)
        .setCpFallbackColor("#336699");                // validated: hex, rgb(a) or hsl(a)
```

* npm dependency: `ngx-color-picker@^20.1.1`. Its peer ranges are `>=19.0.0` for `@angular/common`, `core` and `forms`,
  which admit Angular 22; upstream has not published an explicit Angular 22 verification.
* The generated component imports `ColorPickerDirective` (the module export of 17.x no longer exists).
* Unsupported output formats (`setCpOutputFormat("cmyk")`) and invalid fallback or preset colours throw
  `IllegalArgumentException` instead of being rendered into the template.
* `cpWidth`/`cpHeight` render as `'<n>px'` and `cpPositionOffset` as `'<n>%'` to satisfy the directive's string inputs.

Build: `mvn -o verify` (parent `com.jwebmp:parent:2.0.3-SNAPSHOT`).
