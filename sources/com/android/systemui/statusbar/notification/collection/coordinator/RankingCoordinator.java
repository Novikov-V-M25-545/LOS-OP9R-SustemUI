package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.provider.HighPriorityProvider;
import com.android.systemui.statusbar.notification.collection.render.NodeController;
import com.android.systemui.statusbar.notification.collection.render.SectionHeaderController;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RankingCoordinator implements Coordinator {
    public static final Map BUNDLE_KEY_SORT_ORDER;
    public AnonymousClass1 mAlertingNotifSectioner;
    public AnonymousClass4 mDndPreGroupFilter;
    public AnonymousClass5 mDndVisualEffectsFilter;
    public boolean mHasMinimizedEntries;
    public boolean mHasSilentEntries;
    public HighPriorityProvider mHighPriorityProvider;
    public AnonymousClass1 mMinimizedNotifSectioner;
    public SectionHeaderController mSilentHeaderController;
    public NodeController mSilentNodeController;
    public AnonymousClass2 mSilentNotifSectioner;
    public AnonymousClass7 mStatusBarStateCallback;
    public StatusBarStateController mStatusBarStateController;
    public AnonymousClass4 mSuspendedFilter;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.RankingCoordinator$7, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass7 implements StatusBarStateController.StateListener {
        public boolean mPrevDozeAmountIsOne;
        public /* synthetic */ RankingCoordinator this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozeAmountChanged(float f, float f2) {
            super.onDozeAmountChanged(f, f2);
            boolean z = f == 1.0f;
            if (this.mPrevDozeAmountIsOne != z) {
                invalidateList("dozeAmount changed to ".concat(z ? "one" : "not one"));
                this.mPrevDozeAmountIsOne = z;
            }
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozingChanged(boolean z) {
            invalidateList("onDozingChanged to " + z);
        }
    }

    static {
        HashMap map = new HashMap();
        BUNDLE_KEY_SORT_ORDER = map;
        map.put("android.app.social", 1);
        map.put("android.app.news", 2);
        map.put("android.app.recs", 3);
        map.put("android.app.promotions", 4);
        map.put("debug_bundle", 99);
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        this.mStatusBarStateController.addCallback(this.mStatusBarStateCallback);
        notifPipeline.addPreGroupFilter(this.mSuspendedFilter);
        notifPipeline.addPreGroupFilter(this.mDndVisualEffectsFilter);
    }
}
