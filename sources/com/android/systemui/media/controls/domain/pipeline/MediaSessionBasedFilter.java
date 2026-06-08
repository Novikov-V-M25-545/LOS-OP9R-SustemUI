package com.android.systemui.media.controls.domain.pipeline;

import android.content.ComponentName;
import android.content.Context;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.MediaSessionManager;
import android.util.Log;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.statusbar.phone.NotificationListenerWithPlugins;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaSessionBasedFilter implements MediaDataManager.Listener {
    public Executor backgroundExecutor;
    public Executor foregroundExecutor;
    public Map keyedTokens;
    public Set listeners;
    public LinkedHashMap packageControllers;
    public MediaSessionBasedFilter$sessionListener$1 sessionListener;
    public MediaSessionManager sessionManager;
    public Set tokensWithNotifications;

    /* JADX INFO: renamed from: com.android.systemui.media.controls.domain.pipeline.MediaSessionBasedFilter$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $context;
        public /* synthetic */ MediaSessionBasedFilter this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ComponentName componentName = new ComponentName(this.$context, (Class<?>) NotificationListenerWithPlugins.class);
            MediaSessionBasedFilter mediaSessionBasedFilter = this.this$0;
            mediaSessionBasedFilter.sessionManager.addOnActiveSessionsChangedListener(mediaSessionBasedFilter.sessionListener, componentName);
            MediaSessionBasedFilter mediaSessionBasedFilter2 = this.this$0;
            MediaSessionBasedFilter.access$handleControllersChanged(mediaSessionBasedFilter2, mediaSessionBasedFilter2.sessionManager.getActiveSessions(componentName));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TokenId {
        public int id;

        public TokenId(MediaSession.Token token) {
            this.id = token.hashCode();
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TokenId) && this.id == ((TokenId) obj).id;
        }

        public final int hashCode() {
            return Integer.hashCode(this.id);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.id, "TokenId(id=", ")");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.media.controls.domain.pipeline.MediaSessionBasedFilter$onMediaDataLoaded$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RunnableC07081 implements Runnable {
        public /* synthetic */ MediaData $data;
        public /* synthetic */ String $key;
        public /* synthetic */ String $oldKey;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ MediaSessionBasedFilter this$0;

        public /* synthetic */ RunnableC07081(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList;
            Set set;
            switch (this.$r8$classId) {
                case 0:
                    MediaSession.Token token = this.$data.token;
                    if (token != null) {
                        Set set2 = this.this$0.tokensWithNotifications;
                        int iHashCode = token.hashCode();
                        TokenId tokenId = new TokenId();
                        tokenId.id = iHashCode;
                        VarHandle.storeStoreFence();
                        set2.add(tokenId);
                    }
                    String str = this.$oldKey;
                    int i = 1;
                    boolean z = (str == null || Intrinsics.areEqual(this.$key, str)) ? false : true;
                    if (z && (set = (Set) this.this$0.keyedTokens.remove(this.$oldKey)) != null) {
                    }
                    if (this.$data.token != null) {
                        Set set3 = (Set) this.this$0.keyedTokens.get(this.$key);
                        if (set3 != null) {
                            set3.add(new TokenId(this.$data.token));
                        }
                    }
                    List list = (List) this.this$0.packageControllers.get(this.$data.packageName);
                    MediaController mediaController = null;
                    if (list != null) {
                        arrayList = new ArrayList();
                        for (Object obj : list) {
                            MediaController.PlaybackInfo playbackInfo = ((MediaController) obj).getPlaybackInfo();
                            if (playbackInfo != null && playbackInfo.getPlaybackType() == 2) {
                                arrayList.add(obj);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    if (arrayList != null && arrayList.size() == 1) {
                        mediaController = (MediaController) CollectionsKt.firstOrNull((List) arrayList);
                    }
                    if (z || mediaController == null || Intrinsics.areEqual(mediaController.getSessionToken(), this.$data.token) || !this.this$0.tokensWithNotifications.contains(new TokenId(mediaController.getSessionToken()))) {
                        MediaSessionBasedFilter mediaSessionBasedFilter = this.this$0;
                        String str2 = this.$key;
                        String str3 = this.$oldKey;
                        MediaData mediaData = this.$data;
                        Executor executor = mediaSessionBasedFilter.foregroundExecutor;
                        RunnableC07081 runnableC07081 = new RunnableC07081(i);
                        runnableC07081.this$0 = mediaSessionBasedFilter;
                        runnableC07081.$oldKey = str2;
                        runnableC07081.$key = str3;
                        runnableC07081.$data = mediaData;
                        VarHandle.storeStoreFence();
                        executor.execute(runnableC07081);
                    } else {
                        Log.d("MediaSessionBasedFilter", "filtering key=" + this.$key + " local=" + this.$data.token + " remote=" + mediaController.getSessionToken());
                        Object obj2 = this.this$0.keyedTokens.get(this.$key);
                        obj2.getClass();
                        if (!((Set) obj2).contains(new TokenId(mediaController.getSessionToken()))) {
                            MediaSessionBasedFilter mediaSessionBasedFilter2 = this.this$0;
                            String str4 = this.$key;
                            Executor executor2 = mediaSessionBasedFilter2.foregroundExecutor;
                            RunnableC07091 runnableC07091 = new RunnableC07091(i);
                            runnableC07091.this$0 = mediaSessionBasedFilter2;
                            runnableC07091.$key = str4;
                            runnableC07091.$userInitiated = false;
                            VarHandle.storeStoreFence();
                            executor2.execute(runnableC07091);
                        }
                    }
                    break;
                default:
                    Set set4 = CollectionsKt.toSet(this.this$0.listeners);
                    String str5 = this.$oldKey;
                    String str6 = this.$key;
                    MediaData mediaData2 = this.$data;
                    Iterator it = set4.iterator();
                    while (it.hasNext()) {
                        ((MediaDataManager.Listener) it.next()).onMediaDataLoaded(str5, str6, mediaData2);
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.media.controls.domain.pipeline.MediaSessionBasedFilter$onMediaDataRemoved$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RunnableC07091 implements Runnable {
        public /* synthetic */ String $key;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ boolean $userInitiated;
        public /* synthetic */ MediaSessionBasedFilter this$0;

        public /* synthetic */ RunnableC07091(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.keyedTokens.remove(this.$key);
                    MediaSessionBasedFilter mediaSessionBasedFilter = this.this$0;
                    String str = this.$key;
                    boolean z = this.$userInitiated;
                    Executor executor = mediaSessionBasedFilter.foregroundExecutor;
                    RunnableC07091 runnableC07091 = new RunnableC07091(1);
                    runnableC07091.this$0 = mediaSessionBasedFilter;
                    runnableC07091.$key = str;
                    runnableC07091.$userInitiated = z;
                    VarHandle.storeStoreFence();
                    executor.execute(runnableC07091);
                    break;
                default:
                    Set set = CollectionsKt.toSet(this.this$0.listeners);
                    String str2 = this.$key;
                    boolean z2 = this.$userInitiated;
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        ((MediaDataManager.Listener) it.next()).onMediaDataRemoved(str2, z2);
                    }
                    break;
            }
        }
    }

    public static final void access$handleControllersChanged(MediaSessionBasedFilter mediaSessionBasedFilter, List list) {
        mediaSessionBasedFilter.packageControllers.clear();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MediaController mediaController = (MediaController) it.next();
                List list2 = (List) mediaSessionBasedFilter.packageControllers.get(mediaController.getPackageName());
                if (list2 != null) {
                    list2.add(mediaController);
                } else {
                    mediaSessionBasedFilter.packageControllers.put(mediaController.getPackageName(), CollectionsKt__CollectionsKt.mutableListOf(mediaController));
                }
            }
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(new TokenId(((MediaController) it2.next()).getSessionToken()));
            }
            mediaSessionBasedFilter.tokensWithNotifications.retainAll(arrayList);
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener
    public final void onMediaDataLoaded(String str, String str2, MediaData mediaData) {
        Executor executor = this.backgroundExecutor;
        RunnableC07081 runnableC07081 = new RunnableC07081(0);
        runnableC07081.$data = mediaData;
        runnableC07081.$oldKey = str2;
        runnableC07081.$key = str;
        runnableC07081.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(runnableC07081);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener
    public final void onMediaDataRemoved(String str, boolean z) {
        Executor executor = this.backgroundExecutor;
        RunnableC07091 runnableC07091 = new RunnableC07091(0);
        runnableC07091.this$0 = this;
        runnableC07091.$key = str;
        runnableC07091.$userInitiated = z;
        VarHandle.storeStoreFence();
        executor.execute(runnableC07091);
    }
}
