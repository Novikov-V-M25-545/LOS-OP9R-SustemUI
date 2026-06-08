package com.android.systemui.common.ui.compose;

import androidx.compose.foundation.pager.PagerState;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PagerDotsKt$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ PagerState f$0;
    public /* synthetic */ CoroutineScope f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PagerState pagerState = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
        PagerDotsKt$$ExternalSyntheticLambda1 pagerDotsKt$$ExternalSyntheticLambda1 = new PagerDotsKt$$ExternalSyntheticLambda1(2);
        pagerDotsKt$$ExternalSyntheticLambda1.f$1 = pagerState;
        pagerDotsKt$$ExternalSyntheticLambda1.f$0 = coroutineScope;
        VarHandle.storeStoreFence();
        KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
        semanticsConfiguration.set(SemanticsActions.PageLeft, new AccessibilityAction(null, pagerDotsKt$$ExternalSyntheticLambda1));
        PagerDotsKt$$ExternalSyntheticLambda1 pagerDotsKt$$ExternalSyntheticLambda12 = new PagerDotsKt$$ExternalSyntheticLambda1(3);
        pagerDotsKt$$ExternalSyntheticLambda12.f$1 = pagerState;
        pagerDotsKt$$ExternalSyntheticLambda12.f$0 = coroutineScope;
        VarHandle.storeStoreFence();
        semanticsConfiguration.set(SemanticsActions.PageRight, new AccessibilityAction(null, pagerDotsKt$$ExternalSyntheticLambda12));
        SemanticsPropertiesKt.setStateDescription(semanticsConfiguration, "Page " + (((Number) pagerState.settledPage$delegate.getValue()).intValue() + 1) + " of " + pagerState.getPageCount());
        return Unit.INSTANCE;
    }
}
