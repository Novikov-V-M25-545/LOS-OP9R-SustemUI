package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder;
import com.android.systemui.keyguard.ui.view.KeyguardIndicationArea;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class IndicationAreaElementProvider$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ IndicationAreaElementProvider f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1 = this.f$0;
        IndicationAreaElementProvider indicationAreaElementProvider = this.f$1;
        KeyguardIndicationArea keyguardIndicationArea = new KeyguardIndicationArea((Context) obj);
        keyguardIndicationArea.setFocusable(true);
        keyguardIndicationArea.setImportantForAccessibility(1);
        function1.invoke(KeyguardIndicationAreaBinder.bind(keyguardIndicationArea, indicationAreaElementProvider.indicationAreaViewModel, indicationAreaElementProvider.indicationController));
        return keyguardIndicationArea;
    }
}
