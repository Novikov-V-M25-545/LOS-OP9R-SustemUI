package com.android.systemui.qs.footer.ui.viewmodel;

import android.content.Context;
import android.view.ContextThemeWrapper;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.globalactions.GlobalActionsDialogLite;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor;
import com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractorImpl;
import com.android.systemui.qs.footer.domain.model.SecurityButtonConfig;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel;
import com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor;
import com.android.systemui.user.domain.interactor.HeadlessSystemUserModeImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FooterActionsViewModelKt {

    /* JADX INFO: renamed from: com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$createFooterActionsViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2 {
        final /* synthetic */ FooterActionsInteractor $footerActionsInteractor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FooterActionsInteractor footerActionsInteractor) {
            super(2, Intrinsics.Kotlin.class, "observeDeviceMonitoringDialogRequests", "createFooterActionsViewModel$observeDeviceMonitoringDialogRequests(Lcom/android/systemui/qs/footer/domain/interactor/FooterActionsInteractor;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            this.$footerActionsInteractor = footerActionsInteractor;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            FooterActionsInteractor footerActionsInteractor = this.$footerActionsInteractor;
            Flow flow = ((FooterActionsInteractorImpl) footerActionsInteractor).deviceMonitoringDialogRequests;
            FooterActionsViewModelKt$createFooterActionsViewModel$observeDeviceMonitoringDialogRequests$2 footerActionsViewModelKt$createFooterActionsViewModel$observeDeviceMonitoringDialogRequests$2 = new FooterActionsViewModelKt$createFooterActionsViewModel$observeDeviceMonitoringDialogRequests$2();
            footerActionsViewModelKt$createFooterActionsViewModel$observeDeviceMonitoringDialogRequests$2.$footerActionsInteractor = footerActionsInteractor;
            footerActionsViewModelKt$createFooterActionsViewModel$observeDeviceMonitoringDialogRequests$2.$quickSettingsContext = (Context) obj;
            VarHandle.storeStoreFence();
            Object objCollect = flow.collect(footerActionsViewModelKt$createFooterActionsViewModel$observeDeviceMonitoringDialogRequests$2, (Continuation) obj2);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
        }
    }

    public static final FooterActionsViewModel createFooterActionsViewModel(Context context, FooterActionsInteractor footerActionsInteractor, TextFeedbackInteractor textFeedbackInteractor, FalsingManager falsingManager, GlobalActionsDialogLite globalActionsDialogLite, ActivityStarter activityStarter, boolean z, SelectedUserInteractor selectedUserInteractor, HeadlessSystemUserModeImpl headlessSystemUserModeImpl) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R.style.Theme_SystemUI_QuickSettings);
        FooterActionsInteractorImpl footerActionsInteractorImpl = (FooterActionsInteractorImpl) footerActionsInteractor;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = footerActionsInteractorImpl.securityButtonConfig;
        FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1 footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$1 = new FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1(1);
        footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1;
        footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$1.$themedContext$inlined = falsingManager;
        footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$1.$onUserSwitcherClicked$inlined = footerActionsInteractor;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$1);
        Flow flowDistinctUntilChanged2 = FlowKt.distinctUntilChanged(FlowKt.combine(footerActionsInteractorImpl.foregroundServicesCount, footerActionsInteractorImpl.hasNewForegroundServices, flowDistinctUntilChanged, textFeedbackInteractor.textFeedback, new FooterActionsViewModelKt$createFooterActionsViewModel$foregroundServices$1(contextThemeWrapper, falsingManager, activityStarter, footerActionsInteractor, null)));
        FooterActionsViewModelKt$createFooterActionsViewModel$userSwitcher$1 footerActionsViewModelKt$createFooterActionsViewModel$userSwitcher$1 = new FooterActionsViewModelKt$createFooterActionsViewModel$userSwitcher$1(falsingManager, footerActionsInteractor);
        Flow flow = footerActionsInteractorImpl.userSwitcherStatus;
        FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1 footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$12 = new FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1(0);
        footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$12.$this_unsafeTransform$inlined = flow;
        footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$12.$themedContext$inlined = contextThemeWrapper;
        footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$12.$onUserSwitcherClicked$inlined = footerActionsViewModelKt$createFooterActionsViewModel$userSwitcher$1;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged3 = FlowKt.distinctUntilChanged(footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$12);
        Flow flow2 = selectedUserInteractor.selectedUser;
        FooterActionsViewModelKt$createFooterActionsViewModel$$inlined$map$2 footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$2 = new FooterActionsViewModelKt$createFooterActionsViewModel$$inlined$map$2();
        footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$2.$this_unsafeTransform$inlined = flow2;
        footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$2.$qsThemedContext$inlined = contextThemeWrapper;
        footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$2.$falsingManager$inlined = falsingManager;
        footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$2.$footerActionsInteractor$inlined = footerActionsInteractor;
        footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$2.$hsum$inlined = headlessSystemUserModeImpl;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged4 = FlowKt.distinctUntilChanged(footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$2);
        FooterActionsButtonViewModel.PowerActionViewModel powerActionViewModel = z ? new FooterActionsButtonViewModel.PowerActionViewModel(contextThemeWrapper, new FooterActionsViewModelKt$createFooterActionsViewModel$power$1(falsingManager, footerActionsInteractor, globalActionsDialogLite)) : null;
        ChannelFlowTransformLatest channelFlowTransformLatest = textFeedbackInteractor.textFeedback;
        FooterActionsViewModelKt$createFooterActionsViewModel$$inlined$map$3 footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$3 = new FooterActionsViewModelKt$createFooterActionsViewModel$$inlined$map$3();
        footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$3.$this_unsafeTransform$inlined = channelFlowTransformLatest;
        footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$3.$qsThemedContext$inlined = contextThemeWrapper;
        VarHandle.storeStoreFence();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(footerActionsInteractor);
        FooterActionsViewModel footerActionsViewModel = new FooterActionsViewModel();
        footerActionsViewModel.security = flowDistinctUntilChanged;
        footerActionsViewModel.foregroundServices = flowDistinctUntilChanged2;
        footerActionsViewModel.userSwitcher = flowDistinctUntilChanged3;
        footerActionsViewModel.settings = flowDistinctUntilChanged4;
        footerActionsViewModel.power = powerActionViewModel;
        footerActionsViewModel.textFeedback = footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$3;
        footerActionsViewModel.observeDeviceMonitoringDialogRequests = anonymousClass1;
        Float fValueOf = Float.valueOf(1.0f);
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(fValueOf);
        footerActionsViewModel._alpha = stateFlowImplMutableStateFlow;
        footerActionsViewModel.alpha = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(fValueOf);
        footerActionsViewModel._backgroundAlpha = stateFlowImplMutableStateFlow2;
        footerActionsViewModel.backgroundAlpha = new ReadonlyStateFlow(stateFlowImplMutableStateFlow2);
        VarHandle.storeStoreFence();
        return footerActionsViewModel;
    }

    public static final FooterActionsSecurityButtonViewModel securityButtonViewModel(SecurityButtonConfig securityButtonConfig, Function2 function2) {
        Icon icon = securityButtonConfig.icon;
        String str = securityButtonConfig.text;
        Object obj = function2;
        if (!securityButtonConfig.isClickable) {
            obj = null;
        }
        FooterActionsSecurityButtonViewModel footerActionsSecurityButtonViewModel = new FooterActionsSecurityButtonViewModel();
        footerActionsSecurityButtonViewModel.icon = icon;
        footerActionsSecurityButtonViewModel.text = str;
        footerActionsSecurityButtonViewModel.onClick = (FunctionReferenceImpl) obj;
        VarHandle.storeStoreFence();
        return footerActionsSecurityButtonViewModel;
    }
}
