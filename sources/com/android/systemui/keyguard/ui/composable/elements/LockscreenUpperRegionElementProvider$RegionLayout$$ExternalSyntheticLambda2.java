package com.android.systemui.keyguard.ui.composable.elements;

import com.android.compose.animation.scene.TransitionBuilderImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;

    public /* synthetic */ LockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Function1 function1 = this.f$0;
        TransitionBuilderImpl transitionBuilderImpl = (TransitionBuilderImpl) obj;
        switch (i) {
            case 0:
                function1.invoke(transitionBuilderImpl);
                break;
            default:
                function1.invoke(transitionBuilderImpl);
                break;
        }
        return Unit.INSTANCE;
    }
}
