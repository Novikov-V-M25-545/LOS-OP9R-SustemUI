package androidx.compose.foundation.pager;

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
public final /* synthetic */ class PagerKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ PagerState f$1;
    public /* synthetic */ CoroutineScope f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        PagerState pagerState = this.f$1;
        CoroutineScope coroutineScope = this.f$2;
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
        if (z) {
            PagerKt$$ExternalSyntheticLambda2 pagerKt$$ExternalSyntheticLambda2 = new PagerKt$$ExternalSyntheticLambda2(0);
            pagerKt$$ExternalSyntheticLambda2.f$0 = pagerState;
            pagerKt$$ExternalSyntheticLambda2.f$1 = coroutineScope;
            VarHandle.storeStoreFence();
            KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
            semanticsConfiguration.set(SemanticsActions.PageUp, new AccessibilityAction(null, pagerKt$$ExternalSyntheticLambda2));
            PagerKt$$ExternalSyntheticLambda2 pagerKt$$ExternalSyntheticLambda22 = new PagerKt$$ExternalSyntheticLambda2(1);
            pagerKt$$ExternalSyntheticLambda22.f$0 = pagerState;
            pagerKt$$ExternalSyntheticLambda22.f$1 = coroutineScope;
            VarHandle.storeStoreFence();
            semanticsConfiguration.set(SemanticsActions.PageDown, new AccessibilityAction(null, pagerKt$$ExternalSyntheticLambda22));
        } else {
            PagerKt$$ExternalSyntheticLambda2 pagerKt$$ExternalSyntheticLambda23 = new PagerKt$$ExternalSyntheticLambda2(2);
            pagerKt$$ExternalSyntheticLambda23.f$0 = pagerState;
            pagerKt$$ExternalSyntheticLambda23.f$1 = coroutineScope;
            VarHandle.storeStoreFence();
            KProperty[] kPropertyArr2 = SemanticsPropertiesKt.$$delegatedProperties;
            semanticsConfiguration.set(SemanticsActions.PageLeft, new AccessibilityAction(null, pagerKt$$ExternalSyntheticLambda23));
            PagerKt$$ExternalSyntheticLambda2 pagerKt$$ExternalSyntheticLambda24 = new PagerKt$$ExternalSyntheticLambda2(3);
            pagerKt$$ExternalSyntheticLambda24.f$0 = pagerState;
            pagerKt$$ExternalSyntheticLambda24.f$1 = coroutineScope;
            VarHandle.storeStoreFence();
            semanticsConfiguration.set(SemanticsActions.PageRight, new AccessibilityAction(null, pagerKt$$ExternalSyntheticLambda24));
        }
        return Unit.INSTANCE;
    }
}
