package com.android.systemui.topwindoweffects;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TopLevelWindowEffects$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TopLevelWindowEffects f$0;
    public /* synthetic */ DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass177 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TopLevelWindowEffects topLevelWindowEffects = this.f$0;
        DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass177 anonymousClass177 = this.f$1;
        topLevelWindowEffects.squeezeEffectInteractor.getClass();
        return anonymousClass177.create();
    }
}
