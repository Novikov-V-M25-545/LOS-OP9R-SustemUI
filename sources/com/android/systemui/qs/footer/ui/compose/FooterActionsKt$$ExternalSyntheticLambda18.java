package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.core.Transition;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FooterActionsKt$$ExternalSyntheticLambda18 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ FooterActionsKt$$ExternalSyntheticLambda18(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                Transition transition = (Transition) this.f$0;
                Function1 function1 = (Function1) this.f$1;
                Composer composer = (Composer) obj2;
                ((Integer) obj3).getClass();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.qs.footer.ui.compose.AnimatedFooterTextButton.<anonymous>.<anonymous> (FooterActions.kt:306)");
                }
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new FooterActionsKt$$ExternalSyntheticLambda23();
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function1 function12 = (Function1) objRememberedValue;
                FooterActionsKt$$ExternalSyntheticLambda24 footerActionsKt$$ExternalSyntheticLambda24 = new FooterActionsKt$$ExternalSyntheticLambda24();
                footerActionsKt$$ExternalSyntheticLambda24.f$0 = function1;
                VarHandle.storeStoreFence();
                AnimatedContentKt.AnimatedContent(transition, null, function12, null, null, ComposableLambdaKt.rememberComposableLambda(-1891910393, true, footerActionsKt$$ExternalSyntheticLambda24, composer, 54), composer, 196992, 13);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
            default:
                FooterActionsButtonViewModel footerActionsButtonViewModel = (FooterActionsButtonViewModel) this.f$0;
                ButtonColors buttonColors = (ButtonColors) this.f$1;
                Composer composer2 = (Composer) obj2;
                ((Integer) obj3).getClass();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.qs.footer.ui.compose.IconButton.<anonymous> (FooterActions.kt:396)");
                }
                FooterActionsKt.m2524FooterIconFNF3uiM(footerActionsButtonViewModel.getIcon(), SizeKt.m139size3ABfNKs(Modifier.Companion, Dp.m739constructorimpl(20)), buttonColors.icon, composer2, 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
        }
        return unit;
    }
}
