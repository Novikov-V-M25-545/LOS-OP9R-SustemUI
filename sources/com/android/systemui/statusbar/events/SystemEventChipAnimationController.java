package com.android.systemui.statusbar.events;

import androidx.core.animation.Animator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface SystemEventChipAnimationController extends SystemStatusAnimationCallback {
    void announceForAccessibility(String str);

    @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    Animator onSystemEventAnimationBegin();

    @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    Animator onSystemEventAnimationFinish(boolean z);

    void prepareChipAnimation(Function1 function1);

    void stop();
}
