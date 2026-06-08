package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.animation.core.SpringSpec;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import com.android.compose.theme.AndroidColorScheme;
import com.android.compose.theme.AndroidColorSchemeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class EditModeTileDefaults {
    public static final SpringSpec TilePlacementSpec;
    public static final float CurrentTilesGridPadding = Dp.m739constructorimpl(10);
    public static final float AvailableTilesGridMinHeight = Dp.m739constructorimpl(200);
    public static final float GridBackgroundCornerRadius = Dp.m739constructorimpl(28);

    static {
        long j = 1;
        TilePlacementSpec = new SpringSpec(0.75f, 400.0f, IntOffset.m748boximpl((j & 4294967295L) | (j << 32)));
    }

    public static TileColors editTileColors(Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.EditModeTileDefaults.editTileColors (EditTile.kt:1418)");
        }
        StaticProvidableCompositionLocal staticProvidableCompositionLocal = AndroidColorSchemeKt.LocalAndroidColorScheme;
        TileColors tileColors = new TileColors(((AndroidColorScheme) composer.consume(staticProvidableCompositionLocal)).surfaceEffect1, ((AndroidColorScheme) composer.consume(staticProvidableCompositionLocal)).surfaceEffect2, MaterialTheme.getColorScheme(composer).onSurface, MaterialTheme.getColorScheme(composer).onSurface, MaterialTheme.getColorScheme(composer).onSurface);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return tileColors;
    }
}
