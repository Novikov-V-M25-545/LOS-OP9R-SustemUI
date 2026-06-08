package com.android.systemui.media.remedia.domain.interactor;

import com.android.systemui.media.controls.shared.model.MediaAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaInteractorImpl$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ MediaAction f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Runnable runnable = this.f$0.action;
        if (runnable != null) {
            runnable.run();
        }
        return Unit.INSTANCE;
    }
}
