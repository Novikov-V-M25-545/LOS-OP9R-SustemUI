package com.android.systemui.statusbar.notification.emptyshade.ui.viewmodel;

import android.content.Context;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import kotlin.Lazy;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EmptyShadeViewModel extends FlowDumperImpl {
    public Context context;
    public Lazy footer$delegate;
    public StateFlowImpl hasFilteredOutSeenNotifications;
    public Lazy message$delegate;
    public Lazy onClick$delegate;
    public Lazy primaryLocale$delegate;
    public Lazy text$delegate;
}
