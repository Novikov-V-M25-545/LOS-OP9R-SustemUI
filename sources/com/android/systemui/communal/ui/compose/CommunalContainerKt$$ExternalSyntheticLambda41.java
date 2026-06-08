package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.communal.shared.model.CommunalBackgroundType;
import com.android.systemui.communal.ui.compose.extensions.ModifierExtKt$allowGestures$1;
import com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import com.android.systemui.communal.util.CommunalColorsImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalContainerKt$$ExternalSyntheticLambda41 implements Function3 {
    public /* synthetic */ CommunalViewModel f$0;
    public /* synthetic */ CommunalColorsImpl f$1;
    public /* synthetic */ CommunalContent f$2;
    public /* synthetic */ AmbientStatusBarSection f$3;
    public /* synthetic */ MutableState f$4;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CommunalViewModel communalViewModel = this.f$0;
        CommunalColorsImpl communalColorsImpl = this.f$1;
        CommunalContent communalContent = this.f$2;
        AmbientStatusBarSection ambientStatusBarSection = this.f$3;
        MutableState mutableState = this.f$4;
        ContentScope contentScope = (ContentScope) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(contentScope) ? 4 : 2;
        }
        boolean zShouldExecute = composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1);
        Unit unit = Unit.INSTANCE;
        if (zShouldExecute) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.CommunalContainer.<anonymous>.<anonymous>.<anonymous> (CommunalContainer.kt:311)");
            }
            MutableState mutableStateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(communalViewModel.touchesAllowed, composer);
            CommunalContainerKt.CommunalScene(contentScope, (CommunalBackgroundType) mutableState.getValue(), communalColorsImpl, communalContent, ambientStatusBarSection, communalViewModel, null, composer, iIntValue & 14);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null);
            if (!((Boolean) mutableStateCollectAsStateWithLifecycle.getValue()).booleanValue()) {
                modifierFillMaxSize$default = modifierFillMaxSize$default.then(SuspendingPointerInputFilterKt.pointerInput(modifierFillMaxSize$default, unit, ModifierExtKt$allowGestures$1.INSTANCE));
            }
            BoxKt.Box(modifierFillMaxSize$default, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return unit;
    }
}
