package com.android.systemui.statusbar.chips.notification.ui.viewmodel;

import android.content.Context;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.chips.notification.domain.interactor.StatusBarNotificationChipsInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationInteractor;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModel;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotifChipsViewModel {
    public final CoroutineScope applicationScope;
    public final Flow chips;
    public final Context context;
    public final Logger logger;
    public final StatusBarNotificationChipsInteractor notifChipsInteractor;
    public final SystemClock systemClock;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PrunedNotificationChipModel {
        public String appName;
        public InstanceId instanceId;
        public boolean isAppVisible;
        public String key;
        public String packageName;
        public StatusBarIconView statusBarChipIconView;
        public String text;
        public PromotedNotificationContentModel.When time;
        public boolean wasPromotedAutomatically;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PrunedNotificationChipModel)) {
                return false;
            }
            PrunedNotificationChipModel prunedNotificationChipModel = (PrunedNotificationChipModel) obj;
            return Intrinsics.areEqual(this.key, prunedNotificationChipModel.key) && Intrinsics.areEqual(this.packageName, prunedNotificationChipModel.packageName) && Intrinsics.areEqual(this.appName, prunedNotificationChipModel.appName) && Intrinsics.areEqual(this.statusBarChipIconView, prunedNotificationChipModel.statusBarChipIconView) && Intrinsics.areEqual(this.text, prunedNotificationChipModel.text) && Intrinsics.areEqual(this.time, prunedNotificationChipModel.time) && this.wasPromotedAutomatically == prunedNotificationChipModel.wasPromotedAutomatically && this.isAppVisible == prunedNotificationChipModel.isAppVisible && Intrinsics.areEqual(this.instanceId, prunedNotificationChipModel.instanceId);
        }

        public final int hashCode() {
            int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.key.hashCode() * 31, this.packageName, 31), this.appName, 31);
            StatusBarIconView statusBarIconView = this.statusBarChipIconView;
            int iHashCode = (iM + (statusBarIconView == null ? 0 : statusBarIconView.hashCode())) * 31;
            String str = this.text;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            PromotedNotificationContentModel.When when = this.time;
            int iM2 = TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m((iHashCode2 + (when == null ? 0 : when.hashCode())) * 31, 31, this.wasPromotedAutomatically), 31, this.isAppVisible);
            InstanceId instanceId = this.instanceId;
            return iM2 + (instanceId != null ? instanceId.hashCode() : 0);
        }

        public final String toString() {
            String str = this.key;
            String str2 = this.packageName;
            String str3 = this.appName;
            StatusBarIconView statusBarIconView = this.statusBarChipIconView;
            String str4 = this.text;
            PromotedNotificationContentModel.When when = this.time;
            boolean z = this.wasPromotedAutomatically;
            boolean z2 = this.isAppVisible;
            InstanceId instanceId = this.instanceId;
            StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("PrunedNotificationChipModel(key=", str, ", packageName=", str2, ", appName=");
            sbM.append(str3);
            sbM.append(", statusBarChipIconView=");
            sbM.append(statusBarIconView);
            sbM.append(", text=");
            sbM.append(str4);
            sbM.append(", time=");
            sbM.append(when);
            sbM.append(", wasPromotedAutomatically=");
            BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", isAppVisible=", ", instanceId=", sbM, z, z2);
            sbM.append(instanceId);
            sbM.append(")");
            return sbM.toString();
        }
    }

    public NotifChipsViewModel(Context context, CoroutineScope coroutineScope, StatusBarNotificationChipsInteractor statusBarNotificationChipsInteractor, HeadsUpNotificationInteractor headsUpNotificationInteractor, SystemClock systemClock, LogBuffer logBuffer) {
        this.context = context;
        this.applicationScope = coroutineScope;
        this.notifChipsInteractor = statusBarNotificationChipsInteractor;
        this.systemClock = systemClock;
        this.logger = new Logger(logBuffer, StringsKt.padEnd$default(20, "NotifChipVM"));
        ReadonlyStateFlow readonlyStateFlow = statusBarNotificationChipsInteractor.allNotificationChips;
        NotifChipsViewModel$special$$inlined$map$1 notifChipsViewModel$special$$inlined$map$1 = new NotifChipsViewModel$special$$inlined$map$1();
        notifChipsViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        notifChipsViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.chips = FlowKt.distinctUntilChanged(FlowKt.flowCombine(FlowKt.distinctUntilChanged(notifChipsViewModel$special$$inlined$map$1), headsUpNotificationInteractor.statusBarHeadsUpState, new NotifChipsViewModel$chips$1(this, null)));
    }
}
