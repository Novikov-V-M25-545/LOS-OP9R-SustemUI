package com.android.systemui.shade.domain.interactor;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class ShadeModeInteractorImpl$shadeMode$1 extends AdaptedFunctionReference implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return ((ShadeModeInteractorImpl) this.receiver).determineShadeMode(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue());
    }
}
