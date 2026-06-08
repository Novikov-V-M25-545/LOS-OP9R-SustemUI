package com.android.systemui.media.remedia.data.repository;

import android.app.PendingIntent;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import com.android.internal.logging.InstanceId;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.shared.model.MediaDeviceData;
import com.android.systemui.media.remedia.data.model.MediaDataModel;
import com.android.systemui.media.remedia.shared.model.MediaColorScheme;
import com.android.systemui.media.remedia.shared.model.MediaSessionState;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class MediaRepositoryImpl$toDataModel$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Icon $background;
    final /* synthetic */ MediaController $controller;
    final /* synthetic */ Icon $icon;
    final /* synthetic */ MediaData $this_toDataModel;
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    final /* synthetic */ MediaRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaRepositoryImpl$toDataModel$2(MediaController mediaController, MediaData mediaData, Icon icon, Icon icon2, MediaRepositoryImpl mediaRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.$controller = mediaController;
        this.$this_toDataModel = mediaData;
        this.$icon = icon;
        this.$background = icon2;
        this.this$0 = mediaRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaRepositoryImpl$toDataModel$2(this.$controller, this.$this_toDataModel, this.$icon, this.$background, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaRepositoryImpl$toDataModel$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        long j;
        long j2;
        long position;
        String strValueOf;
        Icon icon;
        Icon icon2;
        Object objAccess$getScheme;
        String str;
        String str2;
        int i;
        String str3;
        int i2;
        InstanceId instanceId;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            j = 0;
            ResultKt.throwOnFailure(obj);
            MediaController mediaController = this.$controller;
            MediaMetadata metadata = mediaController != null ? mediaController.getMetadata() : null;
            MediaController mediaController2 = this.$controller;
            PlaybackState playbackState = mediaController2 != null ? mediaController2.getPlaybackState() : null;
            j2 = metadata != null ? metadata.getLong("android.media.metadata.DURATION") : 0L;
            position = playbackState != null ? playbackState.getPosition() : 0L;
            int state = playbackState != null ? playbackState.getState() : 0;
            MediaData mediaData = this.$this_toDataModel;
            InstanceId instanceId2 = mediaData.instanceId;
            int i4 = mediaData.appUid;
            String str4 = mediaData.packageName;
            strValueOf = String.valueOf(mediaData.app);
            icon = this.$icon;
            icon2 = this.$background;
            String strValueOf2 = String.valueOf(this.$this_toDataModel.song);
            String strValueOf3 = String.valueOf(this.$this_toDataModel.artist);
            MediaRepositoryImpl mediaRepositoryImpl = this.this$0;
            MediaData mediaData2 = this.$this_toDataModel;
            android.graphics.drawable.Icon icon3 = mediaData2.artwork;
            String str5 = mediaData2.packageName;
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = instanceId2;
            this.L$3 = str4;
            this.L$4 = strValueOf;
            this.L$5 = icon;
            this.L$6 = icon2;
            this.L$7 = strValueOf2;
            this.L$8 = strValueOf3;
            this.J$0 = j2;
            this.J$1 = position;
            this.I$0 = state;
            this.I$1 = i4;
            this.label = 1;
            int i5 = state;
            objAccess$getScheme = MediaRepositoryImpl.access$getScheme(mediaRepositoryImpl, icon3, str5, this);
            if (objAccess$getScheme == coroutineSingletons) {
                return coroutineSingletons;
            }
            str = strValueOf2;
            str2 = strValueOf3;
            i = i4;
            str3 = str4;
            i2 = i5;
            instanceId = instanceId2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i6 = this.I$1;
            i2 = this.I$0;
            position = this.J$1;
            j2 = this.J$0;
            String str6 = (String) this.L$8;
            String str7 = (String) this.L$7;
            icon2 = (Icon) this.L$6;
            icon = (Icon) this.L$5;
            strValueOf = (String) this.L$4;
            String str8 = (String) this.L$3;
            j = 0;
            InstanceId instanceId3 = (InstanceId) this.L$2;
            ResultKt.throwOnFailure(obj);
            i = i6;
            str3 = str8;
            instanceId = instanceId3;
            str2 = str6;
            str = str7;
            objAccess$getScheme = obj;
        }
        long j3 = position;
        long j4 = j2;
        Icon icon4 = icon2;
        Icon icon5 = icon;
        String str9 = strValueOf;
        MediaColorScheme mediaColorScheme = (MediaColorScheme) objAccess$getScheme;
        MediaData mediaData3 = this.$this_toDataModel;
        List list = mediaData3.actions;
        MediaButton mediaButton = mediaData3.semanticActions;
        MediaDeviceData mediaDeviceData = mediaData3.device;
        PendingIntent pendingIntent = mediaData3.clickIntent;
        MediaSessionState mediaSessionState = NotificationMediaManager.isPlayingState(i2) ? MediaSessionState.Playing.INSTANCE : NotificationMediaManager.CONNECTING_MEDIA_STATES.contains(Integer.valueOf(i2)) ? MediaSessionState.Buffering.INSTANCE : MediaSessionState.Paused.INSTANCE;
        boolean z = i2 != 0 && j4 > j;
        MediaData mediaData4 = this.$this_toDataModel;
        return new MediaDataModel(instanceId, i, str3, str9, icon5, icon4, str, str2, mediaColorScheme, list, mediaButton, mediaDeviceData, pendingIntent, mediaSessionState, j4, j3, z, mediaData4.isClearable, mediaData4.active, mediaData4.resumption, mediaData4.resumeAction, mediaData4.isExplicit, mediaData4.suggestionData, mediaData4.token);
    }
}
