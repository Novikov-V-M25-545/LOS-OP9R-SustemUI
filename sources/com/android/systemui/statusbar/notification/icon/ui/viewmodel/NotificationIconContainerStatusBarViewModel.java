package com.android.systemui.statusbar.notification.icon.ui.viewmodel;

import android.content.res.Resources;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.statusbar.notification.icon.domain.interactor.StatusBarNotificationIconsInteractor;
import com.android.systemui.statusbar.phone.domain.interactor.DarkIconInteractor;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import com.android.systemui.util.ui.AnimatedValue;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.EmptyFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationIconContainerStatusBarViewModel extends FlowDumperImpl {
    public final Flow animationsEnabled;
    public final CoroutineContext bgContext;
    public final DarkIconInteractor darkIconInteractor;
    public final SafeFlow icons;
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 isolatedIcon;
    public final EmptyFlow isolatedIconLocation;
    public final int maxIcons;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IconColorsImpl {
        public Collection areas;
        public int tint;
    }

    public NotificationIconContainerStatusBarViewModel(CoroutineContext coroutineContext, DarkIconInteractor darkIconInteractor, DumpManager dumpManager, StatusBarNotificationIconsInteractor statusBarNotificationIconsInteractor, KeyguardInteractor keyguardInteractor, Resources resources, ShadeInteractor shadeInteractor) {
        super(dumpManager);
        this.bgContext = coroutineContext;
        this.darkIconInteractor = darkIconInteractor;
        this.maxIcons = resources.getInteger(R.integer.max_notif_static_icons);
        this.animationsEnabled = FlowKt.distinctUntilChanged(FlowKt.buffer$default(FlowKt.flowOn(FlowKt.flowCombine(((ShadeInteractorImpl) shadeInteractor).isShadeTouchable, keyguardInteractor.isKeyguardShowing, new NotificationIconContainerStatusBarViewModel$animationsEnabled$1(3, null)), coroutineContext), -1, 2));
        Flow flow = statusBarNotificationIconsInteractor.statusBarNotifs;
        NotificationIconContainerStatusBarViewModel$special$$inlined$map$1 notificationIconContainerStatusBarViewModel$special$$inlined$map$1 = new NotificationIconContainerStatusBarViewModel$special$$inlined$map$1();
        notificationIconContainerStatusBarViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        notificationIconContainerStatusBarViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.icons = (SafeFlow) dumpWhileCollecting(FlowKt.distinctUntilChanged(FlowKt.buffer$default(FlowKt.flowOn(notificationIconContainerStatusBarViewModel$special$$inlined$map$1, coroutineContext), -1, 2)), "icons");
        this.isolatedIcon = FlowKt.flowOf(new AnimatedValue.NotAnimating(null));
        this.isolatedIconLocation = EmptyFlow.INSTANCE;
    }
}
