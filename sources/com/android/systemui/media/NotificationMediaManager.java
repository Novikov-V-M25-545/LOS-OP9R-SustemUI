package com.android.systemui.media;

import android.content.Context;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.os.Handler;
import android.service.notification.StatusBarNotification;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Optional;
import java.util.concurrent.Executor;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationMediaManager implements Dumpable {
    public static final HashSet CONNECTING_MEDIA_STATES;
    public static final HashSet PAUSED_MEDIA_STATES;
    public final Executor mBackgroundExecutor;
    public final Context mContext;
    public final Handler mHandler;
    MediaController mMediaController;
    public final MediaDataManager mMediaDataManager;
    final MediaController.Callback mMediaListener = new AnonymousClass1();
    public final ArrayList mMediaListeners = new ArrayList();
    public MediaMetadata mMediaMetadata;
    public String mMediaNotificationKey;
    public final NotifCollection mNotifCollection;
    public final NotifPipeline mNotifPipeline;
    public final NotificationVisibilityProvider mVisibilityProvider;

    /* JADX INFO: renamed from: com.android.systemui.media.NotificationMediaManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends MediaController.Callback {
        public AnonymousClass1() {
        }

        @Override // android.media.session.MediaController.Callback
        public final void onMetadataChanged(MediaMetadata mediaMetadata) {
            super.onMetadataChanged(mediaMetadata);
            Executor executor = NotificationMediaManager.this.mBackgroundExecutor;
            NotificationMediaManager$$ExternalSyntheticLambda0 notificationMediaManager$$ExternalSyntheticLambda0 = new NotificationMediaManager$$ExternalSyntheticLambda0(3);
            notificationMediaManager$$ExternalSyntheticLambda0.f$0 = this;
            notificationMediaManager$$ExternalSyntheticLambda0.f$1 = mediaMetadata;
            VarHandle.storeStoreFence();
            executor.execute(notificationMediaManager$$ExternalSyntheticLambda0);
            NotificationMediaManager.this.dispatchUpdateMediaMetaData();
        }

        @Override // android.media.session.MediaController.Callback
        public final void onPlaybackStateChanged(PlaybackState playbackState) {
            super.onPlaybackStateChanged(playbackState);
            if (playbackState != null) {
                int state = playbackState.getState();
                if (state == 1 || state == 7 || state == 0) {
                    NotificationMediaManager notificationMediaManager = NotificationMediaManager.this;
                    Executor executor = notificationMediaManager.mBackgroundExecutor;
                    NotificationMediaManager$$ExternalSyntheticLambda5 notificationMediaManager$$ExternalSyntheticLambda5 = new NotificationMediaManager$$ExternalSyntheticLambda5();
                    notificationMediaManager$$ExternalSyntheticLambda5.f$0 = notificationMediaManager;
                    VarHandle.storeStoreFence();
                    executor.execute(notificationMediaManager$$ExternalSyntheticLambda5);
                }
                NotificationMediaManager.this.findAndUpdateMediaNotifications();
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.media.NotificationMediaManager$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements NotifCollectionListener {
        public /* synthetic */ NotificationMediaManager this$0;

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryAdded(NotificationEntry notificationEntry) {
            this.this$0.mMediaDataManager.onNotificationAdded(notificationEntry.mSbn, notificationEntry.key);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryBind(NotificationEntry notificationEntry, StatusBarNotification statusBarNotification) {
            this.this$0.findAndUpdateMediaNotifications();
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryCleanUp(NotificationEntry notificationEntry) {
            NotificationMediaManager notificationMediaManager = this.this$0;
            if (notificationEntry.key.equals(notificationMediaManager.mMediaNotificationKey)) {
                Executor executor = notificationMediaManager.mBackgroundExecutor;
                NotificationMediaManager$$ExternalSyntheticLambda5 notificationMediaManager$$ExternalSyntheticLambda5 = new NotificationMediaManager$$ExternalSyntheticLambda5();
                notificationMediaManager$$ExternalSyntheticLambda5.f$0 = notificationMediaManager;
                VarHandle.storeStoreFence();
                executor.execute(notificationMediaManager$$ExternalSyntheticLambda5);
                notificationMediaManager.dispatchUpdateMediaMetaData();
            }
            notificationMediaManager.mMediaDataManager.onNotificationRemoved(notificationEntry.key);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
            NotificationMediaManager notificationMediaManager = this.this$0;
            if (notificationEntry.key.equals(notificationMediaManager.mMediaNotificationKey)) {
                Executor executor = notificationMediaManager.mBackgroundExecutor;
                NotificationMediaManager$$ExternalSyntheticLambda5 notificationMediaManager$$ExternalSyntheticLambda5 = new NotificationMediaManager$$ExternalSyntheticLambda5();
                notificationMediaManager$$ExternalSyntheticLambda5.f$0 = notificationMediaManager;
                VarHandle.storeStoreFence();
                executor.execute(notificationMediaManager$$ExternalSyntheticLambda5);
                notificationMediaManager.dispatchUpdateMediaMetaData();
            }
            notificationMediaManager.mMediaDataManager.onNotificationRemoved(notificationEntry.key);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryUpdated(NotificationEntry notificationEntry) {
            this.this$0.mMediaDataManager.onNotificationAdded(notificationEntry.mSbn, notificationEntry.key);
        }
    }

    static {
        HashSet hashSet = new HashSet();
        PAUSED_MEDIA_STATES = hashSet;
        HashSet hashSet2 = new HashSet();
        CONNECTING_MEDIA_STATES = hashSet2;
        hashSet.add(0);
        hashSet.add(1);
        hashSet.add(2);
        hashSet.add(7);
        hashSet2.add(8);
        hashSet2.add(6);
    }

    public NotificationMediaManager(Context context, NotificationVisibilityProvider notificationVisibilityProvider, NotifPipeline notifPipeline, NotifCollection notifCollection, MediaDataManager mediaDataManager, DumpManager dumpManager, Executor executor, Handler handler) {
        this.mContext = context;
        this.mVisibilityProvider = notificationVisibilityProvider;
        this.mMediaDataManager = mediaDataManager;
        this.mNotifPipeline = notifPipeline;
        this.mNotifCollection = notifCollection;
        this.mBackgroundExecutor = executor;
        this.mHandler = handler;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addCollectionListener(anonymousClass2);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        mediaDataManager.addListener(anonymousClass3);
        dumpManager.registerDumpable(this);
    }

    public static boolean isPlayingState(int i) {
        return (PAUSED_MEDIA_STATES.contains(Integer.valueOf(i)) || CONNECTING_MEDIA_STATES.contains(Integer.valueOf(i))) ? false : true;
    }

    public final void dispatchUpdateMediaMetaData() {
        ArrayList arrayList = new ArrayList(this.mMediaListeners);
        Executor executor = this.mBackgroundExecutor;
        NotificationMediaManager$$ExternalSyntheticLambda0 notificationMediaManager$$ExternalSyntheticLambda0 = new NotificationMediaManager$$ExternalSyntheticLambda0(2);
        notificationMediaManager$$ExternalSyntheticLambda0.f$0 = this;
        notificationMediaManager$$ExternalSyntheticLambda0.f$1 = arrayList;
        VarHandle.storeStoreFence();
        executor.execute(notificationMediaManager$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.print("    mMediaNotificationKey=");
        printWriter.println(this.mMediaNotificationKey);
        printWriter.print("    mMediaController=");
        printWriter.print(this.mMediaController);
        if (this.mMediaController != null) {
            printWriter.print(" state=" + this.mMediaController.getPlaybackState());
        }
        printWriter.println();
        printWriter.print("    mMediaMetadata=");
        printWriter.print(this.mMediaMetadata);
        if (this.mMediaMetadata != null) {
            printWriter.print(" title=" + ((Object) this.mMediaMetadata.getText("android.media.metadata.TITLE")));
        }
        printWriter.println();
    }

    public final void findAndUpdateMediaNotifications() {
        Collection allNotifs = this.mNotifPipeline.getAllNotifs();
        ArrayList arrayList = new ArrayList();
        Iterator it = allNotifs.iterator();
        while (it.hasNext()) {
            arrayList.add(((NotificationEntry) it.next()).mSbn);
        }
        Executor executor = this.mBackgroundExecutor;
        NotificationMediaManager$$ExternalSyntheticLambda0 notificationMediaManager$$ExternalSyntheticLambda0 = new NotificationMediaManager$$ExternalSyntheticLambda0(1);
        notificationMediaManager$$ExternalSyntheticLambda0.f$0 = this;
        notificationMediaManager$$ExternalSyntheticLambda0.f$1 = arrayList;
        VarHandle.storeStoreFence();
        executor.execute(notificationMediaManager$$ExternalSyntheticLambda0);
        dispatchUpdateMediaMetaData();
    }

    /* JADX INFO: renamed from: com.android.systemui.media.NotificationMediaManager$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements MediaDataManager.Listener {
        public /* synthetic */ NotificationMediaManager this$0;

        @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener
        public final void onMediaDataRemoved(String str, boolean z) {
            if (!z) {
                BluetoothUtils$$ExternalSyntheticOutline0.m("Not dismissing ", str, " because it was removed by the system", "NotificationMediaManager");
                return;
            }
            Stream stream = this.this$0.mNotifPipeline.getAllNotifs().stream();
            NotificationMediaManager$3$$ExternalSyntheticLambda0 notificationMediaManager$3$$ExternalSyntheticLambda0 = new NotificationMediaManager$3$$ExternalSyntheticLambda0();
            notificationMediaManager$3$$ExternalSyntheticLambda0.f$0 = str;
            VarHandle.storeStoreFence();
            Optional optionalFindAny = stream.filter(notificationMediaManager$3$$ExternalSyntheticLambda0).findAny();
            NotificationMediaManager$3$$ExternalSyntheticLambda1 notificationMediaManager$3$$ExternalSyntheticLambda1 = new NotificationMediaManager$3$$ExternalSyntheticLambda1();
            notificationMediaManager$3$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            optionalFindAny.ifPresent(notificationMediaManager$3$$ExternalSyntheticLambda1);
        }

        @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener
        public final void onMediaDataLoaded(String str, String str2, MediaData mediaData) {
        }
    }
}
