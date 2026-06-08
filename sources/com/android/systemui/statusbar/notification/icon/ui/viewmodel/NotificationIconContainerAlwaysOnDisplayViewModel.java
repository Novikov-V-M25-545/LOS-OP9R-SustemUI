package com.android.systemui.statusbar.notification.icon.ui.viewmodel;

import android.content.res.Resources;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.statusbar.notification.icon.domain.interactor.AlwaysOnDisplayNotificationIconsInteractor;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationIconContainerAlwaysOnDisplayViewModel {
    public final Flow areContainerChangesAnimated;
    public final Flow areIconAnimationsEnabled;
    public final Flow icons;
    public final int maxIcons;
    public final Flow tintAlpha;

    public NotificationIconContainerAlwaysOnDisplayViewModel(CoroutineContext coroutineContext, AlwaysOnDisplayNotificationIconsInteractor alwaysOnDisplayNotificationIconsInteractor, KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, Resources resources, ShadeInteractor shadeInteractor) {
        this.maxIcons = resources.getInteger(R.integer.max_notif_icons_on_aod);
        this.areContainerChangesAnimated = FlowKt.distinctUntilChanged(FlowKt.buffer$default(FlowKt.flowOn(FlowKt.flowCombine(((ShadeInteractorImpl) shadeInteractor).isShadeTouchable, keyguardInteractor.isKeyguardVisible, new NotificationIconContainerAlwaysOnDisplayViewModel$areContainerChangesAnimated$1(3, null)), coroutineContext), -1, 2));
        this.tintAlpha = FlowKt.distinctUntilChanged(FlowKt.buffer$default(FlowKt.flowOn(FlowKt.flowCombine(FlowKt.onStart(keyguardTransitionInteractor.getTransitionValueFlow(KeyguardState.AOD), new NotificationIconContainerAlwaysOnDisplayViewModel$tintAlpha$1(2, null)), FlowKt.onStart(keyguardTransitionInteractor.getTransitionValueFlow(KeyguardState.DOZING), new NotificationIconContainerAlwaysOnDisplayViewModel$tintAlpha$2(2, null)), new NotificationIconContainerAlwaysOnDisplayViewModel$tintAlpha$3(3, null)), coroutineContext), -1, 2));
        this.areIconAnimationsEnabled = FlowKt.distinctUntilChanged(FlowKt.buffer$default(FlowKt.flowOn(FlowKt.onStart(keyguardTransitionInteractor.isFinishedInStateWhere(new NotificationIconContainerAlwaysOnDisplayViewModel$$ExternalSyntheticLambda0()), new NotificationIconContainerAlwaysOnDisplayViewModel$areIconAnimationsEnabled$2(2, null)), coroutineContext), -1, 2));
        Flow flow = alwaysOnDisplayNotificationIconsInteractor.aodNotifs;
        NotificationIconContainerAlwaysOnDisplayViewModel$special$$inlined$map$1 notificationIconContainerAlwaysOnDisplayViewModel$special$$inlined$map$1 = new NotificationIconContainerAlwaysOnDisplayViewModel$special$$inlined$map$1();
        notificationIconContainerAlwaysOnDisplayViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        notificationIconContainerAlwaysOnDisplayViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.icons = FlowKt.distinctUntilChanged(FlowKt.buffer$default(FlowKt.flowOn(notificationIconContainerAlwaysOnDisplayViewModel$special$$inlined$map$1, coroutineContext), -1, 2));
    }
}
