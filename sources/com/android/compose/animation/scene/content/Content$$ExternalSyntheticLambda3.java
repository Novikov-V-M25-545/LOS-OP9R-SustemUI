package com.android.compose.animation.scene.content;

import androidx.lifecycle.Lifecycle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Content$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ RestrictedLifecycleOwner f$0;
    public /* synthetic */ Lifecycle.State f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        RestrictedLifecycleOwner restrictedLifecycleOwner = this.f$0;
        restrictedLifecycleOwner.maxLifecycleState = this.f$1;
        restrictedLifecycleOwner.updateState$1();
        return Unit.INSTANCE;
    }
}
