package com.android.systemui.screencapture.common.ui.compose;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LoadIconKt {
    public static final MutableState loadIcon(DrawableLoaderViewModel drawableLoaderViewModel, int i, ContentDescription contentDescription, Composer composer, int i2) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.screencapture.common.ui.compose.loadIcon (LoadIcon.kt:33)");
        }
        Context context = (Context) composer.consume(AndroidCompositionLocals_androidKt.LocalContext);
        Object[] objArr = {drawableLoaderViewModel, context, Integer.valueOf(i)};
        boolean zChangedInstance = ((((i2 & 14) ^ 6) > 4 && composer.changedInstance(drawableLoaderViewModel)) || (i2 & 6) == 4) | composer.changedInstance(context) | ((((i2 & 112) ^ 48) > 32 && composer.changed(i)) || (i2 & 48) == 32) | ((((i2 & 896) ^ 384) > 256 && composer.changed(contentDescription)) || (i2 & 384) == 256);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new LoadIconKt$loadIcon$1$1(drawableLoaderViewModel, context, i, contentDescription, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        MutableState mutableStateProduceState = SnapshotStateKt.produceState(null, objArr, (Function2) objRememberedValue, composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return mutableStateProduceState;
    }
}
