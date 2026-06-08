package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TextSelectionColorsKt {
    public static final TextSelectionColors DefaultTextSelectionColors;
    public static final DynamicProvidableCompositionLocal LocalTextSelectionColors = CompositionLocalKt.compositionLocalOf$default(new TextSelectionColorsKt$$ExternalSyntheticLambda0());

    static {
        long jColor = ColorKt.Color(4282550004L);
        DefaultTextSelectionColors = new TextSelectionColors(jColor, ColorKt.Color(Color.m441getRedimpl(jColor), Color.m440getGreenimpl(jColor), Color.m438getBlueimpl(jColor), 0.4f, Color.m439getColorSpaceimpl(jColor)));
    }
}
