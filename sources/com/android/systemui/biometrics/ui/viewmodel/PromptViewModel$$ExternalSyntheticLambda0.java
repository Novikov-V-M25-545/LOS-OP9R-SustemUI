package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PromptViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass152 f$0;
    public /* synthetic */ PromptViewModel f$1;
    public /* synthetic */ BiometricAuthIconViewModel.Factory f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f$0.create(this.f$1, this.f$2);
    }
}
