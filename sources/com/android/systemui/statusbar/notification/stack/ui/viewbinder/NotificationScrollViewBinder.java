package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.common.ui.ConfigurationStateImpl;
import com.android.systemui.common.ui.ConfigurationStateImpl$getDimensionPixelSize$$inlined$map$1;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import com.android.wm.shell.R;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationScrollViewBinder extends FlowDumperImpl {
    public final ConfigurationState configuration;
    public final ConfigurationStateImpl$getDimensionPixelSize$$inlined$map$1 maxBlurRadius;
    public final NotificationStackScrollLayout view;
    public final MutableStateFlow viewLeftOffset;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass91 viewModelFactory;

    public NotificationScrollViewBinder(DumpManager dumpManager, CoroutineDispatcher coroutineDispatcher, NotificationStackScrollLayout notificationStackScrollLayout, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass91 anonymousClass91, ConfigurationState configurationState) {
        super(dumpManager);
        this.view = notificationStackScrollLayout;
        this.viewModelFactory = anonymousClass91;
        this.configuration = configurationState;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(0);
        dumpValue("viewLeftOffset", stateFlowImplMutableStateFlow);
        this.viewLeftOffset = stateFlowImplMutableStateFlow;
        this.maxBlurRadius = ((ConfigurationStateImpl) configurationState).getDimensionPixelSize(R.dimen.max_shade_content_blur_radius);
    }
}
