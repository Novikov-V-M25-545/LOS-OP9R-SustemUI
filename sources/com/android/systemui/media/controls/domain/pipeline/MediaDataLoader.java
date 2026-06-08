package com.android.systemui.media.controls.domain.pipeline;

import android.R;
import android.app.PendingIntent;
import android.app.StatusBarManager;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.media.MediaMetadata;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.settingslib.Utils;
import com.android.systemui.graphics.ImageLoader;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaDeviceData;
import com.android.systemui.media.controls.util.MediaControllerFactory;
import com.android.systemui.media.controls.util.MediaFlags;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DeferredCoroutine;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaDataLoader {
    public static final String[] ART_URIS = {"android.media.metadata.ALBUM_ART_URI", "android.media.metadata.ART_URI", "android.media.metadata.DISPLAY_ICON_URI"};
    public final int artworkHeight;
    public final int artworkWidth;
    public final CoroutineScope backgroundScope;
    public final Context context;
    public final ImageLoader imageLoader;
    public final MediaControllerFactory mediaControllerFactory;
    public final MediaFlags mediaFlags;
    public final ConcurrentHashMap mediaProcessingJobs = new ConcurrentHashMap();
    public final StatusBarManager statusBarManager;
    public final int themeText;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MediaDataLoaderResult {
        public final List actionIcons;
        public final List actionsToShowInCompact;
        public final Icon appIcon;
        public final String appName;
        public final int appUid;
        public final CharSequence artist;
        public final Icon artworkIcon;
        public final PendingIntent clickIntent;
        public final MediaDeviceData device;
        public final boolean isExplicit;
        public final Boolean isPlaying;
        public final int playbackLocation;
        public final Runnable resumeAction;
        public final Double resumeProgress;
        public final MediaButton semanticActions;
        public final CharSequence song;
        public final MediaSession.Token token;

        public MediaDataLoaderResult(String str, Icon icon, CharSequence charSequence, CharSequence charSequence2, Icon icon2, List list, List list2, MediaButton mediaButton, MediaSession.Token token, PendingIntent pendingIntent, MediaDeviceData mediaDeviceData, int i, Boolean bool, int i2, boolean z, Runnable runnable, Double d) {
            this.appName = str;
            this.appIcon = icon;
            this.artist = charSequence;
            this.song = charSequence2;
            this.artworkIcon = icon2;
            this.actionIcons = list;
            this.actionsToShowInCompact = list2;
            this.semanticActions = mediaButton;
            this.token = token;
            this.clickIntent = pendingIntent;
            this.device = mediaDeviceData;
            this.playbackLocation = i;
            this.isPlaying = bool;
            this.appUid = i2;
            this.isExplicit = z;
            this.resumeAction = runnable;
            this.resumeProgress = d;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MediaDataLoaderResult)) {
                return false;
            }
            MediaDataLoaderResult mediaDataLoaderResult = (MediaDataLoaderResult) obj;
            return Intrinsics.areEqual(this.appName, mediaDataLoaderResult.appName) && Intrinsics.areEqual(this.appIcon, mediaDataLoaderResult.appIcon) && Intrinsics.areEqual(this.artist, mediaDataLoaderResult.artist) && Intrinsics.areEqual(this.song, mediaDataLoaderResult.song) && Intrinsics.areEqual(this.artworkIcon, mediaDataLoaderResult.artworkIcon) && Intrinsics.areEqual(this.actionIcons, mediaDataLoaderResult.actionIcons) && Intrinsics.areEqual(this.actionsToShowInCompact, mediaDataLoaderResult.actionsToShowInCompact) && Intrinsics.areEqual(this.semanticActions, mediaDataLoaderResult.semanticActions) && Intrinsics.areEqual(this.token, mediaDataLoaderResult.token) && Intrinsics.areEqual(this.clickIntent, mediaDataLoaderResult.clickIntent) && Intrinsics.areEqual(this.device, mediaDataLoaderResult.device) && this.playbackLocation == mediaDataLoaderResult.playbackLocation && Intrinsics.areEqual(this.isPlaying, mediaDataLoaderResult.isPlaying) && this.appUid == mediaDataLoaderResult.appUid && this.isExplicit == mediaDataLoaderResult.isExplicit && Intrinsics.areEqual(this.resumeAction, mediaDataLoaderResult.resumeAction) && Intrinsics.areEqual(this.resumeProgress, mediaDataLoaderResult.resumeProgress);
        }

        public final int hashCode() {
            String str = this.appName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Icon icon = this.appIcon;
            int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
            CharSequence charSequence = this.artist;
            int iHashCode3 = (iHashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
            CharSequence charSequence2 = this.song;
            int iHashCode4 = (iHashCode3 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
            Icon icon2 = this.artworkIcon;
            int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.actionsToShowInCompact, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.actionIcons, (iHashCode4 + (icon2 == null ? 0 : icon2.hashCode())) * 31, 31), 31);
            MediaButton mediaButton = this.semanticActions;
            int iHashCode5 = (iM + (mediaButton == null ? 0 : mediaButton.hashCode())) * 31;
            MediaSession.Token token = this.token;
            int iHashCode6 = (iHashCode5 + (token == null ? 0 : token.hashCode())) * 31;
            PendingIntent pendingIntent = this.clickIntent;
            int iHashCode7 = (iHashCode6 + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31;
            MediaDeviceData mediaDeviceData = this.device;
            int iM2 = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.playbackLocation, (iHashCode7 + (mediaDeviceData == null ? 0 : mediaDeviceData.hashCode())) * 31, 31);
            Boolean bool = this.isPlaying;
            int iM3 = TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.appUid, (iM2 + (bool == null ? 0 : bool.hashCode())) * 31, 31), 31, this.isExplicit);
            Runnable runnable = this.resumeAction;
            int iHashCode8 = (iM3 + (runnable == null ? 0 : runnable.hashCode())) * 31;
            Double d = this.resumeProgress;
            return iHashCode8 + (d != null ? d.hashCode() : 0);
        }

        public final String toString() {
            Icon icon = this.appIcon;
            CharSequence charSequence = this.artist;
            CharSequence charSequence2 = this.song;
            return "MediaDataLoaderResult(appName=" + this.appName + ", appIcon=" + icon + ", artist=" + ((Object) charSequence) + ", song=" + ((Object) charSequence2) + ", artworkIcon=" + this.artworkIcon + ", actionIcons=" + this.actionIcons + ", actionsToShowInCompact=" + this.actionsToShowInCompact + ", semanticActions=" + this.semanticActions + ", token=" + this.token + ", clickIntent=" + this.clickIntent + ", device=" + this.device + ", playbackLocation=" + this.playbackLocation + ", isPlaying=" + this.isPlaying + ", appUid=" + this.appUid + ", isExplicit=" + this.isExplicit + ", resumeAction=" + this.resumeAction + ", resumeProgress=" + this.resumeProgress + ")";
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$loadBitmapFromUri$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return MediaDataLoader.this.loadBitmapFromUri((MediaMetadata) null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$loadBitmapFromUriForUser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07071 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C07071(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return MediaDataLoader.this.loadBitmapFromUriForUser(null, 0, 0, null, this);
        }
    }

    public MediaDataLoader(Context context, CoroutineScope coroutineScope, MediaControllerFactory mediaControllerFactory, MediaFlags mediaFlags, ImageLoader imageLoader, StatusBarManager statusBarManager, Media3ActionFactory media3ActionFactory) {
        this.context = context;
        this.backgroundScope = coroutineScope;
        this.mediaControllerFactory = mediaControllerFactory;
        this.mediaFlags = mediaFlags;
        this.imageLoader = imageLoader;
        this.statusBarManager = statusBarManager;
        this.artworkWidth = context.getResources().getDimensionPixelSize(R.dimen.config_screenBrightnessMinimumDimAmountFloat);
        this.artworkHeight = context.getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.qs_media_session_height_expanded);
        this.themeText = Utils.getColorAttr(R.attr.textColorPrimary, context).getDefaultColor();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x012e A[Catch: all -> 0x0223, TryCatch #0 {all -> 0x0223, blocks: (B:12:0x0066, B:43:0x0110, B:47:0x012e, B:49:0x0137, B:51:0x013d, B:55:0x014e, B:57:0x0158, B:60:0x015f, B:67:0x0171, B:68:0x0176, B:70:0x017c, B:77:0x018c, B:78:0x0191, B:79:0x0198, B:80:0x019d, B:17:0x007c, B:19:0x0080, B:21:0x008a, B:22:0x008d, B:25:0x0095, B:28:0x009d, B:30:0x00a4, B:32:0x00bd, B:35:0x00c3, B:37:0x00c9, B:39:0x00cf, B:87:0x020e), top: B:100:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0198 A[Catch: all -> 0x0223, TryCatch #0 {all -> 0x0223, blocks: (B:12:0x0066, B:43:0x0110, B:47:0x012e, B:49:0x0137, B:51:0x013d, B:55:0x014e, B:57:0x0158, B:60:0x015f, B:67:0x0171, B:68:0x0176, B:70:0x017c, B:77:0x018c, B:78:0x0191, B:79:0x0198, B:80:0x019d, B:17:0x007c, B:19:0x0080, B:21:0x008a, B:22:0x008d, B:25:0x0095, B:28:0x009d, B:30:0x00a4, B:32:0x00bd, B:35:0x00c3, B:37:0x00c9, B:39:0x00cf, B:87:0x020e), top: B:100:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0200 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$loadMediaDataForResumptionInBackground(com.android.systemui.media.controls.domain.pipeline.MediaDataLoader r30, int r31, android.media.MediaDescription r32, java.lang.Runnable r33, com.android.systemui.media.controls.shared.model.MediaData r34, android.media.session.MediaSession.Token r35, java.lang.String r36, android.app.PendingIntent r37, java.lang.String r38, kotlin.coroutines.jvm.internal.ContinuationImpl r39) {
        /*
            Method dump skipped, instruction units count: 566
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.domain.pipeline.MediaDataLoader.access$loadMediaDataForResumptionInBackground(com.android.systemui.media.controls.domain.pipeline.MediaDataLoader, int, android.media.MediaDescription, java.lang.Runnable, com.android.systemui.media.controls.shared.model.MediaData, android.media.session.MediaSession$Token, java.lang.String, android.app.PendingIntent, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0369 A[Catch: all -> 0x0532, TryCatch #0 {all -> 0x0532, blocks: (B:14:0x0094, B:141:0x0473, B:143:0x047e, B:145:0x0491, B:147:0x04ab, B:148:0x04bc, B:158:0x04e8, B:160:0x04ee, B:163:0x0501, B:166:0x0508, B:170:0x0513, B:151:0x04d5, B:153:0x04db, B:20:0x0104, B:97:0x0310, B:102:0x034a, B:107:0x035f, B:110:0x0369, B:112:0x0372, B:114:0x0387, B:117:0x03ac, B:123:0x03cb, B:126:0x03d5, B:133:0x03f1, B:137:0x0455, B:130:0x03de, B:132:0x03e8, B:111:0x036e, B:23:0x0140, B:39:0x019c, B:41:0x01af, B:50:0x01cb, B:52:0x01ef, B:53:0x01f3, B:56:0x0200, B:58:0x0217, B:61:0x0227, B:62:0x0236, B:64:0x023c, B:67:0x0246, B:73:0x0258, B:79:0x0272, B:91:0x02bb, B:93:0x02c4, B:83:0x027d, B:84:0x028c, B:86:0x0298, B:89:0x02a2, B:75:0x025e, B:77:0x0268, B:70:0x024e, B:26:0x014d, B:28:0x0151, B:30:0x015b, B:32:0x0160), top: B:186:0x0032, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x036e A[Catch: all -> 0x0532, TryCatch #0 {all -> 0x0532, blocks: (B:14:0x0094, B:141:0x0473, B:143:0x047e, B:145:0x0491, B:147:0x04ab, B:148:0x04bc, B:158:0x04e8, B:160:0x04ee, B:163:0x0501, B:166:0x0508, B:170:0x0513, B:151:0x04d5, B:153:0x04db, B:20:0x0104, B:97:0x0310, B:102:0x034a, B:107:0x035f, B:110:0x0369, B:112:0x0372, B:114:0x0387, B:117:0x03ac, B:123:0x03cb, B:126:0x03d5, B:133:0x03f1, B:137:0x0455, B:130:0x03de, B:132:0x03e8, B:111:0x036e, B:23:0x0140, B:39:0x019c, B:41:0x01af, B:50:0x01cb, B:52:0x01ef, B:53:0x01f3, B:56:0x0200, B:58:0x0217, B:61:0x0227, B:62:0x0236, B:64:0x023c, B:67:0x0246, B:73:0x0258, B:79:0x0272, B:91:0x02bb, B:93:0x02c4, B:83:0x027d, B:84:0x028c, B:86:0x0298, B:89:0x02a2, B:75:0x025e, B:77:0x0268, B:70:0x024e, B:26:0x014d, B:28:0x0151, B:30:0x015b, B:32:0x0160), top: B:186:0x0032, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0387 A[Catch: all -> 0x0532, TryCatch #0 {all -> 0x0532, blocks: (B:14:0x0094, B:141:0x0473, B:143:0x047e, B:145:0x0491, B:147:0x04ab, B:148:0x04bc, B:158:0x04e8, B:160:0x04ee, B:163:0x0501, B:166:0x0508, B:170:0x0513, B:151:0x04d5, B:153:0x04db, B:20:0x0104, B:97:0x0310, B:102:0x034a, B:107:0x035f, B:110:0x0369, B:112:0x0372, B:114:0x0387, B:117:0x03ac, B:123:0x03cb, B:126:0x03d5, B:133:0x03f1, B:137:0x0455, B:130:0x03de, B:132:0x03e8, B:111:0x036e, B:23:0x0140, B:39:0x019c, B:41:0x01af, B:50:0x01cb, B:52:0x01ef, B:53:0x01f3, B:56:0x0200, B:58:0x0217, B:61:0x0227, B:62:0x0236, B:64:0x023c, B:67:0x0246, B:73:0x0258, B:79:0x0272, B:91:0x02bb, B:93:0x02c4, B:83:0x027d, B:84:0x028c, B:86:0x0298, B:89:0x02a2, B:75:0x025e, B:77:0x0268, B:70:0x024e, B:26:0x014d, B:28:0x0151, B:30:0x015b, B:32:0x0160), top: B:186:0x0032, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03ac A[Catch: all -> 0x0532, TryCatch #0 {all -> 0x0532, blocks: (B:14:0x0094, B:141:0x0473, B:143:0x047e, B:145:0x0491, B:147:0x04ab, B:148:0x04bc, B:158:0x04e8, B:160:0x04ee, B:163:0x0501, B:166:0x0508, B:170:0x0513, B:151:0x04d5, B:153:0x04db, B:20:0x0104, B:97:0x0310, B:102:0x034a, B:107:0x035f, B:110:0x0369, B:112:0x0372, B:114:0x0387, B:117:0x03ac, B:123:0x03cb, B:126:0x03d5, B:133:0x03f1, B:137:0x0455, B:130:0x03de, B:132:0x03e8, B:111:0x036e, B:23:0x0140, B:39:0x019c, B:41:0x01af, B:50:0x01cb, B:52:0x01ef, B:53:0x01f3, B:56:0x0200, B:58:0x0217, B:61:0x0227, B:62:0x0236, B:64:0x023c, B:67:0x0246, B:73:0x0258, B:79:0x0272, B:91:0x02bb, B:93:0x02c4, B:83:0x027d, B:84:0x028c, B:86:0x0298, B:89:0x02a2, B:75:0x025e, B:77:0x0268, B:70:0x024e, B:26:0x014d, B:28:0x0151, B:30:0x015b, B:32:0x0160), top: B:186:0x0032, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03cb A[Catch: all -> 0x0532, TryCatch #0 {all -> 0x0532, blocks: (B:14:0x0094, B:141:0x0473, B:143:0x047e, B:145:0x0491, B:147:0x04ab, B:148:0x04bc, B:158:0x04e8, B:160:0x04ee, B:163:0x0501, B:166:0x0508, B:170:0x0513, B:151:0x04d5, B:153:0x04db, B:20:0x0104, B:97:0x0310, B:102:0x034a, B:107:0x035f, B:110:0x0369, B:112:0x0372, B:114:0x0387, B:117:0x03ac, B:123:0x03cb, B:126:0x03d5, B:133:0x03f1, B:137:0x0455, B:130:0x03de, B:132:0x03e8, B:111:0x036e, B:23:0x0140, B:39:0x019c, B:41:0x01af, B:50:0x01cb, B:52:0x01ef, B:53:0x01f3, B:56:0x0200, B:58:0x0217, B:61:0x0227, B:62:0x0236, B:64:0x023c, B:67:0x0246, B:73:0x0258, B:79:0x0272, B:91:0x02bb, B:93:0x02c4, B:83:0x027d, B:84:0x028c, B:86:0x0298, B:89:0x02a2, B:75:0x025e, B:77:0x0268, B:70:0x024e, B:26:0x014d, B:28:0x0151, B:30:0x015b, B:32:0x0160), top: B:186:0x0032, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03d5 A[Catch: all -> 0x0532, TryCatch #0 {all -> 0x0532, blocks: (B:14:0x0094, B:141:0x0473, B:143:0x047e, B:145:0x0491, B:147:0x04ab, B:148:0x04bc, B:158:0x04e8, B:160:0x04ee, B:163:0x0501, B:166:0x0508, B:170:0x0513, B:151:0x04d5, B:153:0x04db, B:20:0x0104, B:97:0x0310, B:102:0x034a, B:107:0x035f, B:110:0x0369, B:112:0x0372, B:114:0x0387, B:117:0x03ac, B:123:0x03cb, B:126:0x03d5, B:133:0x03f1, B:137:0x0455, B:130:0x03de, B:132:0x03e8, B:111:0x036e, B:23:0x0140, B:39:0x019c, B:41:0x01af, B:50:0x01cb, B:52:0x01ef, B:53:0x01f3, B:56:0x0200, B:58:0x0217, B:61:0x0227, B:62:0x0236, B:64:0x023c, B:67:0x0246, B:73:0x0258, B:79:0x0272, B:91:0x02bb, B:93:0x02c4, B:83:0x027d, B:84:0x028c, B:86:0x0298, B:89:0x02a2, B:75:0x025e, B:77:0x0268, B:70:0x024e, B:26:0x014d, B:28:0x0151, B:30:0x015b, B:32:0x0160), top: B:186:0x0032, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03e8 A[Catch: all -> 0x0532, TryCatch #0 {all -> 0x0532, blocks: (B:14:0x0094, B:141:0x0473, B:143:0x047e, B:145:0x0491, B:147:0x04ab, B:148:0x04bc, B:158:0x04e8, B:160:0x04ee, B:163:0x0501, B:166:0x0508, B:170:0x0513, B:151:0x04d5, B:153:0x04db, B:20:0x0104, B:97:0x0310, B:102:0x034a, B:107:0x035f, B:110:0x0369, B:112:0x0372, B:114:0x0387, B:117:0x03ac, B:123:0x03cb, B:126:0x03d5, B:133:0x03f1, B:137:0x0455, B:130:0x03de, B:132:0x03e8, B:111:0x036e, B:23:0x0140, B:39:0x019c, B:41:0x01af, B:50:0x01cb, B:52:0x01ef, B:53:0x01f3, B:56:0x0200, B:58:0x0217, B:61:0x0227, B:62:0x0236, B:64:0x023c, B:67:0x0246, B:73:0x0258, B:79:0x0272, B:91:0x02bb, B:93:0x02c4, B:83:0x027d, B:84:0x028c, B:86:0x0298, B:89:0x02a2, B:75:0x025e, B:77:0x0268, B:70:0x024e, B:26:0x014d, B:28:0x0151, B:30:0x015b, B:32:0x0160), top: B:186:0x0032, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0455 A[Catch: all -> 0x0532, TryCatch #0 {all -> 0x0532, blocks: (B:14:0x0094, B:141:0x0473, B:143:0x047e, B:145:0x0491, B:147:0x04ab, B:148:0x04bc, B:158:0x04e8, B:160:0x04ee, B:163:0x0501, B:166:0x0508, B:170:0x0513, B:151:0x04d5, B:153:0x04db, B:20:0x0104, B:97:0x0310, B:102:0x034a, B:107:0x035f, B:110:0x0369, B:112:0x0372, B:114:0x0387, B:117:0x03ac, B:123:0x03cb, B:126:0x03d5, B:133:0x03f1, B:137:0x0455, B:130:0x03de, B:132:0x03e8, B:111:0x036e, B:23:0x0140, B:39:0x019c, B:41:0x01af, B:50:0x01cb, B:52:0x01ef, B:53:0x01f3, B:56:0x0200, B:58:0x0217, B:61:0x0227, B:62:0x0236, B:64:0x023c, B:67:0x0246, B:73:0x0258, B:79:0x0272, B:91:0x02bb, B:93:0x02c4, B:83:0x027d, B:84:0x028c, B:86:0x0298, B:89:0x02a2, B:75:0x025e, B:77:0x0268, B:70:0x024e, B:26:0x014d, B:28:0x0151, B:30:0x015b, B:32:0x0160), top: B:186:0x0032, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x047e A[Catch: all -> 0x0532, TryCatch #0 {all -> 0x0532, blocks: (B:14:0x0094, B:141:0x0473, B:143:0x047e, B:145:0x0491, B:147:0x04ab, B:148:0x04bc, B:158:0x04e8, B:160:0x04ee, B:163:0x0501, B:166:0x0508, B:170:0x0513, B:151:0x04d5, B:153:0x04db, B:20:0x0104, B:97:0x0310, B:102:0x034a, B:107:0x035f, B:110:0x0369, B:112:0x0372, B:114:0x0387, B:117:0x03ac, B:123:0x03cb, B:126:0x03d5, B:133:0x03f1, B:137:0x0455, B:130:0x03de, B:132:0x03e8, B:111:0x036e, B:23:0x0140, B:39:0x019c, B:41:0x01af, B:50:0x01cb, B:52:0x01ef, B:53:0x01f3, B:56:0x0200, B:58:0x0217, B:61:0x0227, B:62:0x0236, B:64:0x023c, B:67:0x0246, B:73:0x0258, B:79:0x0272, B:91:0x02bb, B:93:0x02c4, B:83:0x027d, B:84:0x028c, B:86:0x0298, B:89:0x02a2, B:75:0x025e, B:77:0x0268, B:70:0x024e, B:26:0x014d, B:28:0x0151, B:30:0x015b, B:32:0x0160), top: B:186:0x0032, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0491 A[Catch: all -> 0x0532, TryCatch #0 {all -> 0x0532, blocks: (B:14:0x0094, B:141:0x0473, B:143:0x047e, B:145:0x0491, B:147:0x04ab, B:148:0x04bc, B:158:0x04e8, B:160:0x04ee, B:163:0x0501, B:166:0x0508, B:170:0x0513, B:151:0x04d5, B:153:0x04db, B:20:0x0104, B:97:0x0310, B:102:0x034a, B:107:0x035f, B:110:0x0369, B:112:0x0372, B:114:0x0387, B:117:0x03ac, B:123:0x03cb, B:126:0x03d5, B:133:0x03f1, B:137:0x0455, B:130:0x03de, B:132:0x03e8, B:111:0x036e, B:23:0x0140, B:39:0x019c, B:41:0x01af, B:50:0x01cb, B:52:0x01ef, B:53:0x01f3, B:56:0x0200, B:58:0x0217, B:61:0x0227, B:62:0x0236, B:64:0x023c, B:67:0x0246, B:73:0x0258, B:79:0x0272, B:91:0x02bb, B:93:0x02c4, B:83:0x027d, B:84:0x028c, B:86:0x0298, B:89:0x02a2, B:75:0x025e, B:77:0x0268, B:70:0x024e, B:26:0x014d, B:28:0x0151, B:30:0x015b, B:32:0x0160), top: B:186:0x0032, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04d5 A[Catch: all -> 0x0532, TryCatch #0 {all -> 0x0532, blocks: (B:14:0x0094, B:141:0x0473, B:143:0x047e, B:145:0x0491, B:147:0x04ab, B:148:0x04bc, B:158:0x04e8, B:160:0x04ee, B:163:0x0501, B:166:0x0508, B:170:0x0513, B:151:0x04d5, B:153:0x04db, B:20:0x0104, B:97:0x0310, B:102:0x034a, B:107:0x035f, B:110:0x0369, B:112:0x0372, B:114:0x0387, B:117:0x03ac, B:123:0x03cb, B:126:0x03d5, B:133:0x03f1, B:137:0x0455, B:130:0x03de, B:132:0x03e8, B:111:0x036e, B:23:0x0140, B:39:0x019c, B:41:0x01af, B:50:0x01cb, B:52:0x01ef, B:53:0x01f3, B:56:0x0200, B:58:0x0217, B:61:0x0227, B:62:0x0236, B:64:0x023c, B:67:0x0246, B:73:0x0258, B:79:0x0272, B:91:0x02bb, B:93:0x02c4, B:83:0x027d, B:84:0x028c, B:86:0x0298, B:89:0x02a2, B:75:0x025e, B:77:0x0268, B:70:0x024e, B:26:0x014d, B:28:0x0151, B:30:0x015b, B:32:0x0160), top: B:186:0x0032, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x04ee A[Catch: all -> 0x0532, TryCatch #0 {all -> 0x0532, blocks: (B:14:0x0094, B:141:0x0473, B:143:0x047e, B:145:0x0491, B:147:0x04ab, B:148:0x04bc, B:158:0x04e8, B:160:0x04ee, B:163:0x0501, B:166:0x0508, B:170:0x0513, B:151:0x04d5, B:153:0x04db, B:20:0x0104, B:97:0x0310, B:102:0x034a, B:107:0x035f, B:110:0x0369, B:112:0x0372, B:114:0x0387, B:117:0x03ac, B:123:0x03cb, B:126:0x03d5, B:133:0x03f1, B:137:0x0455, B:130:0x03de, B:132:0x03e8, B:111:0x036e, B:23:0x0140, B:39:0x019c, B:41:0x01af, B:50:0x01cb, B:52:0x01ef, B:53:0x01f3, B:56:0x0200, B:58:0x0217, B:61:0x0227, B:62:0x0236, B:64:0x023c, B:67:0x0246, B:73:0x0258, B:79:0x0272, B:91:0x02bb, B:93:0x02c4, B:83:0x027d, B:84:0x028c, B:86:0x0298, B:89:0x02a2, B:75:0x025e, B:77:0x0268, B:70:0x024e, B:26:0x014d, B:28:0x0151, B:30:0x015b, B:32:0x0160), top: B:186:0x0032, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0501 A[Catch: all -> 0x0532, TryCatch #0 {all -> 0x0532, blocks: (B:14:0x0094, B:141:0x0473, B:143:0x047e, B:145:0x0491, B:147:0x04ab, B:148:0x04bc, B:158:0x04e8, B:160:0x04ee, B:163:0x0501, B:166:0x0508, B:170:0x0513, B:151:0x04d5, B:153:0x04db, B:20:0x0104, B:97:0x0310, B:102:0x034a, B:107:0x035f, B:110:0x0369, B:112:0x0372, B:114:0x0387, B:117:0x03ac, B:123:0x03cb, B:126:0x03d5, B:133:0x03f1, B:137:0x0455, B:130:0x03de, B:132:0x03e8, B:111:0x036e, B:23:0x0140, B:39:0x019c, B:41:0x01af, B:50:0x01cb, B:52:0x01ef, B:53:0x01f3, B:56:0x0200, B:58:0x0217, B:61:0x0227, B:62:0x0236, B:64:0x023c, B:67:0x0246, B:73:0x0258, B:79:0x0272, B:91:0x02bb, B:93:0x02c4, B:83:0x027d, B:84:0x028c, B:86:0x0298, B:89:0x02a2, B:75:0x025e, B:77:0x0268, B:70:0x024e, B:26:0x014d, B:28:0x0151, B:30:0x015b, B:32:0x0160), top: B:186:0x0032, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0522 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01af A[Catch: all -> 0x0532, TRY_LEAVE, TryCatch #0 {all -> 0x0532, blocks: (B:14:0x0094, B:141:0x0473, B:143:0x047e, B:145:0x0491, B:147:0x04ab, B:148:0x04bc, B:158:0x04e8, B:160:0x04ee, B:163:0x0501, B:166:0x0508, B:170:0x0513, B:151:0x04d5, B:153:0x04db, B:20:0x0104, B:97:0x0310, B:102:0x034a, B:107:0x035f, B:110:0x0369, B:112:0x0372, B:114:0x0387, B:117:0x03ac, B:123:0x03cb, B:126:0x03d5, B:133:0x03f1, B:137:0x0455, B:130:0x03de, B:132:0x03e8, B:111:0x036e, B:23:0x0140, B:39:0x019c, B:41:0x01af, B:50:0x01cb, B:52:0x01ef, B:53:0x01f3, B:56:0x0200, B:58:0x0217, B:61:0x0227, B:62:0x0236, B:64:0x023c, B:67:0x0246, B:73:0x0258, B:79:0x0272, B:91:0x02bb, B:93:0x02c4, B:83:0x027d, B:84:0x028c, B:86:0x0298, B:89:0x02a2, B:75:0x025e, B:77:0x0268, B:70:0x024e, B:26:0x014d, B:28:0x0151, B:30:0x015b, B:32:0x0160), top: B:186:0x0032, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01cb A[Catch: all -> 0x0532, TRY_ENTER, TryCatch #0 {all -> 0x0532, blocks: (B:14:0x0094, B:141:0x0473, B:143:0x047e, B:145:0x0491, B:147:0x04ab, B:148:0x04bc, B:158:0x04e8, B:160:0x04ee, B:163:0x0501, B:166:0x0508, B:170:0x0513, B:151:0x04d5, B:153:0x04db, B:20:0x0104, B:97:0x0310, B:102:0x034a, B:107:0x035f, B:110:0x0369, B:112:0x0372, B:114:0x0387, B:117:0x03ac, B:123:0x03cb, B:126:0x03d5, B:133:0x03f1, B:137:0x0455, B:130:0x03de, B:132:0x03e8, B:111:0x036e, B:23:0x0140, B:39:0x019c, B:41:0x01af, B:50:0x01cb, B:52:0x01ef, B:53:0x01f3, B:56:0x0200, B:58:0x0217, B:61:0x0227, B:62:0x0236, B:64:0x023c, B:67:0x0246, B:73:0x0258, B:79:0x0272, B:91:0x02bb, B:93:0x02c4, B:83:0x027d, B:84:0x028c, B:86:0x0298, B:89:0x02a2, B:75:0x025e, B:77:0x0268, B:70:0x024e, B:26:0x014d, B:28:0x0151, B:30:0x015b, B:32:0x0160), top: B:186:0x0032, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$loadMediaDataInBackground(com.android.systemui.media.controls.domain.pipeline.MediaDataLoader r38, java.lang.String r39, android.service.notification.StatusBarNotification r40, boolean r41, kotlin.coroutines.jvm.internal.ContinuationImpl r42) {
        /*
            Method dump skipped, instruction units count: 1349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.domain.pipeline.MediaDataLoader.access$loadMediaDataInBackground(com.android.systemui.media.controls.domain.pipeline.MediaDataLoader, java.lang.String, android.service.notification.StatusBarNotification, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final MediaDeviceData getDeviceInfoForRemoteCast(StatusBarNotification statusBarNotification, String str) {
        Bundle bundle = statusBarNotification.getNotification().extras;
        CharSequence charSequence = bundle.getCharSequence("android.mediaRemoteDevice", null);
        int i = bundle.getInt("android.mediaRemoteIcon", -1);
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("android.mediaRemoteIntent", PendingIntent.class);
        if (Log.isLoggable("MediaDataLoader", 3)) {
            Log.d("MediaDataLoader", str + " is RCN for " + ((Object) charSequence));
        }
        if (charSequence == null || i <= -1) {
            return null;
        }
        return new MediaDeviceData(pendingIntent != null && pendingIntent.isActivity(), Icon.createWithResource(statusBarNotification.getPackageName(), i).loadDrawable(statusBarNotification.getPackageContext(this.context)), charSequence, pendingIntent, null, 16);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005a -> B:30:0x0093). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0075 -> B:23:0x0079). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object loadBitmapFromUri(android.media.MediaMetadata r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.android.systemui.media.controls.domain.pipeline.MediaDataLoader.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r13
            com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$loadBitmapFromUri$1 r0 = (com.android.systemui.media.controls.domain.pipeline.MediaDataLoader.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$loadBitmapFromUri$1 r0 = new com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$loadBitmapFromUri$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 != r4) goto L3c
            int r12 = r0.I$1
            int r2 = r0.I$0
            java.lang.Object r5 = r0.L$3
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r0.L$2
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r0.L$1
            java.lang.String[] r6 = (java.lang.String[]) r6
            java.lang.Object r7 = r0.L$0
            android.media.MediaMetadata r7 = (android.media.MediaMetadata) r7
            kotlin.ResultKt.throwOnFailure(r13)
            goto L79
        L3c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L44:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.String[] r13 = com.android.systemui.media.controls.domain.pipeline.MediaDataLoader.ART_URIS
            r2 = 0
            r6 = r13
            r13 = r12
            r12 = r3
        L4d:
            r5 = 0
            if (r2 >= r12) goto L95
            r7 = r6[r2]
            java.lang.String r8 = r13.getString(r7)
            boolean r9 = android.text.TextUtils.isEmpty(r8)
            if (r9 != 0) goto L93
            android.net.Uri r8 = android.net.Uri.parse(r8)
            r0.L$0 = r13
            r0.L$1 = r6
            r0.L$2 = r7
            r0.L$3 = r5
            r0.I$0 = r2
            r0.I$1 = r12
            r0.label = r4
            java.lang.Object r5 = r11.loadBitmapFromUri(r8, r0)
            if (r5 != r1) goto L75
            return r1
        L75:
            r10 = r7
            r7 = r13
            r13 = r5
            r5 = r10
        L79:
            android.graphics.Bitmap r13 = (android.graphics.Bitmap) r13
            kotlin.coroutines.CoroutineContext r8 = r0.getContext()
            kotlinx.coroutines.JobKt.ensureActive(r8)
            if (r13 == 0) goto L92
            java.lang.String r11 = "MediaDataLoader"
            boolean r12 = android.util.Log.isLoggable(r11, r3)
            if (r12 == 0) goto L91
            java.lang.String r12 = "loaded art from "
            androidx.fragment.app.FragmentManagerViewModel$$ExternalSyntheticOutline0.m(r12, r5, r11)
        L91:
            return r13
        L92:
            r13 = r7
        L93:
            int r2 = r2 + r4
            goto L4d
        L95:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.domain.pipeline.MediaDataLoader.loadBitmapFromUri(android.media.MediaMetadata, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object loadBitmapFromUriForUser(android.net.Uri r13, int r14, int r15, java.lang.String r16, kotlin.coroutines.jvm.internal.ContinuationImpl r17) {
        /*
            r12 = this;
            r0 = r17
            boolean r1 = r0 instanceof com.android.systemui.media.controls.domain.pipeline.MediaDataLoader.C07071
            if (r1 == 0) goto L15
            r1 = r0
            com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$loadBitmapFromUriForUser$1 r1 = (com.android.systemui.media.controls.domain.pipeline.MediaDataLoader.C07071) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$loadBitmapFromUriForUser$1 r1 = new com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$loadBitmapFromUriForUser$1
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L41
            if (r3 != r4) goto L39
            java.lang.Object r12 = r1.L$2
            android.app.IUriGrantsManager r12 = (android.app.IUriGrantsManager) r12
            java.lang.Object r12 = r1.L$1
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r12 = r1.L$0
            android.net.Uri r12 = (android.net.Uri) r12
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.SecurityException -> L36
            return r0
        L36:
            r0 = move-exception
            r12 = r0
            goto L6b
        L39:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L41:
            kotlin.ResultKt.throwOnFailure(r0)
            android.app.IUriGrantsManager r6 = android.app.UriGrantsManager.getService()     // Catch: java.lang.SecurityException -> L36
            android.net.Uri r9 = android.content.ContentProvider.getUriWithoutUserId(r13)     // Catch: java.lang.SecurityException -> L36
            int r11 = android.content.ContentProvider.getUserIdFromUri(r13, r14)     // Catch: java.lang.SecurityException -> L36
            r10 = 1
            r7 = r15
            r8 = r16
            r6.checkGrantUriPermission_ignoreNonSystem(r7, r8, r9, r10, r11)     // Catch: java.lang.SecurityException -> L36
            r1.L$0 = r5     // Catch: java.lang.SecurityException -> L36
            r1.L$1 = r5     // Catch: java.lang.SecurityException -> L36
            r1.L$2 = r5     // Catch: java.lang.SecurityException -> L36
            r1.I$0 = r14     // Catch: java.lang.SecurityException -> L36
            r1.I$1 = r15     // Catch: java.lang.SecurityException -> L36
            r1.label = r4     // Catch: java.lang.SecurityException -> L36
            java.lang.Object r12 = r12.loadBitmapFromUri(r13, r1)     // Catch: java.lang.SecurityException -> L36
            if (r12 != r2) goto L6a
            return r2
        L6a:
            return r12
        L6b:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "Failed to get URI permission: "
            r13.<init>(r14)
            r13.append(r12)
            java.lang.String r12 = r13.toString()
            java.lang.String r13 = "MediaDataLoader"
            android.util.Log.e(r13, r12)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.domain.pipeline.MediaDataLoader.loadBitmapFromUriForUser(android.net.Uri, int, int, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object loadMediaData(String str, StatusBarNotification statusBarNotification, boolean z, SuspendLambda suspendLambda) throws Throwable {
        MediaDataLoader$loadMediaData$loadMediaJob$1 mediaDataLoader$loadMediaData$loadMediaJob$1 = new MediaDataLoader$loadMediaData$loadMediaJob$1(this, str, statusBarNotification, z, null);
        Object objPut = null;
        DeferredCoroutine deferredCoroutineAsyncTraced$default = CoroutineTracingKt.asyncTraced$default(this.backgroundScope, null, null, mediaDataLoader$loadMediaData$loadMediaJob$1, 7);
        MediaDataLoader$$ExternalSyntheticLambda0 mediaDataLoader$$ExternalSyntheticLambda0 = new MediaDataLoader$$ExternalSyntheticLambda0();
        mediaDataLoader$$ExternalSyntheticLambda0.f$0 = this;
        mediaDataLoader$$ExternalSyntheticLambda0.f$1 = str;
        mediaDataLoader$$ExternalSyntheticLambda0.f$2 = deferredCoroutineAsyncTraced$default;
        VarHandle.storeStoreFence();
        deferredCoroutineAsyncTraced$default.invokeOnCompletion(mediaDataLoader$$ExternalSyntheticLambda0);
        if (!z) {
            objPut = this.mediaProcessingJobs.put(str, deferredCoroutineAsyncTraced$default);
            Job job = (Job) objPut;
            if (job != null) {
                job.cancel(ExceptionsKt.CancellationException("New processing job incoming.", null));
            }
        }
        if (Log.isLoggable("MediaDataLoader", 3)) {
            Log.d("MediaDataLoader", "Loading media data for " + str + "... / existing job: " + objPut);
        }
        Object objAwaitInternal = deferredCoroutineAsyncTraced$default.awaitInternal(suspendLambda);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objAwaitInternal;
    }

    public final Object loadBitmapFromUri(Uri uri, ContinuationImpl continuationImpl) {
        if (!CollectionsKt.contains(Arrays.asList("content", "android.resource", "file"), uri.getScheme())) {
            Log.w("MediaDataLoader", "Invalid album art uri " + uri);
            return null;
        }
        return this.imageLoader.loadBitmap(new ImageLoader.Uri(uri), this.artworkWidth, this.artworkHeight, continuationImpl);
    }
}
