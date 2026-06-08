package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.material3.tokens.ElevationTokens;
import androidx.compose.material3.tokens.ListTokens;
import androidx.compose.material3.tokens.MenuTokens;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class MenuDefaults {
    public static final PaddingValuesImpl DropdownMenuItemContentPadding;
    public static final float TonalElevation = ElevationTokens.Level0;
    public static final float ShadowElevation = MenuTokens.ContainerElevation;

    static {
        float f = MenuKt.DropdownMenuItemHorizontalPadding;
        float fM739constructorimpl = Dp.m739constructorimpl(0);
        DropdownMenuItemContentPadding = new PaddingValuesImpl(f, fM739constructorimpl, f, fM739constructorimpl);
    }

    public static MenuItemColors getDefaultMenuItemColors$material3(ColorScheme colorScheme) {
        MenuItemColors menuItemColors = colorScheme.defaultMenuItemColorsCached;
        if (menuItemColors != null) {
            return menuItemColors;
        }
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, ListTokens.ListItemLabelTextColor);
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, ListTokens.ListItemLeadingIconColor);
        long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, ListTokens.ListItemTrailingIconColor);
        long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, ListTokens.ListItemDisabledLabelTextColor);
        long jColor = ColorKt.Color(Color.m441getRedimpl(jFromToken4), Color.m440getGreenimpl(jFromToken4), Color.m438getBlueimpl(jFromToken4), ListTokens.ListItemDisabledLabelTextOpacity, Color.m439getColorSpaceimpl(jFromToken4));
        long jFromToken5 = ColorSchemeKt.fromToken(colorScheme, ListTokens.ListItemDisabledLeadingIconColor);
        long jColor2 = ColorKt.Color(Color.m441getRedimpl(jFromToken5), Color.m440getGreenimpl(jFromToken5), Color.m438getBlueimpl(jFromToken5), ListTokens.ListItemDisabledLeadingIconOpacity, Color.m439getColorSpaceimpl(jFromToken5));
        long jFromToken6 = ColorSchemeKt.fromToken(colorScheme, ListTokens.ListItemDisabledTrailingIconColor);
        MenuItemColors menuItemColors2 = new MenuItemColors(jFromToken, jFromToken2, jFromToken3, jColor, jColor2, ColorKt.Color(Color.m441getRedimpl(jFromToken6), Color.m440getGreenimpl(jFromToken6), Color.m438getBlueimpl(jFromToken6), ListTokens.ListItemDisabledTrailingIconOpacity, Color.m439getColorSpaceimpl(jFromToken6)));
        colorScheme.defaultMenuItemColorsCached = menuItemColors2;
        return menuItemColors2;
    }
}
