package com.android.systemui.statusbar.chips.ui.model;

import android.os.SystemClock;
import android.view.View;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda1;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.wm.shell.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class OngoingActivityChipModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class ChipIcon {
        public final boolean hasEmbeddedPadding;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class SingleColorIcon extends ChipIcon {
            public final Icon.Resource impl;

            public SingleColorIcon(Icon.Resource resource) {
                super(false);
                this.impl = resource;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof SingleColorIcon) && this.impl.equals(((SingleColorIcon) obj).impl);
            }

            public final int hashCode() {
                return this.impl.hashCode();
            }

            public final String toString() {
                return "SingleColorIcon(impl=" + this.impl + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class StatusBarNotificationIcon extends ChipIcon {
            public final ContentDescription.Loaded contentDescription;
            public final String notificationKey;

            public StatusBarNotificationIcon(String str, ContentDescription.Loaded loaded) {
                super(true);
                this.notificationKey = str;
                this.contentDescription = loaded;
                if (!StatusBarConnectedDisplays.FLAG.isTrue()) {
                    throw new IllegalStateException("New code path not supported when com.android.systemui.shared.status_bar_connected_displays is disabled.");
                }
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof StatusBarNotificationIcon)) {
                    return false;
                }
                StatusBarNotificationIcon statusBarNotificationIcon = (StatusBarNotificationIcon) obj;
                return Intrinsics.areEqual(this.notificationKey, statusBarNotificationIcon.notificationKey) && this.contentDescription.equals(statusBarNotificationIcon.contentDescription);
            }

            public final int hashCode() {
                return this.contentDescription.hashCode() + (this.notificationKey.hashCode() * 31);
            }

            public final String toString() {
                return "StatusBarNotificationIcon(notificationKey=" + this.notificationKey + ", contentDescription=" + this.contentDescription + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class StatusBarView extends ChipIcon {
            public final ContentDescription.Loaded contentDescription;
            public final StatusBarIconView impl;

            public StatusBarView(StatusBarIconView statusBarIconView, ContentDescription.Loaded loaded) {
                super(true);
                this.impl = statusBarIconView;
                this.contentDescription = loaded;
                if (StatusBarConnectedDisplays.FLAG.isTrue()) {
                    throw new IllegalStateException("Legacy code path not supported when com.android.systemui.shared.status_bar_connected_displays is enabled.");
                }
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof StatusBarView)) {
                    return false;
                }
                StatusBarView statusBarView = (StatusBarView) obj;
                return Intrinsics.areEqual(this.impl, statusBarView.impl) && this.contentDescription.equals(statusBarView.contentDescription);
            }

            public final int hashCode() {
                return this.contentDescription.hashCode() + (this.impl.hashCode() * 31);
            }

            public final String toString() {
                return "StatusBarView(impl=" + this.impl + ", contentDescription=" + this.contentDescription + ")";
            }
        }

        public ChipIcon(boolean z) {
            this.hasEmbeddedPadding = z;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface ClickBehavior {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class ExpandAction implements ClickBehavior {
            public final OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0 onClick;

            public ExpandAction(OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0 ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0) {
                this.onClick = ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof ExpandAction) && this.onClick.equals(((ExpandAction) obj).onClick);
            }

            @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.ClickBehavior
            public final /* bridge */ /* synthetic */ Integer getCustomOnClickLabel() {
                return null;
            }

            public final int hashCode() {
                return this.onClick.hashCode();
            }

            public final String toString() {
                return "ExpandAction(onClick=" + this.onClick + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class HideHeadsUpNotification implements ClickBehavior {
            public OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda1 onClick;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof HideHeadsUpNotification) && this.onClick.equals(((HideHeadsUpNotification) obj).onClick);
            }

            @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.ClickBehavior
            public final Integer getCustomOnClickLabel() {
                return Integer.valueOf(R.string.status_bar_chip_custom_a11y_action_collapse_notification);
            }

            public final int hashCode() {
                return this.onClick.hashCode();
            }

            public final String toString() {
                return "HideHeadsUpNotification(onClick=" + this.onClick + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class None implements ClickBehavior {
            public static final None INSTANCE = new None();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof None);
            }

            @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.ClickBehavior
            public final /* bridge */ /* synthetic */ Integer getCustomOnClickLabel() {
                return null;
            }

            public final int hashCode() {
                return 441437691;
            }

            public final String toString() {
                return "None";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class ShowHeadsUpNotification implements ClickBehavior {
            public OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda1 onClick;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof ShowHeadsUpNotification) && this.onClick.equals(((ShowHeadsUpNotification) obj).onClick);
            }

            @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.ClickBehavior
            public final Integer getCustomOnClickLabel() {
                return Integer.valueOf(R.string.status_bar_chip_custom_a11y_action_expand_notification);
            }

            public final int hashCode() {
                return this.onClick.hashCode();
            }

            public final String toString() {
                return "ShowHeadsUpNotification(onClick=" + this.onClick + ")";
            }
        }

        Integer getCustomOnClickLabel();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Inactive extends OngoingActivityChipModel {
        public final String logName;
        public final boolean shouldAnimate;
        public final Content transitionManager;

        public Inactive(int i) {
            boolean z = (i & 1) != 0;
            this.shouldAnimate = z;
            this.logName = ClockEventController$$ExternalSyntheticOutline0.m("Inactive(anim=", ")", z);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Inactive)) {
                return false;
            }
            Inactive inactive = (Inactive) obj;
            return this.shouldAnimate == inactive.shouldAnimate && Intrinsics.areEqual(this.transitionManager, inactive.transitionManager);
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel
        public final String getLogName() {
            return this.logName;
        }

        public final int hashCode() {
            int iHashCode = Boolean.hashCode(this.shouldAnimate) * 31;
            Content content = this.transitionManager;
            return iHashCode + (content == null ? 0 : content.hashCode());
        }

        public final String toString() {
            return "Inactive(shouldAnimate=" + this.shouldAnimate + ", transitionManager=" + this.transitionManager + ")";
        }
    }

    public abstract String getLogName();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Content {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Countdown extends Content {
            public String logName;
            public long secondsUntilStarted;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Countdown) && this.secondsUntilStarted == ((Countdown) obj).secondsUntilStarted;
            }

            @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Content
            public final String getLogName() {
                return this.logName;
            }

            public final int hashCode() {
                return Long.hashCode(this.secondsUntilStarted);
            }

            public final String toString() {
                return PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m("Countdown(secondsUntilStarted=", ")", this.secondsUntilStarted);
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class IconOnly extends Content {
            public static final IconOnly INSTANCE = new IconOnly();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof IconOnly);
            }

            @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Content
            public final String getLogName() {
                return "IconOnly";
            }

            public final int hashCode() {
                return 8674985;
            }

            public final String toString() {
                return "IconOnly";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class ShortTimeDelta extends Content {
            public String logName;
            public long time;
            public Timer.AnonymousClass1 timeSource;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ShortTimeDelta)) {
                    return false;
                }
                ShortTimeDelta shortTimeDelta = (ShortTimeDelta) obj;
                return this.time == shortTimeDelta.time && Intrinsics.areEqual(this.timeSource, shortTimeDelta.timeSource);
            }

            @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Content
            public final String getLogName() {
                return this.logName;
            }

            public final int hashCode() {
                return this.timeSource.hashCode() + (Long.hashCode(this.time) * 31);
            }

            public final String toString() {
                return "ShortTimeDelta(time=" + this.time + ", timeSource=" + this.timeSource + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Text extends Content {
            public String logName;
            public String text;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Text) && Intrinsics.areEqual(this.text, ((Text) obj).text);
            }

            @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Content
            public final String getLogName() {
                return this.logName;
            }

            public final int hashCode() {
                return this.text.hashCode();
            }

            public final String toString() {
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Text(text=", this.text, ")");
            }
        }

        public abstract String getLogName();

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Timer extends Content {
            public final boolean isEventInFuture;
            public final String logName;
            public final long startTimeMs;
            public final AnonymousClass1 timeSource;

            /* JADX INFO: renamed from: com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Content$Timer$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class AnonymousClass1 {
                public final /* synthetic */ int $r8$classId;
                public static final AnonymousClass1 INSTANCE$1 = new AnonymousClass1(1);
                public static final AnonymousClass1 INSTANCE = new AnonymousClass1(0);

                public /* synthetic */ AnonymousClass1(int i) {
                    this.$r8$classId = i;
                }

                public final long getCurrentTime() {
                    switch (this.$r8$classId) {
                        case 0:
                            return SystemClock.elapsedRealtime();
                        default:
                            return System.currentTimeMillis();
                    }
                }
            }

            public Timer(long j, AnonymousClass1 anonymousClass1, boolean z) {
                this.startTimeMs = j;
                this.timeSource = anonymousClass1;
                this.isEventInFuture = z;
                this.logName = "Timer(time=" + j + " isFuture=" + z + ")";
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Timer)) {
                    return false;
                }
                Timer timer = (Timer) obj;
                return this.startTimeMs == timer.startTimeMs && Intrinsics.areEqual(this.timeSource, timer.timeSource) && this.isEventInFuture == timer.isEventInFuture;
            }

            @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Content
            public final String getLogName() {
                return this.logName;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.isEventInFuture) + ((this.timeSource.hashCode() + (Long.hashCode(this.startTimeMs) * 31)) * 31);
            }

            public final String toString() {
                return "Timer(startTimeMs=" + this.startTimeMs + ", timeSource=" + this.timeSource + ", isEventInFuture=" + this.isEventInFuture + ")";
            }

            public /* synthetic */ Timer(int i, long j, boolean z) {
                this(j, AnonymousClass1.INSTANCE, (i & 4) != 0 ? false : z);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Active extends OngoingActivityChipModel {
        public final ClickBehavior clickBehavior;
        public final ColorsModel colors;
        public final Content content;
        public final ChipIcon icon;
        public final InstanceId instanceId;
        public final boolean isHidden;
        public final boolean isImportantForPrivacy;
        public final String key;
        public final String managingPackageName;
        public final View.OnClickListener onClickListenerLegacy;
        public final boolean shouldAnimate;

        public Active(String str, String str2, boolean z, ChipIcon chipIcon, Content content, ColorsModel colorsModel, View.OnClickListener onClickListener, ClickBehavior clickBehavior, boolean z2, boolean z3, InstanceId instanceId) {
            this.key = str;
            this.managingPackageName = str2;
            this.isImportantForPrivacy = z;
            this.icon = chipIcon;
            this.content = content;
            this.colors = colorsModel;
            this.onClickListenerLegacy = onClickListener;
            this.clickBehavior = clickBehavior;
            this.isHidden = z2;
            this.shouldAnimate = z3;
            this.instanceId = instanceId;
            if (Intrinsics.areEqual(content, Content.IconOnly.INSTANCE) && chipIcon == null) {
                throw new IllegalArgumentException("Cannot use Content.IconOnly with a null icon");
            }
            if (content instanceof Content.Countdown) {
                if (chipIcon != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (onClickListener != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (!(clickBehavior instanceof ClickBehavior.None)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
        }

        public static Active copy$default(Active active, Content content) {
            String str = active.key;
            String str2 = active.managingPackageName;
            boolean z = active.isImportantForPrivacy;
            ChipIcon chipIcon = active.icon;
            ColorsModel colorsModel = active.colors;
            View.OnClickListener onClickListener = active.onClickListenerLegacy;
            ClickBehavior clickBehavior = active.clickBehavior;
            active.getClass();
            boolean z2 = active.isHidden;
            boolean z3 = active.shouldAnimate;
            active.getClass();
            InstanceId instanceId = active.instanceId;
            active.getClass();
            return new Active(str, str2, z, chipIcon, content, colorsModel, onClickListener, clickBehavior, z2, z3, instanceId);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Active)) {
                return false;
            }
            Active active = (Active) obj;
            return Intrinsics.areEqual(this.key, active.key) && Intrinsics.areEqual(this.managingPackageName, active.managingPackageName) && this.isImportantForPrivacy == active.isImportantForPrivacy && Intrinsics.areEqual(this.icon, active.icon) && Intrinsics.areEqual(this.content, active.content) && Intrinsics.areEqual(this.colors, active.colors) && Intrinsics.areEqual(this.onClickListenerLegacy, active.onClickListenerLegacy) && Intrinsics.areEqual(this.clickBehavior, active.clickBehavior) && this.isHidden == active.isHidden && this.shouldAnimate == active.shouldAnimate && Intrinsics.areEqual(this.instanceId, active.instanceId);
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel
        public final String getLogName() {
            return TraceContextElement$$ExternalSyntheticOutline0.m("Active(key=", this.key, ").", this.content.getLogName());
        }

        public final int hashCode() {
            int iHashCode = this.key.hashCode() * 31;
            String str = this.managingPackageName;
            int iM = TransitionData$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.isImportantForPrivacy);
            ChipIcon chipIcon = this.icon;
            int iHashCode2 = (this.colors.hashCode() + ((this.content.hashCode() + ((iM + (chipIcon == null ? 0 : chipIcon.hashCode())) * 31)) * 31)) * 31;
            View.OnClickListener onClickListener = this.onClickListenerLegacy;
            int iM2 = TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m((this.clickBehavior.hashCode() + ((iHashCode2 + (onClickListener == null ? 0 : onClickListener.hashCode())) * 31)) * 961, 31, this.isHidden), 961, this.shouldAnimate);
            InstanceId instanceId = this.instanceId;
            return iM2 + (instanceId != null ? instanceId.hashCode() : 0);
        }

        public final String toString() {
            View.OnClickListener onClickListener = this.onClickListenerLegacy;
            InstanceId instanceId = this.instanceId;
            StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("Active(key=", this.key, ", managingPackageName=", this.managingPackageName, ", isImportantForPrivacy=");
            sbM.append(this.isImportantForPrivacy);
            sbM.append(", icon=");
            sbM.append(this.icon);
            sbM.append(", content=");
            sbM.append(this.content);
            sbM.append(", colors=");
            sbM.append(this.colors);
            sbM.append(", onClickListenerLegacy=");
            sbM.append(onClickListener);
            sbM.append(", clickBehavior=");
            sbM.append(this.clickBehavior);
            sbM.append(", transitionManager=null, isHidden=");
            BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", shouldAnimate=", ", decorativeIcon=null, instanceId=", sbM, this.isHidden, this.shouldAnimate);
            sbM.append(instanceId);
            sbM.append(")");
            return sbM.toString();
        }

        public /* synthetic */ Active(String str, String str2, boolean z, ChipIcon chipIcon, Content content, ColorsModel colorsModel, View.OnClickListener onClickListener, ClickBehavior clickBehavior, boolean z2, InstanceId instanceId, int i) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? false : z, chipIcon, content, colorsModel, onClickListener, clickBehavior, (i & 512) != 0 ? false : z2, true, instanceId);
        }
    }
}
