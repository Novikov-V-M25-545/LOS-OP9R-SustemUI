package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.foundation.draganddrop.AndroidDragAndDropSource_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.qs.panels.shared.model.SizedTileImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DragAndDropStateKt {
    public static final Modifier dragAndDropTileSource(Modifier.Companion companion, SizedTileImpl sizedTileImpl, DragAndDropState dragAndDropState, DragType dragType, Function0 function0, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.dragAndDropTileSource (DragAndDropState.kt:190)");
        }
        MutableState mutableStateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(dragAndDropState, composer);
        boolean zChanged = composer.changed(mutableStateRememberUpdatedState) | ((((i & 112) ^ 48) > 32 && composer.changedInstance(sizedTileImpl)) || (i & 48) == 32) | ((((i & 7168) ^ 3072) > 2048 && composer.changed(dragType.ordinal())) || (i & 3072) == 2048) | ((((57344 & i) ^ 24576) > 16384 && composer.changed(function0)) || (i & 24576) == 16384);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            Object dragAndDropStateKt$dragAndDropTileSource$1$1 = new DragAndDropStateKt$dragAndDropTileSource$1$1(sizedTileImpl, dragType, function0, mutableStateRememberUpdatedState, null);
            composer.updateRememberedValue(dragAndDropStateKt$dragAndDropTileSource$1$1);
            objRememberedValue = dragAndDropStateKt$dragAndDropTileSource$1$1;
        }
        Modifier modifierDragAndDropSource = AndroidDragAndDropSource_androidKt.dragAndDropSource(companion, (Function2) objRememberedValue);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return modifierDragAndDropSource;
    }
}
