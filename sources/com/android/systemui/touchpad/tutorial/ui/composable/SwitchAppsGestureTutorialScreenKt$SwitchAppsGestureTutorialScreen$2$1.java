package com.android.systemui.touchpad.tutorial.ui.composable;

import com.android.systemui.touchpad.tutorial.ui.viewmodel.EasterEggGestureViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.channels.BufferedChannel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class SwitchAppsGestureTutorialScreenKt$SwitchAppsGestureTutorialScreen$2$1 extends FunctionReferenceImpl implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BufferedChannel bufferedChannel = ((EasterEggGestureViewModel) this.receiver).easterEggFinished;
        Unit unit = Unit.INSTANCE;
        bufferedChannel.mo2676trySendJP2dKIU(unit);
        return unit;
    }
}
