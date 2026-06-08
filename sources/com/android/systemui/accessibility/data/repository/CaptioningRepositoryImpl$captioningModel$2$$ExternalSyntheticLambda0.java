package com.android.systemui.accessibility.data.repository;

import android.view.accessibility.CaptioningManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CaptioningRepositoryImpl$captioningModel$2$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ CaptioningManager f$0;
    public /* synthetic */ CaptioningRepositoryImpl$captioningModel$2$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.removeCaptioningChangeListener(this.f$1);
        return Unit.INSTANCE;
    }
}
