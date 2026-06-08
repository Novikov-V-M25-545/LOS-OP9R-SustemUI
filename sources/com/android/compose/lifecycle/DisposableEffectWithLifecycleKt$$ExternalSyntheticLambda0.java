package com.android.compose.lifecycle;

import androidx.compose.runtime.DisposableEffectScope;
import androidx.lifecycle.Lifecycle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DisposableEffectWithLifecycleKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Lifecycle f$0;
    public /* synthetic */ Lifecycle.State f$1;
    public /* synthetic */ Function1 f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return DisposableEffectWithLifecycleKt.disposableEffectWithLifecycle((DisposableEffectScope) obj, this.f$0, this.f$1, this.f$2);
            default:
                return DisposableEffectWithLifecycleKt.disposableEffectWithLifecycle((DisposableEffectScope) obj, this.f$0, this.f$1, this.f$2);
        }
    }
}
