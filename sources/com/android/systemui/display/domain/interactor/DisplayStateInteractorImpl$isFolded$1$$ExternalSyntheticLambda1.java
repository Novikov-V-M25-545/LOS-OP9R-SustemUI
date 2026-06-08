package com.android.systemui.display.domain.interactor;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DisplayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ DisplayStateInteractorImpl f$0;
    public /* synthetic */ DisplayStateInteractorImpl$sam$com_android_systemui_unfold_updates_FoldProvider_FoldCallback$0 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DisplayStateInteractorImpl displayStateInteractorImpl = this.f$0;
        displayStateInteractorImpl.screenSizeFoldProvider.unregisterCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
