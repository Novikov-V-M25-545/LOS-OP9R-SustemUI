package com.android.systemui.media.controls.domain.pipeline;

import android.R;
import android.app.BroadcastOptions;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.settingslib.Utils;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.media.controls.shared.MediaControlDrawables;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaNotificationAction;
import com.android.systemui.plugins.ActivityStarter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt$$ExternalSyntheticLambda0;
import kotlin.sequences.TransformingSequence;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MediaActionsKt {

    /* JADX INFO: renamed from: com.android.systemui.media.controls.domain.pipeline.MediaActionsKt$getStandardAction$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ MediaController $controller;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.$controller.getTransportControls().play();
                    break;
                case 1:
                    this.$controller.getTransportControls().pause();
                    break;
                case 2:
                    this.$controller.getTransportControls().skipToPrevious();
                    break;
                default:
                    this.$controller.getTransportControls().skipToNext();
                    break;
            }
        }
    }

    public static final boolean access$sendPendingIntent(PendingIntent pendingIntent) {
        try {
            BroadcastOptions broadcastOptionsMakeBasic = BroadcastOptions.makeBasic();
            broadcastOptionsMakeBasic.setInteractive(true);
            broadcastOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
            pendingIntent.send(broadcastOptionsMakeBasic.toBundle());
            return true;
        } catch (PendingIntent.CanceledException e) {
            Log.d("MediaActions", "Intent canceled", e);
            return false;
        }
    }

    public static final Pair createActionsFromNotification(Context context, StatusBarNotification statusBarNotification) {
        ArrayList arrayList;
        Iterable<Notification.Action> iterableSingletonList;
        Icon icon;
        Notification notification = statusBarNotification.getNotification();
        ArrayList arrayList2 = new ArrayList();
        Notification.Action[] actionArr = notification.actions;
        int[] intArray = notification.extras.getIntArray("android.compactActions");
        int i = 0;
        if (intArray != null) {
            arrayList = new ArrayList(intArray.length);
            for (int i2 : intArray) {
                arrayList.add(Integer.valueOf(i2));
            }
        } else {
            arrayList = new ArrayList();
        }
        int size = arrayList.size();
        int i3 = LegacyMediaDataManagerImpl.MAX_NOTIFICATION_ACTIONS;
        List listSubList = arrayList;
        if (size > 3) {
            Log.e("MediaActions", "Too many compact actions for " + statusBarNotification.getKey() + ", limiting to first 3");
            listSubList = arrayList.subList(0, 3);
        }
        if (actionArr != null) {
            int length = actionArr.length;
            int i4 = LegacyMediaDataManagerImpl.MAX_NOTIFICATION_ACTIONS;
            if (length > i4) {
                Log.w("MediaActions", "Too many notification actions for " + statusBarNotification.getKey() + ", limiting to first " + i4);
            }
            if (i4 < 0) {
                throw new IllegalArgumentException(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i4, "Requested element count ", " is less than zero.").toString());
            }
            if (i4 == 0) {
                iterableSingletonList = EmptyList.INSTANCE;
            } else if (i4 >= actionArr.length) {
                iterableSingletonList = ArraysKt.toList(actionArr);
            } else if (i4 == 1) {
                iterableSingletonList = Collections.singletonList(actionArr[0]);
            } else {
                ArrayList arrayList3 = new ArrayList(i4);
                int i5 = 0;
                for (Notification.Action action : actionArr) {
                    arrayList3.add(action);
                    i5++;
                    if (i5 == i4) {
                        break;
                    }
                }
                iterableSingletonList = arrayList3;
            }
            for (Notification.Action action2 : iterableSingletonList) {
                int i6 = i + 1;
                if (action2.getIcon() == null) {
                    if (Log.isLoggable("MediaActions", 4)) {
                        Log.i("MediaActions", "No icon for action " + i + " " + ((Object) action2.title));
                    }
                    listSubList.remove(Integer.valueOf(i));
                } else {
                    int defaultColor = Utils.getColorAttr(R.attr.textColorPrimary, context).getDefaultColor();
                    if (action2.getIcon().getType() == 2) {
                        String packageName = statusBarNotification.getPackageName();
                        Icon icon2 = action2.getIcon();
                        icon2.getClass();
                        icon = Icon.createWithResource(packageName, icon2.getResId());
                    } else {
                        icon = action2.getIcon();
                    }
                    Drawable drawableLoadDrawable = icon.setTint(defaultColor).loadDrawable(context);
                    boolean zIsAuthenticationRequired = action2.isAuthenticationRequired();
                    PendingIntent pendingIntent = action2.actionIntent;
                    CharSequence charSequence = action2.title;
                    MediaNotificationAction mediaNotificationAction = new MediaNotificationAction();
                    mediaNotificationAction.isAuthenticationRequired = zIsAuthenticationRequired;
                    mediaNotificationAction.actionIntent = pendingIntent;
                    mediaNotificationAction.icon = drawableLoadDrawable;
                    mediaNotificationAction.contentDescription = charSequence;
                    VarHandle.storeStoreFence();
                    arrayList2.add(mediaNotificationAction);
                }
                i = i6;
            }
        }
        return new Pair(arrayList2, listSubList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final MediaButton createActionsFromState(Context context, String str, MediaController mediaController) {
        Context context2;
        MediaController mediaController2;
        MediaAction standardAction;
        MediaAction mediaAction;
        PlaybackState playbackState = mediaController.getPlaybackState();
        if (playbackState == null) {
            return null;
        }
        if (NotificationMediaManager.CONNECTING_MEDIA_STATES.contains(Integer.valueOf(playbackState.getState()))) {
            Drawable drawable = context.getDrawable(R.drawable.quickactions_arrowup_right_holo_light);
            ((Animatable) drawable).start();
            context2 = context;
            standardAction = new MediaAction(drawable, null, context.getString(com.android.wm.shell.R.string.controls_media_button_connecting), context.getDrawable(com.android.wm.shell.R.drawable.ic_media_connecting_button_container), Integer.valueOf(R.drawable.quickactions_arrowup_right_holo_light));
            mediaController2 = mediaController;
        } else if (NotificationMediaManager.isPlayingState(playbackState.getState())) {
            standardAction = getStandardAction(context, mediaController, playbackState.getActions(), 2L);
            context2 = context;
            mediaController2 = mediaController;
        } else {
            context2 = context;
            mediaController2 = mediaController;
            standardAction = getStandardAction(context2, mediaController2, playbackState.getActions(), 4L);
        }
        MediaAction standardAction2 = getStandardAction(context2, mediaController2, playbackState.getActions(), 16L);
        MediaAction standardAction3 = getStandardAction(context2, mediaController2, playbackState.getActions(), 32L);
        FilteringSequence filteringSequenceFilterNot = SequencesKt.filterNot(CollectionsKt.asSequence(playbackState.getCustomActions()), new SequencesKt___SequencesKt$$ExternalSyntheticLambda0());
        MediaActionsKt$$ExternalSyntheticLambda0 mediaActionsKt$$ExternalSyntheticLambda0 = new MediaActionsKt$$ExternalSyntheticLambda0();
        mediaActionsKt$$ExternalSyntheticLambda0.f$0 = context2;
        mediaActionsKt$$ExternalSyntheticLambda0.f$1 = str;
        mediaActionsKt$$ExternalSyntheticLambda0.f$2 = mediaController2;
        VarHandle.storeStoreFence();
        Iterator it = new TransformingSequence(filteringSequenceFilterNot, mediaActionsKt$$ExternalSyntheticLambda0).iterator();
        Bundle extras = mediaController2.getExtras();
        boolean z = extras != null && extras.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS");
        Bundle extras2 = mediaController2.getExtras();
        boolean z2 = extras2 != null && extras2.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT");
        if (standardAction2 != null) {
            mediaAction = standardAction2;
        } else if (z) {
            mediaAction = null;
        } else {
            standardAction2 = createActionsFromState$nextCustomAction(it);
            mediaAction = standardAction2;
        }
        if (standardAction3 == null) {
            standardAction3 = z2 ? null : createActionsFromState$nextCustomAction(it);
        }
        return new MediaButton(standardAction, standardAction3, mediaAction, createActionsFromState$nextCustomAction(it), createActionsFromState$nextCustomAction(it), z2, z);
    }

    public static final MediaAction createActionsFromState$nextCustomAction(Iterator it) {
        if (it.hasNext()) {
            return (MediaAction) it.next();
        }
        return null;
    }

    public static final List getNotificationActions(List list, ActivityStarter activityStarter) {
        MediaActionsKt$getNotificationActions$1$runnable$1$1 mediaActionsKt$getNotificationActions$1$runnable$1$1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaNotificationAction mediaNotificationAction = (MediaNotificationAction) it.next();
            PendingIntent pendingIntent = mediaNotificationAction.actionIntent;
            if (pendingIntent != null) {
                mediaActionsKt$getNotificationActions$1$runnable$1$1 = new MediaActionsKt$getNotificationActions$1$runnable$1$1();
                mediaActionsKt$getNotificationActions$1$runnable$1$1.$actionIntent = pendingIntent;
                mediaActionsKt$getNotificationActions$1$runnable$1$1.$activityStarter = activityStarter;
                mediaActionsKt$getNotificationActions$1$runnable$1$1.$action = mediaNotificationAction;
                VarHandle.storeStoreFence();
            } else {
                mediaActionsKt$getNotificationActions$1$runnable$1$1 = null;
            }
            arrayList.add(new MediaAction(mediaNotificationAction.icon, mediaActionsKt$getNotificationActions$1$runnable$1$1, mediaNotificationAction.contentDescription, null, null));
        }
        return arrayList;
    }

    public static final MediaAction getStandardAction(Context context, MediaController mediaController, long j, long j2) {
        if (((j2 != 4 && j2 != 2) || (512 & j) <= 0) && (j & j2) == 0) {
            return null;
        }
        if (j2 == 4) {
            Drawable drawable = context.getDrawable(com.android.wm.shell.R.drawable.ic_media_play_button);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.$controller = mediaController;
            VarHandle.storeStoreFence();
            return new MediaAction(drawable, anonymousClass1, context.getString(com.android.wm.shell.R.string.controls_media_button_play), context.getDrawable(com.android.wm.shell.R.drawable.ic_media_play_button_container), null);
        }
        if (j2 == 2) {
            Drawable drawable2 = context.getDrawable(com.android.wm.shell.R.drawable.ic_media_pause_button);
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
            anonymousClass12.$controller = mediaController;
            VarHandle.storeStoreFence();
            return new MediaAction(drawable2, anonymousClass12, context.getString(com.android.wm.shell.R.string.controls_media_button_pause), context.getDrawable(com.android.wm.shell.R.drawable.ic_media_pause_button_container), null);
        }
        if (j2 == 16) {
            Drawable drawable3 = MediaControlDrawables.prevIcon;
            if (drawable3 == null) {
                drawable3 = context.getDrawable(com.android.wm.shell.R.drawable.ic_media_prev);
                MediaControlDrawables.prevIcon = drawable3;
            }
            Drawable drawable4 = drawable3;
            AnonymousClass1 anonymousClass13 = new AnonymousClass1(2);
            anonymousClass13.$controller = mediaController;
            VarHandle.storeStoreFence();
            return new MediaAction(drawable4, anonymousClass13, context.getString(com.android.wm.shell.R.string.controls_media_button_prev), null, null);
        }
        if (j2 != 32) {
            return null;
        }
        Drawable drawable5 = MediaControlDrawables.nextIcon;
        if (drawable5 == null) {
            drawable5 = context.getDrawable(com.android.wm.shell.R.drawable.ic_media_next);
            MediaControlDrawables.nextIcon = drawable5;
        }
        Drawable drawable6 = drawable5;
        AnonymousClass1 anonymousClass14 = new AnonymousClass1(3);
        anonymousClass14.$controller = mediaController;
        VarHandle.storeStoreFence();
        return new MediaAction(drawable6, anonymousClass14, context.getString(com.android.wm.shell.R.string.controls_media_button_next), null, null);
    }
}
