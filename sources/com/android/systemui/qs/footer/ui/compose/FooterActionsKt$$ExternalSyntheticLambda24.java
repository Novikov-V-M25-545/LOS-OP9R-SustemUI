package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsForegroundServicesButtonViewModel;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsSecurityButtonViewModel;
import com.android.systemui.qs.footer.ui.viewmodel.FooterTextButtonViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.TextFeedbackViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FooterActionsKt$$ExternalSyntheticLambda24 implements Function4 {
    public /* synthetic */ Function1 f$0;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Function1 function1 = this.f$0;
        FooterTextButtonViewModel footerTextButtonViewModel = (FooterTextButtonViewModel) obj2;
        Composer composer = (Composer) obj3;
        ((Integer) obj4).getClass();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.qs.footer.ui.compose.AnimatedFooterTextButton.<anonymous>.<anonymous>.<anonymous> (FooterActions.kt:320)");
        }
        if (footerTextButtonViewModel instanceof TextFeedbackViewModel.LoadedTextFeedback) {
            composer.startReplaceGroup(953406344);
            TextFeedbackViewModel.LoadedTextFeedback loadedTextFeedback = (TextFeedbackViewModel.LoadedTextFeedback) footerTextButtonViewModel;
            FooterActionsKt.TextButtonContent(loadedTextFeedback.icon, loadedTextFeedback.text, null, false, false, composer, 0, 28);
            composer.endReplaceGroup();
        } else if (footerTextButtonViewModel instanceof FooterActionsSecurityButtonViewModel) {
            composer.startReplaceGroup(953553129);
            FooterActionsSecurityButtonViewModel footerActionsSecurityButtonViewModel = (FooterActionsSecurityButtonViewModel) footerTextButtonViewModel;
            FooterActionsKt.TextButtonContent(footerActionsSecurityButtonViewModel.icon, footerActionsSecurityButtonViewModel.text, null, false, function1 != null, composer, 0, 12);
            composer.endReplaceGroup();
        } else {
            if (footerTextButtonViewModel instanceof FooterActionsForegroundServicesButtonViewModel) {
                composer.startReplaceGroup(953744895);
                FooterActionsForegroundServicesButtonViewModel footerActionsForegroundServicesButtonViewModel = (FooterActionsForegroundServicesButtonViewModel) footerTextButtonViewModel;
                FooterActionsKt.TextButtonContent(footerActionsForegroundServicesButtonViewModel.icon, footerActionsForegroundServicesButtonViewModel.text, null, footerActionsForegroundServicesButtonViewModel.hasNewChanges, function1 != null, composer, 0, 4);
            } else {
                composer.startReplaceGroup(939189403);
            }
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
