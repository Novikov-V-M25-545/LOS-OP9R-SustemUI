package androidx.compose.material3;

import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SnackbarHostKt$FadeInFadeOutWithScale$1$1$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ SnackbarData f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        String str = this.f$1;
        SnackbarData snackbarData = this.f$2;
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
        if (z) {
            SemanticsPropertiesKt.m646setLiveRegionhR3wRGc(semanticsConfiguration, 0);
        }
        SnackbarHostKt$FadeInFadeOutWithScale$1$1$$ExternalSyntheticLambda2 snackbarHostKt$FadeInFadeOutWithScale$1$1$$ExternalSyntheticLambda2 = new SnackbarHostKt$FadeInFadeOutWithScale$1$1$$ExternalSyntheticLambda2();
        snackbarHostKt$FadeInFadeOutWithScale$1$1$$ExternalSyntheticLambda2.f$0 = snackbarData;
        VarHandle.storeStoreFence();
        KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
        semanticsConfiguration.set(SemanticsActions.Dismiss, new AccessibilityAction(null, snackbarHostKt$FadeInFadeOutWithScale$1$1$$ExternalSyntheticLambda2));
        SemanticsPropertiesKt.setPaneTitle(semanticsConfiguration, str);
        return Unit.INSTANCE;
    }
}
