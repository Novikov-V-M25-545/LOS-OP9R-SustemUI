package com.android.systemui.window.data.repository;

import android.view.CrossWindowBlurListeners;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WindowRootViewBlurRepositoryImpl$isBlurSupported$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ CrossWindowBlurListeners f$0;
    public /* synthetic */ WindowRootViewBlurRepositoryImpl$isBlurSupported$1$$ExternalSyntheticLambda0 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.removeListener(new WindowRootViewBlurRepositoryKt$sam$java_util_function_Consumer$0(this.f$1));
        return Unit.INSTANCE;
    }
}
