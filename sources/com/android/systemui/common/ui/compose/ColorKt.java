package com.android.systemui.common.ui.compose;

import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import com.android.systemui.common.shared.model.Color;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ColorKt {
    public static final long toColor(Color color, Composer composer) {
        long jColor;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.common.ui.compose.toColor (Color.kt:27)");
        }
        if (color instanceof Color.Loaded) {
            composer.startReplaceGroup(775553275);
            composer.endReplaceGroup();
            jColor = androidx.compose.ui.graphics.ColorKt.Color(0);
        } else {
            if (!(color instanceof Color.Resource)) {
                throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composer, 775547981);
            }
            composer.startReplaceGroup(775555942);
            long jColorResource = ColorResources_androidKt.colorResource(composer, ((Color.Resource) color).colorRes);
            composer.endReplaceGroup();
            jColor = jColorResource;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jColor;
    }
}
