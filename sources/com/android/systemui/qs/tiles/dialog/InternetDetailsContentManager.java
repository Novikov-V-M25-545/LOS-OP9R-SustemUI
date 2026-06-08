package com.android.systemui.qs.tiles.dialog;

import android.os.Handler;
import android.util.Log;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.lifecycle.MutableLiveData;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.user.domain.interactor.HeadlessSystemUserModeImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InternetDetailsContentManager {
    public static final boolean DEBUG = Log.isLoggable("InternetDetailsContent", 3);
    public Executor backgroundExecutor;
    public Handler handler;
    public HeadlessSystemUserModeImpl hsum;
    public MutableLiveData internetContentData;
    public InternetDetailsContentManager$internetDetailsCallback$1 internetDetailsCallback;
    public InternetDetailsContentController internetDetailsContentController;
    public boolean isProgressBarVisible;
    public KeyguardStateController keyguard;
    public CoroutineDispatcher mainDispatcher;
    public SelectedUserInteractor selectedUserInteractor;
    public ParcelableSnapshotMutableState subTitle$delegate;
    public ParcelableSnapshotMutableState title$delegate;
    public UiEventLogger uiEventLogger;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InternetContent {
        public final int activeAutoSwitchNonDdsSubId;
        public final boolean activeNetworkIsCellular;
        public final boolean hasActiveSubIdOnDds;
        public final boolean hasEthernet;
        public final boolean isAirplaneModeEnabled;
        public final boolean isCarrierNetworkActive;
        public final boolean isDeviceLocked;
        public final boolean isWifiEnabled;
        public final boolean isWifiScanEnabled;
        public final boolean shouldUpdateMobileNetwork;

        public InternetContent() {
            this(false, false, false, false, false, false, false, false, false, -1);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InternetContent)) {
                return false;
            }
            InternetContent internetContent = (InternetContent) obj;
            return this.isAirplaneModeEnabled == internetContent.isAirplaneModeEnabled && this.hasEthernet == internetContent.hasEthernet && this.shouldUpdateMobileNetwork == internetContent.shouldUpdateMobileNetwork && this.activeNetworkIsCellular == internetContent.activeNetworkIsCellular && this.isCarrierNetworkActive == internetContent.isCarrierNetworkActive && this.isWifiEnabled == internetContent.isWifiEnabled && this.hasActiveSubIdOnDds == internetContent.hasActiveSubIdOnDds && this.isDeviceLocked == internetContent.isDeviceLocked && this.isWifiScanEnabled == internetContent.isWifiScanEnabled && this.activeAutoSwitchNonDdsSubId == internetContent.activeAutoSwitchNonDdsSubId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.activeAutoSwitchNonDdsSubId) + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isAirplaneModeEnabled) * 31, 31, this.hasEthernet), 31, this.shouldUpdateMobileNetwork), 31, this.activeNetworkIsCellular), 31, this.isCarrierNetworkActive), 31, this.isWifiEnabled), 31, this.hasActiveSubIdOnDds), 31, this.isDeviceLocked), 31, this.isWifiScanEnabled), 31, false);
        }

        public final String toString() {
            StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("InternetContent(isAirplaneModeEnabled=", ", hasEthernet=", ", shouldUpdateMobileNetwork=", this.isAirplaneModeEnabled, this.hasEthernet);
            BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", activeNetworkIsCellular=", ", isCarrierNetworkActive=", sbM, this.shouldUpdateMobileNetwork, this.activeNetworkIsCellular);
            BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", isWifiEnabled=", ", hasActiveSubIdOnDds=", sbM, this.isCarrierNetworkActive, this.isWifiEnabled);
            BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", isDeviceLocked=", ", isWifiScanEnabled=", sbM, this.hasActiveSubIdOnDds, this.isDeviceLocked);
            sbM.append(this.isWifiScanEnabled);
            sbM.append(", showAllWifiInList=false, activeAutoSwitchNonDdsSubId=");
            sbM.append(this.activeAutoSwitchNonDdsSubId);
            sbM.append(")");
            return sbM.toString();
        }

        public InternetContent(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, int i) {
            this.isAirplaneModeEnabled = z;
            this.hasEthernet = z2;
            this.shouldUpdateMobileNetwork = z3;
            this.activeNetworkIsCellular = z4;
            this.isCarrierNetworkActive = z5;
            this.isWifiEnabled = z6;
            this.hasActiveSubIdOnDds = z7;
            this.isDeviceLocked = z8;
            this.isWifiScanEnabled = z9;
            this.activeAutoSwitchNonDdsSubId = i;
        }
    }

    public final int getWifiListMaxCount$frameworks__base__packages__SystemUI__android_common__SystemUI_core() {
        throw null;
    }

    public final void hideWifiViews$frameworks__base__packages__SystemUI__android_common__SystemUI_core() {
        setProgressBarVisible(false);
        throw null;
    }

    public final void setProgressBarVisible(boolean z) {
        if (this.isProgressBarVisible == z) {
            return;
        }
        this.isProgressBarVisible = z;
        throw null;
    }

    public final void updateContent$frameworks__base__packages__SystemUI__android_common__SystemUI_core(boolean z) {
        Executor executor = this.backgroundExecutor;
        InternetDetailsContentManager$updateContent$1 internetDetailsContentManager$updateContent$1 = new InternetDetailsContentManager$updateContent$1();
        internetDetailsContentManager$updateContent$1.this$0 = this;
        internetDetailsContentManager$updateContent$1.$shouldUpdateMobileNetwork = z;
        VarHandle.storeStoreFence();
        executor.execute(internetDetailsContentManager$updateContent$1);
    }

    public static /* synthetic */ void getAdapter$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }

    public static /* synthetic */ void getConnectedWifiEntry$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }

    public static /* synthetic */ void getHasMoreWifiEntries$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }

    public static /* synthetic */ void getHasSeeAllClicked$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }

    public static /* synthetic */ void getInternetContentData$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }

    public static /* synthetic */ void getInternetDetailsCallback$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }

    public static /* synthetic */ void getLifecycleOwner$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }

    public static /* synthetic */ void getWifiEntriesCount$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }

    public static /* synthetic */ void isProgressBarVisible$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }
}
