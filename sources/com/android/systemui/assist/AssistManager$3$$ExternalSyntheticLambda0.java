package com.android.systemui.assist;

import com.android.systemui.topwindoweffects.data.repository.SqueezeEffectRepositoryImpl;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AssistManager$3$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ boolean f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((SqueezeEffectRepositoryImpl) obj).setEnabled(this.f$0);
    }
}
