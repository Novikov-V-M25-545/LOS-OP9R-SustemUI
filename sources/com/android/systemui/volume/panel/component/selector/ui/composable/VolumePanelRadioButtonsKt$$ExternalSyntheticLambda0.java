package com.android.systemui.volume.panel.component.selector.ui.composable;

import androidx.compose.animation.core.Animatable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumePanelRadioButtonsKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ CoroutineScope f$0;
    public /* synthetic */ Animatable f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BuildersKt.launch$default(this.f$0, null, null, new VolumePanelRadioButtonsKt$VolumePanelRadioButtonBar$1$1$1$1(this.f$1, ((Integer) obj).intValue(), null), 3);
        return Unit.INSTANCE;
    }
}
