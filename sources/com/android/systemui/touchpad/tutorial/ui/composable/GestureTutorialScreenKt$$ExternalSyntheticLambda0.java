package com.android.systemui.touchpad.tutorial.ui.composable;

import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class GestureTutorialScreenKt$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return SnapshotStateKt.mutableStateOf$default(TutorialActionState.NotStarted.INSTANCE);
    }
}
