package com.android.compose.animation.scene;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SceneTransitions$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ContentKey f$0;
    public /* synthetic */ ContentKey f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                TransitionSpecImpl transitionSpecImpl = (TransitionSpecImpl) obj;
                return Boolean.valueOf(Intrinsics.areEqual(transitionSpecImpl.from, this.f$0) && Intrinsics.areEqual(transitionSpecImpl.to, this.f$1));
            case 1:
                TransitionSpecImpl transitionSpecImpl2 = (TransitionSpecImpl) obj;
                return Boolean.valueOf(Intrinsics.areEqual(transitionSpecImpl2.from, this.f$0) && Intrinsics.areEqual(transitionSpecImpl2.to, this.f$1));
            case 2:
                ContentKey contentKey = this.f$0;
                ContentKey contentKey2 = this.f$1;
                TransitionSpecImpl transitionSpecImpl3 = (TransitionSpecImpl) obj;
                ContentKey contentKey3 = transitionSpecImpl3.from;
                ContentKey contentKey4 = transitionSpecImpl3.to;
                return Boolean.valueOf((Intrinsics.areEqual(contentKey3, contentKey) && contentKey4 == null) || (Intrinsics.areEqual(contentKey4, contentKey2) && transitionSpecImpl3.from == null));
            default:
                ContentKey contentKey5 = this.f$0;
                ContentKey contentKey6 = this.f$1;
                TransitionSpecImpl transitionSpecImpl4 = (TransitionSpecImpl) obj;
                ContentKey contentKey7 = transitionSpecImpl4.from;
                ContentKey contentKey8 = transitionSpecImpl4.to;
                return Boolean.valueOf((Intrinsics.areEqual(contentKey7, contentKey5) && contentKey8 == null) || (Intrinsics.areEqual(contentKey8, contentKey6) && transitionSpecImpl4.from == null));
        }
    }
}
