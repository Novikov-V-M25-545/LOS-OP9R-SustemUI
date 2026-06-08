package com.android.systemui.media.controls.ui.controller;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaViewController$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ MediaViewController f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MediaViewController mediaViewController = this.f$0;
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue();
        mediaViewController.currentWidth = iIntValue;
        mediaViewController.currentHeight = iIntValue2;
        Function0 function0 = mediaViewController.sizeChangedListener;
        if (function0 == null) {
            function0 = null;
        }
        function0.invoke();
        return Unit.INSTANCE;
    }
}
