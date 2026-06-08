package com.android.systemui.media.remedia.data.model;

import android.app.PendingIntent;
import android.media.session.MediaSession;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaDeviceData;
import com.android.systemui.media.controls.shared.model.SuggestionData;
import com.android.systemui.media.remedia.shared.model.MediaColorScheme;
import com.android.systemui.media.remedia.shared.model.MediaSessionState;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaDataModel {
    public final Icon appIcon;
    public final String appName;
    public final int appUid;
    public final Icon background;
    public final boolean canBeDismissed;
    public final boolean canBeScrubbed;
    public final PendingIntent clickIntent;
    public final MediaColorScheme colorScheme;
    public final long durationMs;
    public final InstanceId instanceId;
    public final boolean isActive;
    public final boolean isExplicit;
    public final boolean isResume;
    public final List notificationActions;
    public final MediaDeviceData outputDevice;
    public final String packageName;
    public final MediaButton playbackStateActions;
    public final long positionMs;
    public final Runnable resumeAction;
    public final MediaSessionState state;
    public final String subtitle;
    public final SuggestionData suggestionData;
    public final String title;
    public final MediaSession.Token token;

    public MediaDataModel(InstanceId instanceId, int i, String str, String str2, Icon icon, Icon icon2, String str3, String str4, MediaColorScheme mediaColorScheme, List list, MediaButton mediaButton, MediaDeviceData mediaDeviceData, PendingIntent pendingIntent, MediaSessionState mediaSessionState, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4, Runnable runnable, boolean z5, SuggestionData suggestionData, MediaSession.Token token) {
        this.instanceId = instanceId;
        this.appUid = i;
        this.packageName = str;
        this.appName = str2;
        this.appIcon = icon;
        this.background = icon2;
        this.title = str3;
        this.subtitle = str4;
        this.colorScheme = mediaColorScheme;
        this.notificationActions = list;
        this.playbackStateActions = mediaButton;
        this.outputDevice = mediaDeviceData;
        this.clickIntent = pendingIntent;
        this.state = mediaSessionState;
        this.durationMs = j;
        this.positionMs = j2;
        this.canBeScrubbed = z;
        this.canBeDismissed = z2;
        this.isActive = z3;
        this.isResume = z4;
        this.resumeAction = runnable;
        this.isExplicit = z5;
        this.suggestionData = suggestionData;
        this.token = token;
    }

    public static MediaDataModel copy$default(MediaDataModel mediaDataModel, long j, long j2, boolean z, int i) {
        InstanceId instanceId = mediaDataModel.instanceId;
        int i2 = mediaDataModel.appUid;
        String str = mediaDataModel.packageName;
        String str2 = mediaDataModel.appName;
        Icon icon = mediaDataModel.appIcon;
        Icon icon2 = mediaDataModel.background;
        String str3 = mediaDataModel.title;
        String str4 = mediaDataModel.subtitle;
        MediaColorScheme mediaColorScheme = mediaDataModel.colorScheme;
        List list = mediaDataModel.notificationActions;
        MediaButton mediaButton = mediaDataModel.playbackStateActions;
        MediaDeviceData mediaDeviceData = mediaDataModel.outputDevice;
        PendingIntent pendingIntent = mediaDataModel.clickIntent;
        MediaSessionState mediaSessionState = mediaDataModel.state;
        long j3 = (i & LineageHardwareManager.FEATURE_READING_ENHANCEMENT) != 0 ? mediaDataModel.durationMs : j;
        long j4 = (i & 32768) != 0 ? mediaDataModel.positionMs : j2;
        boolean z2 = (i & 65536) != 0 ? mediaDataModel.canBeScrubbed : z;
        boolean z3 = mediaDataModel.canBeDismissed;
        boolean z4 = mediaDataModel.isActive;
        boolean z5 = mediaDataModel.isResume;
        Runnable runnable = mediaDataModel.resumeAction;
        boolean z6 = mediaDataModel.isExplicit;
        SuggestionData suggestionData = mediaDataModel.suggestionData;
        MediaSession.Token token = mediaDataModel.token;
        mediaDataModel.getClass();
        return new MediaDataModel(instanceId, i2, str, str2, icon, icon2, str3, str4, mediaColorScheme, list, mediaButton, mediaDeviceData, pendingIntent, mediaSessionState, j3, j4, z2, z3, z4, z5, runnable, z6, suggestionData, token);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaDataModel)) {
            return false;
        }
        MediaDataModel mediaDataModel = (MediaDataModel) obj;
        return Intrinsics.areEqual(this.instanceId, mediaDataModel.instanceId) && this.appUid == mediaDataModel.appUid && Intrinsics.areEqual(this.packageName, mediaDataModel.packageName) && Intrinsics.areEqual(this.appName, mediaDataModel.appName) && Intrinsics.areEqual(this.appIcon, mediaDataModel.appIcon) && Intrinsics.areEqual(this.background, mediaDataModel.background) && Intrinsics.areEqual(this.title, mediaDataModel.title) && Intrinsics.areEqual(this.subtitle, mediaDataModel.subtitle) && Intrinsics.areEqual(this.colorScheme, mediaDataModel.colorScheme) && Intrinsics.areEqual(this.notificationActions, mediaDataModel.notificationActions) && Intrinsics.areEqual(this.playbackStateActions, mediaDataModel.playbackStateActions) && Intrinsics.areEqual(this.outputDevice, mediaDataModel.outputDevice) && Intrinsics.areEqual(this.clickIntent, mediaDataModel.clickIntent) && Intrinsics.areEqual(this.state, mediaDataModel.state) && this.durationMs == mediaDataModel.durationMs && this.positionMs == mediaDataModel.positionMs && this.canBeScrubbed == mediaDataModel.canBeScrubbed && this.canBeDismissed == mediaDataModel.canBeDismissed && this.isActive == mediaDataModel.isActive && this.isResume == mediaDataModel.isResume && Intrinsics.areEqual(this.resumeAction, mediaDataModel.resumeAction) && this.isExplicit == mediaDataModel.isExplicit && Intrinsics.areEqual(this.suggestionData, mediaDataModel.suggestionData) && Intrinsics.areEqual(this.token, mediaDataModel.token);
    }

    public final int hashCode() {
        int iHashCode = (this.appIcon.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.appUid, this.instanceId.hashCode() * 31, 31), this.packageName, 31), this.appName, 31)) * 31;
        Icon icon = this.background;
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iHashCode + (icon == null ? 0 : icon.hashCode())) * 31, this.title, 31), this.subtitle, 31);
        MediaColorScheme mediaColorScheme = this.colorScheme;
        int iM2 = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.notificationActions, (iM + (mediaColorScheme == null ? 0 : mediaColorScheme.hashCode())) * 31, 31);
        MediaButton mediaButton = this.playbackStateActions;
        int iHashCode2 = (iM2 + (mediaButton == null ? 0 : mediaButton.hashCode())) * 31;
        MediaDeviceData mediaDeviceData = this.outputDevice;
        int iHashCode3 = (iHashCode2 + (mediaDeviceData == null ? 0 : mediaDeviceData.hashCode())) * 31;
        PendingIntent pendingIntent = this.clickIntent;
        int iM3 = TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m((this.state.hashCode() + ((iHashCode3 + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31)) * 31, 31, this.durationMs), 31, this.positionMs), 31, this.canBeScrubbed), 31, this.canBeDismissed), 31, this.isActive), 31, this.isResume);
        Runnable runnable = this.resumeAction;
        int iM4 = TransitionData$$ExternalSyntheticOutline0.m((iM3 + (runnable == null ? 0 : runnable.hashCode())) * 31, 31, this.isExplicit);
        SuggestionData suggestionData = this.suggestionData;
        int iHashCode4 = (iM4 + (suggestionData == null ? 0 : suggestionData.hashCode())) * 31;
        MediaSession.Token token = this.token;
        return iHashCode4 + (token != null ? token.hashCode() : 0);
    }

    public final String toString() {
        InstanceId instanceId = this.instanceId;
        List list = this.notificationActions;
        PendingIntent pendingIntent = this.clickIntent;
        Runnable runnable = this.resumeAction;
        MediaSession.Token token = this.token;
        StringBuilder sb = new StringBuilder("MediaDataModel(instanceId=");
        sb.append(instanceId);
        sb.append(", appUid=");
        sb.append(this.appUid);
        sb.append(", packageName=");
        TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sb, this.packageName, ", appName=", this.appName, ", appIcon=");
        sb.append(this.appIcon);
        sb.append(", background=");
        sb.append(this.background);
        sb.append(", title=");
        TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sb, this.title, ", subtitle=", this.subtitle, ", colorScheme=");
        sb.append(this.colorScheme);
        sb.append(", notificationActions=");
        sb.append(list);
        sb.append(", playbackStateActions=");
        sb.append(this.playbackStateActions);
        sb.append(", outputDevice=");
        sb.append(this.outputDevice);
        sb.append(", clickIntent=");
        sb.append(pendingIntent);
        sb.append(", state=");
        sb.append(this.state);
        sb.append(", durationMs=");
        sb.append(this.durationMs);
        sb.append(", positionMs=");
        sb.append(this.positionMs);
        sb.append(", canBeScrubbed=");
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", canBeDismissed=", ", isActive=", sb, this.canBeScrubbed, this.canBeDismissed);
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", isResume=", ", resumeAction=", sb, this.isActive, this.isResume);
        sb.append(runnable);
        sb.append(", isExplicit=");
        sb.append(this.isExplicit);
        sb.append(", suggestionData=");
        sb.append(this.suggestionData);
        sb.append(", token=");
        sb.append(token);
        sb.append(")");
        return sb.toString();
    }
}
