package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import android.content.Context;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.android.systemui.KairosActivatable;
import com.android.systemui.KairosBuilderImpl;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.statusbar.connectivity.ui.MobileContextProvider;
import com.android.systemui.statusbar.pipeline.mobile.ui.model.DualSim;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StackedMobileIconViewModelKairos implements KairosActivatable, StackedMobileIconViewModel {
    public /* synthetic */ KairosBuilderImpl $$delegate_0;
    public ParcelableSnapshotMutableState activityContainerVisible$delegate;
    public ParcelableSnapshotMutableState activityInVisible$delegate;
    public ParcelableSnapshotMutableState activityOutVisible$delegate;
    public ParcelableSnapshotMutableState contentDescription$delegate;
    public Context context;
    public ParcelableSnapshotMutableState dualSim$delegate;
    public StateInit iconList;
    public ParcelableSnapshotMutableState isStackable$delegate;
    public ParcelableSnapshotMutableState mobileContext$delegate;
    public MobileContextProvider mobileContextProvider;
    public ParcelableSnapshotMutableState networkTypeIcon$delegate;
    public ParcelableSnapshotMutableState roaming$delegate;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Factory {
    }

    @Override // com.android.systemui.KairosActivatable
    public final void activate(BuildScope buildScope) {
        this.$$delegate_0.activate(buildScope);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public final boolean getActivityContainerVisible() {
        return ((Boolean) this.activityContainerVisible$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public final boolean getActivityInVisible() {
        return ((Boolean) this.activityInVisible$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public final boolean getActivityOutVisible() {
        return ((Boolean) this.activityOutVisible$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public final String getContentDescription() {
        return (String) this.contentDescription$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public final DualSim getDualSim() {
        return (DualSim) this.dualSim$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public final Context getMobileContext() {
        return (Context) this.mobileContext$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public final Icon.Resource getNetworkTypeIcon() {
        return (Icon.Resource) this.networkTypeIcon$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public final boolean getRoaming() {
        return ((Boolean) this.roaming$delegate.getValue()).booleanValue();
    }
}
