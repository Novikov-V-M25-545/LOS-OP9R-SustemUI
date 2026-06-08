package com.android.systemui.qs.footer.ui.viewmodel;

import android.view.ContextThemeWrapper;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor;
import com.android.systemui.qs.panels.domain.model.TextFeedbackModel;
import com.android.systemui.util.PluralMessageFormaterKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class FooterActionsViewModelKt$createFooterActionsViewModel$foregroundServices$1 extends SuspendLambda implements Function5 {
    final /* synthetic */ ActivityStarter $activityStarter;
    final /* synthetic */ FalsingManager $falsingManager;
    final /* synthetic */ FooterActionsInteractor $footerActionsInteractor;
    final /* synthetic */ ContextThemeWrapper $qsThemedContext;
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$createFooterActionsViewModel$foregroundServices$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        final /* synthetic */ ActivityStarter $activityStarter;
        final /* synthetic */ FalsingManager $falsingManager;
        final /* synthetic */ FooterActionsInteractor $footerActionsInteractor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FalsingManager falsingManager, ActivityStarter activityStarter, FooterActionsInteractor footerActionsInteractor) {
            super(1, Intrinsics.Kotlin.class, "onForegroundServiceButtonClicked", "createFooterActionsViewModel$onForegroundServiceButtonClicked(Lcom/android/systemui/plugins/FalsingManager;Lcom/android/systemui/plugins/ActivityStarter;Lcom/android/systemui/qs/footer/domain/interactor/FooterActionsInteractor;Lcom/android/systemui/animation/Expandable;)V", 0);
            this.$falsingManager = falsingManager;
            this.$activityStarter = activityStarter;
            this.$footerActionsInteractor = footerActionsInteractor;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Expandable expandable = (Expandable) obj;
            FalsingManager falsingManager = this.$falsingManager;
            ActivityStarter activityStarter = this.$activityStarter;
            FooterActionsInteractor footerActionsInteractor = this.$footerActionsInteractor;
            if (!falsingManager.isFalseTap(1)) {
                FooterActionsViewModelKt$createFooterActionsViewModel$onForegroundServiceButtonClicked$1 footerActionsViewModelKt$createFooterActionsViewModel$onForegroundServiceButtonClicked$1 = new FooterActionsViewModelKt$createFooterActionsViewModel$onForegroundServiceButtonClicked$1();
                footerActionsViewModelKt$createFooterActionsViewModel$onForegroundServiceButtonClicked$1.$footerActionsInteractor = footerActionsInteractor;
                footerActionsViewModelKt$createFooterActionsViewModel$onForegroundServiceButtonClicked$1.$expandable = expandable;
                VarHandle.storeStoreFence();
                activityStarter.dismissKeyguardThenExecute(footerActionsViewModelKt$createFooterActionsViewModel$onForegroundServiceButtonClicked$1, null, true);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FooterActionsViewModelKt$createFooterActionsViewModel$foregroundServices$1(ContextThemeWrapper contextThemeWrapper, FalsingManager falsingManager, ActivityStarter activityStarter, FooterActionsInteractor footerActionsInteractor, Continuation continuation) {
        super(5, continuation);
        this.$qsThemedContext = contextThemeWrapper;
        this.$falsingManager = falsingManager;
        this.$activityStarter = activityStarter;
        this.$footerActionsInteractor = footerActionsInteractor;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        FooterActionsViewModelKt$createFooterActionsViewModel$foregroundServices$1 footerActionsViewModelKt$createFooterActionsViewModel$foregroundServices$1 = new FooterActionsViewModelKt$createFooterActionsViewModel$foregroundServices$1(this.$qsThemedContext, this.$falsingManager, this.$activityStarter, this.$footerActionsInteractor, (Continuation) obj5);
        footerActionsViewModelKt$createFooterActionsViewModel$foregroundServices$1.I$0 = iIntValue;
        footerActionsViewModelKt$createFooterActionsViewModel$foregroundServices$1.Z$0 = zBooleanValue;
        footerActionsViewModelKt$createFooterActionsViewModel$foregroundServices$1.L$0 = (FooterActionsSecurityButtonViewModel) obj3;
        footerActionsViewModelKt$createFooterActionsViewModel$foregroundServices$1.L$1 = (TextFeedbackModel) obj4;
        return footerActionsViewModelKt$createFooterActionsViewModel$foregroundServices$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        boolean z = this.Z$0;
        FooterActionsSecurityButtonViewModel footerActionsSecurityButtonViewModel = (FooterActionsSecurityButtonViewModel) this.L$0;
        TextFeedbackModel textFeedbackModel = (TextFeedbackModel) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (i <= 0) {
            return null;
        }
        ContextThemeWrapper contextThemeWrapper = this.$qsThemedContext;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$falsingManager, this.$activityStarter, this.$footerActionsInteractor);
        String strIcuMessageFormat = PluralMessageFormaterKt.icuMessageFormat(contextThemeWrapper.getResources(), R.string.fgs_manager_footer_label, i);
        boolean z2 = footerActionsSecurityButtonViewModel == null && Intrinsics.areEqual(textFeedbackModel, TextFeedbackModel.NoFeedback.INSTANCE);
        FooterActionsViewModelKt$$ExternalSyntheticLambda0 footerActionsViewModelKt$$ExternalSyntheticLambda0 = new FooterActionsViewModelKt$$ExternalSyntheticLambda0();
        footerActionsViewModelKt$$ExternalSyntheticLambda0.f$0 = anonymousClass1;
        VarHandle.storeStoreFence();
        Icon.Resource resource = new Icon.Resource(R.drawable.ic_qs_footer_info, null);
        FooterActionsForegroundServicesButtonViewModel footerActionsForegroundServicesButtonViewModel = new FooterActionsForegroundServicesButtonViewModel();
        footerActionsForegroundServicesButtonViewModel.foregroundServicesCount = i;
        footerActionsForegroundServicesButtonViewModel.text = strIcuMessageFormat;
        footerActionsForegroundServicesButtonViewModel.displayText = z2;
        footerActionsForegroundServicesButtonViewModel.hasNewChanges = z;
        footerActionsForegroundServicesButtonViewModel.onClick = footerActionsViewModelKt$$ExternalSyntheticLambda0;
        footerActionsForegroundServicesButtonViewModel.icon = resource;
        VarHandle.storeStoreFence();
        return footerActionsForegroundServicesButtonViewModel;
    }
}
