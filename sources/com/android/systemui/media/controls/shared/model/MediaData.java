package com.android.systemui.media.controls.shared.model;

import android.app.PendingIntent;
import android.graphics.drawable.Icon;
import android.media.session.MediaSession;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.resume.MediaResumeListener$getResumeAction$1;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaData {
    public final List actions;
    public final List actionsToShowInCompact;
    public boolean active;
    public final String app;
    public final Icon appIcon;
    public final int appUid;
    public final CharSequence artist;
    public final Icon artwork;
    public final PendingIntent clickIntent;
    public final long createdTimestampMillis;
    public final MediaDeviceData device;
    public boolean hasCheckedForResume;
    public final boolean initialized;
    public final InstanceId instanceId;
    public final boolean isClearable;
    public final boolean isExplicit;
    public final Boolean isPlaying;
    public long lastActive;
    public final String notificationKey;
    public final String packageName;
    public final int playbackLocation;
    public Runnable resumeAction;
    public final Double resumeProgress;
    public final boolean resumption;
    public final MediaButton semanticActions;
    public final CharSequence song;
    public final SuggestionData suggestionData;
    public final MediaSession.Token token;
    public final int userId;

    public MediaData(int i, boolean z, String str, Icon icon, CharSequence charSequence, CharSequence charSequence2, Icon icon2, List list, List list2, MediaButton mediaButton, String str2, MediaSession.Token token, PendingIntent pendingIntent, MediaDeviceData mediaDeviceData, SuggestionData suggestionData, boolean z2, Runnable runnable, int i2, boolean z3, String str3, boolean z4, Boolean bool, boolean z5, long j, long j2, InstanceId instanceId, int i3, boolean z6, Double d) {
        this.userId = i;
        this.initialized = z;
        this.app = str;
        this.appIcon = icon;
        this.artist = charSequence;
        this.song = charSequence2;
        this.artwork = icon2;
        this.actions = list;
        this.actionsToShowInCompact = list2;
        this.semanticActions = mediaButton;
        this.packageName = str2;
        this.token = token;
        this.clickIntent = pendingIntent;
        this.device = mediaDeviceData;
        this.suggestionData = suggestionData;
        this.active = z2;
        this.resumeAction = runnable;
        this.playbackLocation = i2;
        this.resumption = z3;
        this.notificationKey = str3;
        this.hasCheckedForResume = z4;
        this.isPlaying = bool;
        this.isClearable = z5;
        this.lastActive = j;
        this.createdTimestampMillis = j2;
        this.instanceId = instanceId;
        this.appUid = i3;
        this.isExplicit = z6;
        this.resumeProgress = d;
    }

    public static MediaData copy$default(MediaData mediaData, List list, List list2, MediaButton mediaButton, String str, PendingIntent pendingIntent, MediaDeviceData mediaDeviceData, SuggestionData suggestionData, MediaResumeListener$getResumeAction$1 mediaResumeListener$getResumeAction$1, Boolean bool, long j, long j2, InstanceId instanceId, int i, int i2) {
        int i3;
        boolean z;
        String str2;
        boolean z2;
        int i4 = mediaData.userId;
        boolean z3 = mediaData.initialized;
        String str3 = mediaData.app;
        Icon icon = mediaData.appIcon;
        CharSequence charSequence = mediaData.artist;
        CharSequence charSequence2 = mediaData.song;
        Icon icon2 = mediaData.artwork;
        List list3 = (i2 & 128) != 0 ? mediaData.actions : list;
        List list4 = (i2 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? mediaData.actionsToShowInCompact : list2;
        MediaButton mediaButton2 = (i2 & 512) != 0 ? mediaData.semanticActions : mediaButton;
        String str4 = (i2 & LineageHardwareManager.FEATURE_VIBRATOR) != 0 ? mediaData.packageName : str;
        MediaSession.Token token = (i2 & LineageHardwareManager.FEATURE_TOUCH_HOVERING) != 0 ? mediaData.token : null;
        PendingIntent pendingIntent2 = (i2 & LineageHardwareManager.FEATURE_AUTO_CONTRAST) != 0 ? mediaData.clickIntent : pendingIntent;
        MediaDeviceData mediaDeviceData2 = (i2 & LineageHardwareManager.FEATURE_DISPLAY_MODES) != 0 ? mediaData.device : mediaDeviceData;
        SuggestionData suggestionData2 = (i2 & LineageHardwareManager.FEATURE_READING_ENHANCEMENT) != 0 ? mediaData.suggestionData : suggestionData;
        boolean z4 = (i2 & 32768) != 0 ? mediaData.active : false;
        Runnable runnable = (i2 & 65536) != 0 ? mediaData.resumeAction : mediaResumeListener$getResumeAction$1;
        int i5 = mediaData.playbackLocation;
        if ((i2 & LineageHardwareManager.FEATURE_PICTURE_ADJUSTMENT) != 0) {
            i3 = i5;
            z = mediaData.resumption;
        } else {
            i3 = i5;
            z = true;
        }
        String str5 = mediaData.notificationKey;
        if ((i2 & 1048576) != 0) {
            str2 = str5;
            z2 = mediaData.hasCheckedForResume;
        } else {
            str2 = str5;
            z2 = true;
        }
        Boolean bool2 = (i2 & LineageHardwareManager.FEATURE_ANTI_FLICKER) != 0 ? mediaData.isPlaying : bool;
        boolean z5 = (i2 & 4194304) != 0 ? mediaData.isClearable : true;
        SuggestionData suggestionData3 = suggestionData2;
        long j3 = (i2 & 8388608) != 0 ? mediaData.lastActive : j;
        long j4 = (i2 & 16777216) != 0 ? mediaData.createdTimestampMillis : j2;
        InstanceId instanceId2 = (i2 & 33554432) != 0 ? mediaData.instanceId : instanceId;
        int i6 = (i2 & 67108864) != 0 ? mediaData.appUid : i;
        boolean z6 = mediaData.isExplicit;
        Double d = mediaData.resumeProgress;
        mediaData.getClass();
        return new MediaData(i4, z3, str3, icon, charSequence, charSequence2, icon2, list3, list4, mediaButton2, str4, token, pendingIntent2, mediaDeviceData2, suggestionData3, z4, runnable, i3, z, str2, z2, bool2, z5, j3, j4, instanceId2, i6, z6, d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaData)) {
            return false;
        }
        MediaData mediaData = (MediaData) obj;
        return this.userId == mediaData.userId && this.initialized == mediaData.initialized && Intrinsics.areEqual(this.app, mediaData.app) && Intrinsics.areEqual(this.appIcon, mediaData.appIcon) && Intrinsics.areEqual(this.artist, mediaData.artist) && Intrinsics.areEqual(this.song, mediaData.song) && Intrinsics.areEqual(this.artwork, mediaData.artwork) && Intrinsics.areEqual(this.actions, mediaData.actions) && Intrinsics.areEqual(this.actionsToShowInCompact, mediaData.actionsToShowInCompact) && Intrinsics.areEqual(this.semanticActions, mediaData.semanticActions) && Intrinsics.areEqual(this.packageName, mediaData.packageName) && Intrinsics.areEqual(this.token, mediaData.token) && Intrinsics.areEqual(this.clickIntent, mediaData.clickIntent) && Intrinsics.areEqual(this.device, mediaData.device) && Intrinsics.areEqual(this.suggestionData, mediaData.suggestionData) && this.active == mediaData.active && Intrinsics.areEqual(this.resumeAction, mediaData.resumeAction) && this.playbackLocation == mediaData.playbackLocation && this.resumption == mediaData.resumption && Intrinsics.areEqual(this.notificationKey, mediaData.notificationKey) && this.hasCheckedForResume == mediaData.hasCheckedForResume && Intrinsics.areEqual(this.isPlaying, mediaData.isPlaying) && this.isClearable == mediaData.isClearable && this.lastActive == mediaData.lastActive && this.createdTimestampMillis == mediaData.createdTimestampMillis && Intrinsics.areEqual(this.instanceId, mediaData.instanceId) && this.appUid == mediaData.appUid && this.isExplicit == mediaData.isExplicit && Intrinsics.areEqual(this.resumeProgress, mediaData.resumeProgress);
    }

    public final int hashCode() {
        int iM = TransitionData$$ExternalSyntheticOutline0.m(Integer.hashCode(this.userId) * 31, 31, this.initialized);
        String str = this.app;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        Icon icon = this.appIcon;
        int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
        CharSequence charSequence = this.artist;
        int iHashCode3 = (iHashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.song;
        int iHashCode4 = (iHashCode3 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        Icon icon2 = this.artwork;
        int iM2 = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.actionsToShowInCompact, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.actions, (iHashCode4 + (icon2 == null ? 0 : icon2.hashCode())) * 31, 31), 31);
        MediaButton mediaButton = this.semanticActions;
        int iM3 = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iM2 + (mediaButton == null ? 0 : mediaButton.hashCode())) * 31, this.packageName, 31);
        MediaSession.Token token = this.token;
        int iHashCode5 = (iM3 + (token == null ? 0 : token.hashCode())) * 31;
        PendingIntent pendingIntent = this.clickIntent;
        int iHashCode6 = (iHashCode5 + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31;
        MediaDeviceData mediaDeviceData = this.device;
        int iHashCode7 = (iHashCode6 + (mediaDeviceData == null ? 0 : mediaDeviceData.hashCode())) * 31;
        SuggestionData suggestionData = this.suggestionData;
        int iM4 = TransitionData$$ExternalSyntheticOutline0.m((iHashCode7 + (suggestionData == null ? 0 : suggestionData.hashCode())) * 31, 31, this.active);
        Runnable runnable = this.resumeAction;
        int iM5 = TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.playbackLocation, (iM4 + (runnable == null ? 0 : runnable.hashCode())) * 31, 31), 31, this.resumption);
        String str2 = this.notificationKey;
        int iM6 = TransitionData$$ExternalSyntheticOutline0.m((iM5 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.hasCheckedForResume);
        Boolean bool = this.isPlaying;
        int iM7 = TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.appUid, (this.instanceId.hashCode() + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m((iM6 + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.isClearable), 31, this.lastActive), 31, this.createdTimestampMillis)) * 31, 31), 31, this.isExplicit);
        Double d = this.resumeProgress;
        return iM7 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        Icon icon = this.appIcon;
        CharSequence charSequence = this.artist;
        CharSequence charSequence2 = this.song;
        Icon icon2 = this.artwork;
        List list = this.actions;
        List list2 = this.actionsToShowInCompact;
        MediaSession.Token token = this.token;
        PendingIntent pendingIntent = this.clickIntent;
        boolean z = this.active;
        Runnable runnable = this.resumeAction;
        boolean z2 = this.hasCheckedForResume;
        long j = this.lastActive;
        InstanceId instanceId = this.instanceId;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("MediaData(userId=", this.userId, ", initialized=", this.initialized, ", app=");
        sbM.append(this.app);
        sbM.append(", appIcon=");
        sbM.append(icon);
        sbM.append(", artist=");
        sbM.append((Object) charSequence);
        sbM.append(", song=");
        sbM.append((Object) charSequence2);
        sbM.append(", artwork=");
        sbM.append(icon2);
        sbM.append(", actions=");
        sbM.append(list);
        sbM.append(", actionsToShowInCompact=");
        sbM.append(list2);
        sbM.append(", semanticActions=");
        sbM.append(this.semanticActions);
        sbM.append(", packageName=");
        sbM.append(this.packageName);
        sbM.append(", token=");
        sbM.append(token);
        sbM.append(", clickIntent=");
        sbM.append(pendingIntent);
        sbM.append(", device=");
        sbM.append(this.device);
        sbM.append(", suggestionData=");
        sbM.append(this.suggestionData);
        sbM.append(", active=");
        sbM.append(z);
        sbM.append(", resumeAction=");
        sbM.append(runnable);
        sbM.append(", playbackLocation=");
        sbM.append(this.playbackLocation);
        sbM.append(", resumption=");
        sbM.append(this.resumption);
        sbM.append(", notificationKey=");
        sbM.append(this.notificationKey);
        sbM.append(", hasCheckedForResume=");
        sbM.append(z2);
        sbM.append(", isPlaying=");
        sbM.append(this.isPlaying);
        sbM.append(", isClearable=");
        sbM.append(this.isClearable);
        sbM.append(", lastActive=");
        sbM.append(j);
        sbM.append(", createdTimestampMillis=");
        sbM.append(this.createdTimestampMillis);
        sbM.append(", instanceId=");
        sbM.append(instanceId);
        sbM.append(", appUid=");
        sbM.append(this.appUid);
        sbM.append(", isExplicit=");
        sbM.append(this.isExplicit);
        sbM.append(", resumeProgress=");
        sbM.append(this.resumeProgress);
        sbM.append(")");
        return sbM.toString();
    }

    public MediaData(int i, boolean z, String str, Icon icon, CharSequence charSequence, CharSequence charSequence2, Icon icon2, List list, List list2, MediaButton mediaButton, String str2, MediaSession.Token token, PendingIntent pendingIntent, MediaDeviceData mediaDeviceData, boolean z2, Runnable runnable, int i2, String str3, boolean z3, Boolean bool, boolean z4, long j, long j2, InstanceId instanceId, int i3, boolean z5, Double d, int i4) {
        this((i4 & 1) != 0 ? -1 : i, (i4 & 2) != 0 ? false : z, (i4 & 4) != 0 ? null : str, (i4 & 8) != 0 ? null : icon, (i4 & 16) != 0 ? null : charSequence, (i4 & 32) != 0 ? null : charSequence2, (i4 & 64) != 0 ? null : icon2, (i4 & 128) != 0 ? EmptyList.INSTANCE : list, (i4 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? EmptyList.INSTANCE : list2, (i4 & 512) != 0 ? null : mediaButton, (i4 & LineageHardwareManager.FEATURE_VIBRATOR) != 0 ? "INVALID" : str2, (i4 & LineageHardwareManager.FEATURE_TOUCH_HOVERING) != 0 ? null : token, (i4 & LineageHardwareManager.FEATURE_AUTO_CONTRAST) != 0 ? null : pendingIntent, (i4 & LineageHardwareManager.FEATURE_DISPLAY_MODES) != 0 ? null : mediaDeviceData, null, (32768 & i4) != 0 ? true : z2, (65536 & i4) != 0 ? null : runnable, (131072 & i4) != 0 ? 0 : i2, (262144 & i4) == 0, (524288 & i4) != 0 ? null : str3, (1048576 & i4) != 0 ? false : z3, (2097152 & i4) != 0 ? null : bool, (4194304 & i4) != 0 ? true : z4, (8388608 & i4) != 0 ? 0L : j, (16777216 & i4) == 0 ? j2 : 0L, (33554432 & i4) != 0 ? InstanceId.fakeInstanceId(-1) : instanceId, (67108864 & i4) != 0 ? -1 : i3, (134217728 & i4) != 0 ? false : z5, (i4 & 268435456) != 0 ? null : d);
    }
}
