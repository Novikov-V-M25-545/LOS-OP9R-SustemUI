package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationListViewModel$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ NotificationListViewModel f$0;
    public /* synthetic */ ShadeInteractor f$1;
    public /* synthetic */ CoroutineDispatcher f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NotificationListViewModel notificationListViewModel = this.f$0;
        ShadeInteractor shadeInteractor = this.f$1;
        CoroutineDispatcher coroutineDispatcher = this.f$2;
        StateFlow shadeExpansion = ((ShadeInteractorImpl) shadeInteractor).baseShadeInteractor.getShadeExpansion();
        NotificationListViewModel$shouldHideFooterView_delegate$lambda$6$$inlined$map$1 notificationListViewModel$shouldHideFooterView_delegate$lambda$6$$inlined$map$1 = new NotificationListViewModel$shouldHideFooterView_delegate$lambda$6$$inlined$map$1(0);
        notificationListViewModel$shouldHideFooterView_delegate$lambda$6$$inlined$map$1.$this_unsafeTransform$inlined = shadeExpansion;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(notificationListViewModel.dumpWhileCollecting(FlowKt.distinctUntilChanged(notificationListViewModel$shouldHideFooterView_delegate$lambda$6$$inlined$map$1), "shouldHideFooterView"), coroutineDispatcher);
    }
}
