package com.android.systemui.common.ui.compose;

import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.android.systemui.common.shared.model.ContentDescription;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ContentDescriptionKt {
    public static final String load(ContentDescription contentDescription, Composer composer) {
        String strStringResource;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.common.ui.compose.load (ContentDescription.kt:26)");
        }
        if (contentDescription instanceof ContentDescription.Loaded) {
            composer.startReplaceGroup(-1232296762);
            composer.endReplaceGroup();
            strStringResource = ((ContentDescription.Loaded) contentDescription).description;
        } else {
            if (!(contentDescription instanceof ContentDescription.Resource)) {
                throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composer, -1232298368);
            }
            composer.startReplaceGroup(-1232295026);
            strStringResource = StringResources_androidKt.stringResource(composer, ((ContentDescription.Resource) contentDescription).res);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return strStringResource;
    }
}
