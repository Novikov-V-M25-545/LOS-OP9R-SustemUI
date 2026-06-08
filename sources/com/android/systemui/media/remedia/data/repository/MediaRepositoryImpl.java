package com.android.systemui.media.remedia.data.repository;

import android.content.Context;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.internal.logging.InstanceId;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.media.controls.data.model.MediaSortKeyModel;
import com.android.systemui.media.controls.shared.MediaProcessingHelperKt;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.remedia.data.model.MediaDataModel;
import com.android.systemui.media.remedia.data.model.UpdateArtInfoModel;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaRepositoryImpl extends MediaPipelineRepository {
    public final Map activeControllers;
    public final Context applicationContext;
    public final CoroutineScope applicationScope;
    public final CoroutineDispatcher backgroundDispatcher;
    public final ParcelableSnapshotMutableIntState currentCarouselIndex$delegate;
    public final SnapshotStateList currentMedia;
    public final Map mediaCallbacks;
    public final MutexImpl mediaMutex;
    public final Map positionPollers;
    public final ParcelableSnapshotMutableState shouldScrollToFirst$delegate;
    public TreeMap sortedMedia;
    public final SystemClock systemClock;

    /* JADX INFO: renamed from: com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$clearCurrentUserMedia$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ LinkedHashMap $userEntries;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LinkedHashMap linkedHashMap, Continuation continuation) {
            super(2, continuation);
            this.$userEntries = linkedHashMap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MediaRepositoryImpl.this.new AnonymousClass1(this.$userEntries, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MediaRepositoryImpl mediaRepositoryImpl;
            Mutex mutex;
            LinkedHashMap linkedHashMap;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MediaRepositoryImpl mediaRepositoryImpl2 = MediaRepositoryImpl.this;
                MutexImpl mutexImpl = mediaRepositoryImpl2.mediaMutex;
                LinkedHashMap linkedHashMap2 = this.$userEntries;
                this.L$0 = mutexImpl;
                this.L$1 = linkedHashMap2;
                this.L$2 = mediaRepositoryImpl2;
                this.I$0 = 0;
                this.label = 1;
                if (mutexImpl.lock(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                mediaRepositoryImpl = mediaRepositoryImpl2;
                mutex = mutexImpl;
                linkedHashMap = linkedHashMap2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaRepositoryImpl = (MediaRepositoryImpl) this.L$2;
                linkedHashMap = (LinkedHashMap) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    MediaRepositoryImpl.access$removeFromSortedMediaLocked(mediaRepositoryImpl, (MediaData) ((Map.Entry) it.next()).getValue());
                }
                mutex.unlock(null);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$getIconAndBackground$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07111 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C07111(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return MediaRepositoryImpl.this.getIconAndBackground(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$reorderMedia$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07121 extends SuspendLambda implements Function2 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        public C07121(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MediaRepositoryImpl.this.new C07121(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C07121) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MediaRepositoryImpl mediaRepositoryImpl;
            Mutex mutex;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MediaRepositoryImpl mediaRepositoryImpl2 = MediaRepositoryImpl.this;
                MutexImpl mutexImpl = mediaRepositoryImpl2.mediaMutex;
                this.L$0 = mutexImpl;
                this.L$1 = mediaRepositoryImpl2;
                this.I$0 = 0;
                this.label = 1;
                if (mutexImpl.lock(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                mediaRepositoryImpl = mediaRepositoryImpl2;
                mutex = mutexImpl;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaRepositoryImpl = (MediaRepositoryImpl) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                mediaRepositoryImpl.currentMedia.clear();
                mediaRepositoryImpl.currentMedia.addAll(CollectionsKt.toList(mediaRepositoryImpl.sortedMedia.values()));
                mutex.unlock(null);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$updatePollingState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07131 extends SuspendLambda implements Function2 {
        final /* synthetic */ InstanceId $instanceId;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07131(InstanceId instanceId, Continuation continuation) {
            super(2, continuation);
            this.$instanceId = instanceId;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C07131 c07131 = MediaRepositoryImpl.this.new C07131(this.$instanceId, continuation);
            c07131.L$0 = obj;
            return c07131;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C07131) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            ResultKt.throwOnFailure(obj);
            while (CoroutineScopeKt.isActive(coroutineScope)) {
                MediaController mediaController = (MediaController) MediaRepositoryImpl.this.activeControllers.get(this.$instanceId);
                PlaybackState playbackState = mediaController != null ? mediaController.getPlaybackState() : null;
                MediaRepositoryImpl mediaRepositoryImpl = MediaRepositoryImpl.this;
                BuildersKt.launch$default(mediaRepositoryImpl.applicationScope, null, null, new MediaRepositoryImpl$checkPlaybackPosition$1(mediaRepositoryImpl, this.$instanceId, playbackState, null), 3);
                this.L$0 = coroutineScope;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 1;
                if (DelayKt.delay(500L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            MediaRepositoryImpl.this.positionPollers.remove(this.$instanceId);
            return Unit.INSTANCE;
        }
    }

    public MediaRepositoryImpl(Context context, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, SystemClock systemClock, SecureSettings secureSettings) {
        super.applicationContext = context;
        super.backgroundDispatcher = coroutineDispatcher;
        this.secureSettings = secureSettings;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(new LinkedHashMap());
        this.mutableUserEntries = stateFlowImplMutableStateFlow;
        this.currentUserEntries = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(new LinkedHashMap());
        this.mutableAllEntries = stateFlowImplMutableStateFlow2;
        this.allMediaEntries = new ReadonlyStateFlow(stateFlowImplMutableStateFlow2);
        StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(Boolean.TRUE);
        this.mutableAllowMediaPlayerOnLockscreen = stateFlowImplMutableStateFlow3;
        this.allowMediaPlayerOnLockscreen = new ReadonlyStateFlow(stateFlowImplMutableStateFlow3);
        MediaPipelineRepository$special$$inlined$compareByDescending$1 mediaPipelineRepository$special$$inlined$compareByDescending$1 = new MediaPipelineRepository$special$$inlined$compareByDescending$1();
        MediaPipelineRepository$special$$inlined$thenByDescending$1 mediaPipelineRepository$special$$inlined$thenByDescending$1 = new MediaPipelineRepository$special$$inlined$thenByDescending$1(0);
        mediaPipelineRepository$special$$inlined$thenByDescending$1.$this_thenByDescending = mediaPipelineRepository$special$$inlined$compareByDescending$1;
        VarHandle.storeStoreFence();
        MediaPipelineRepository$special$$inlined$thenByDescending$1 mediaPipelineRepository$special$$inlined$thenByDescending$12 = new MediaPipelineRepository$special$$inlined$thenByDescending$1(1);
        mediaPipelineRepository$special$$inlined$thenByDescending$12.$this_thenByDescending = mediaPipelineRepository$special$$inlined$thenByDescending$1;
        VarHandle.storeStoreFence();
        MediaPipelineRepository$special$$inlined$thenByDescending$1 mediaPipelineRepository$special$$inlined$thenByDescending$13 = new MediaPipelineRepository$special$$inlined$thenByDescending$1(2);
        mediaPipelineRepository$special$$inlined$thenByDescending$13.$this_thenByDescending = mediaPipelineRepository$special$$inlined$thenByDescending$12;
        VarHandle.storeStoreFence();
        MediaPipelineRepository$special$$inlined$thenByDescending$1 mediaPipelineRepository$special$$inlined$thenByDescending$14 = new MediaPipelineRepository$special$$inlined$thenByDescending$1(3);
        mediaPipelineRepository$special$$inlined$thenByDescending$14.$this_thenByDescending = mediaPipelineRepository$special$$inlined$thenByDescending$13;
        VarHandle.storeStoreFence();
        MediaPipelineRepository$special$$inlined$thenByDescending$1 mediaPipelineRepository$special$$inlined$thenByDescending$15 = new MediaPipelineRepository$special$$inlined$thenByDescending$1(4);
        mediaPipelineRepository$special$$inlined$thenByDescending$15.$this_thenByDescending = mediaPipelineRepository$special$$inlined$thenByDescending$14;
        VarHandle.storeStoreFence();
        MediaPipelineRepository$special$$inlined$thenByDescending$1 mediaPipelineRepository$special$$inlined$thenByDescending$16 = new MediaPipelineRepository$special$$inlined$thenByDescending$1(5);
        mediaPipelineRepository$special$$inlined$thenByDescending$16.$this_thenByDescending = mediaPipelineRepository$special$$inlined$thenByDescending$15;
        VarHandle.storeStoreFence();
        MediaPipelineRepository$special$$inlined$thenByDescending$1 mediaPipelineRepository$special$$inlined$thenByDescending$17 = new MediaPipelineRepository$special$$inlined$thenByDescending$1(6);
        mediaPipelineRepository$special$$inlined$thenByDescending$17.$this_thenByDescending = mediaPipelineRepository$special$$inlined$thenByDescending$16;
        VarHandle.storeStoreFence();
        this.comparator = mediaPipelineRepository$special$$inlined$thenByDescending$17;
        BuildersKt.launch$default(coroutineScope, null, null, new MediaPipelineRepository$listenForLockscreenSettingChanges$1(this, null), 3);
        this.applicationContext = context;
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.systemClock = systemClock;
        this.currentMedia = new SnapshotStateList();
        this.currentCarouselIndex$delegate = new ParcelableSnapshotMutableIntState(0);
        this.shouldScrollToFirst$delegate = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE);
        this.sortedMedia = new TreeMap(mediaPipelineRepository$special$$inlined$thenByDescending$17);
        this.activeControllers = new LinkedHashMap();
        this.mediaCallbacks = new LinkedHashMap();
        this.positionPollers = new LinkedHashMap();
        this.mediaMutex = MutexKt.Mutex(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$addToSortedMediaLocked(final com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl r19, com.android.systemui.media.controls.shared.model.MediaData r20, com.android.systemui.media.remedia.data.model.UpdateArtInfoModel r21, kotlin.coroutines.jvm.internal.ContinuationImpl r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 630
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl.access$addToSortedMediaLocked(com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl, com.android.systemui.media.controls.shared.model.MediaData, com.android.systemui.media.remedia.data.model.UpdateArtInfoModel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x008d, code lost:
    
        if (r11 == r2) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$getScheme(com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl r8, android.graphics.drawable.Icon r9, java.lang.String r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl.access$getScheme(com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl, android.graphics.drawable.Icon, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void access$removeFromSortedMediaLocked(MediaRepositoryImpl mediaRepositoryImpl, MediaData mediaData) {
        SnapshotStateList snapshotStateList = mediaRepositoryImpl.currentMedia;
        MediaRepositoryImpl$removeFromSortedMediaLocked$1 mediaRepositoryImpl$removeFromSortedMediaLocked$1 = new MediaRepositoryImpl$removeFromSortedMediaLocked$1();
        mediaRepositoryImpl$removeFromSortedMediaLocked$1.$data = mediaData;
        VarHandle.storeStoreFence();
        snapshotStateList.removeIf(mediaRepositoryImpl$removeFromSortedMediaLocked$1);
        TreeMap treeMap = new TreeMap(mediaRepositoryImpl.comparator);
        TreeMap treeMap2 = mediaRepositoryImpl.sortedMedia;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : treeMap2.entrySet()) {
            if (!Intrinsics.areEqual(((MediaDataModel) entry.getValue()).instanceId, mediaData.instanceId)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        treeMap.putAll(linkedHashMap);
        mediaRepositoryImpl.sortedMedia = treeMap;
        mediaRepositoryImpl.clearControllerState(mediaData.instanceId);
    }

    public static final void access$updateMediaModelInStateLocked(MediaRepositoryImpl mediaRepositoryImpl, MediaDataModel mediaDataModel, Function1 function1) {
        Object next;
        MediaDataModel mediaDataModel2 = (MediaDataModel) function1.invoke(mediaDataModel);
        if (mediaDataModel.equals(mediaDataModel2)) {
            return;
        }
        Iterator it = mediaRepositoryImpl.sortedMedia.keySet().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((MediaSortKeyModel) next).instanceId, mediaDataModel2.instanceId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        MediaSortKeyModel mediaSortKeyModel = (MediaSortKeyModel) next;
        if (mediaSortKeyModel != null) {
            TreeMap treeMap = new TreeMap(mediaRepositoryImpl.comparator);
            TreeMap treeMap2 = mediaRepositoryImpl.sortedMedia;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : treeMap2.entrySet()) {
                if (!Intrinsics.areEqual(((MediaDataModel) entry.getValue()).instanceId, mediaDataModel2.instanceId)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            treeMap.putAll(linkedHashMap);
            treeMap.put(mediaSortKeyModel, mediaDataModel2);
            mediaRepositoryImpl.sortedMedia = treeMap;
        }
        SnapshotStateList snapshotStateList = mediaRepositoryImpl.currentMedia;
        snapshotStateList.set(snapshotStateList.indexOf(mediaDataModel), mediaDataModel2);
    }

    @Override // com.android.systemui.media.remedia.data.repository.MediaPipelineRepository
    public final UpdateArtInfoModel addCurrentUserMediaEntry(MediaData mediaData) {
        UpdateArtInfoModel updateArtInfoModel;
        StateFlowImpl stateFlowImpl = this.mutableUserEntries;
        LinkedHashMap linkedHashMap = new LinkedHashMap((Map) stateFlowImpl.getValue());
        MediaData mediaData2 = (MediaData) ((Map) stateFlowImpl.getValue()).get(mediaData.instanceId);
        linkedHashMap.put(mediaData.instanceId, mediaData);
        stateFlowImpl.updateState(null, linkedHashMap);
        if (mediaData2 != null) {
            boolean z = !MediaProcessingHelperKt.areIconsEqual(super.applicationContext, mediaData.artwork, mediaData2.artwork);
            boolean z2 = !MediaProcessingHelperKt.areIconsEqual(super.applicationContext, mediaData.appIcon, mediaData2.appIcon);
            updateArtInfoModel = new UpdateArtInfoModel();
            updateArtInfoModel.isBackgroundUpdated = z;
            updateArtInfoModel.isAppIconUpdated = z2;
            VarHandle.storeStoreFence();
        } else {
            updateArtInfoModel = null;
        }
        BuildersKt.launch$default(this.applicationScope, null, null, new MediaRepositoryImpl$addCurrentUserMediaEntry$1$1(this, mediaData, updateArtInfoModel, null), 3);
        return updateArtInfoModel;
    }

    public final void clearControllerState(InstanceId instanceId) {
        MediaController mediaController;
        Job job = (Job) this.positionPollers.get(instanceId);
        if (job != null) {
            job.cancel(null);
        }
        this.positionPollers.remove(instanceId);
        MediaController.Callback callback = (MediaController.Callback) this.mediaCallbacks.get(instanceId);
        if (callback != null && (mediaController = (MediaController) this.activeControllers.get(instanceId)) != null) {
            mediaController.unregisterCallback(callback);
        }
        this.activeControllers.remove(instanceId);
        this.mediaCallbacks.remove(instanceId);
    }

    @Override // com.android.systemui.media.remedia.data.repository.MediaPipelineRepository
    public final void clearCurrentUserMedia() {
        StateFlowImpl stateFlowImpl = this.mutableUserEntries;
        LinkedHashMap linkedHashMap = new LinkedHashMap((Map) stateFlowImpl.getValue());
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, linkedHashMap2);
        BuildersKt.launch$default(this.applicationScope, null, null, new AnonymousClass1(linkedHashMap, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getIconAndBackground(com.android.systemui.media.controls.shared.model.MediaData r7, com.android.systemui.media.remedia.data.model.MediaDataModel r8, com.android.systemui.media.remedia.data.model.UpdateArtInfoModel r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r10 instanceof com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl.C07111
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$getIconAndBackground$1 r0 = (com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl.C07111) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$getIconAndBackground$1 r0 = new com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$getIconAndBackground$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 12
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L43
            if (r2 != r5) goto L3b
            java.lang.Object r7 = r0.L$3
            com.android.systemui.media.controls.shared.model.MediaData r7 = (com.android.systemui.media.controls.shared.model.MediaData) r7
            java.lang.Object r8 = r0.L$2
            r9 = r8
            com.android.systemui.media.remedia.data.model.UpdateArtInfoModel r9 = (com.android.systemui.media.remedia.data.model.UpdateArtInfoModel) r9
            java.lang.Object r8 = r0.L$1
            com.android.systemui.media.remedia.data.model.MediaDataModel r8 = (com.android.systemui.media.remedia.data.model.MediaDataModel) r8
            java.lang.Object r0 = r0.L$0
            com.android.systemui.media.controls.shared.model.MediaData r0 = (com.android.systemui.media.controls.shared.model.MediaData) r0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L88
        L3b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L43:
            kotlin.ResultKt.throwOnFailure(r10)
            if (r8 == 0) goto L51
            if (r9 == 0) goto L51
            boolean r10 = r9.isAppIconUpdated
            if (r10 != 0) goto L51
            com.android.systemui.common.shared.model.Icon r10 = r8.appIcon
            goto L8a
        L51:
            android.graphics.drawable.Icon r10 = r7.appIcon
            if (r10 == 0) goto L6b
            android.content.Context r2 = r6.applicationContext
            android.graphics.drawable.Drawable r10 = r10.loadDrawable(r2)
            if (r10 == 0) goto L6b
            com.android.systemui.common.shared.model.Icon$Loaded r0 = new com.android.systemui.common.shared.model.Icon$Loaded
            com.android.systemui.common.shared.model.ContentDescription$Loaded r1 = new com.android.systemui.common.shared.model.ContentDescription$Loaded
            java.lang.String r2 = r7.app
            r1.<init>(r2)
            r0.<init>(r10, r1, r4, r3)
            r10 = r0
            goto L8a
        L6b:
            java.lang.String r10 = r7.packageName
            r0.L$0 = r4
            r0.L$1 = r8
            r0.L$2 = r9
            r0.L$3 = r7
            r2 = 0
            r0.I$0 = r2
            r0.label = r5
            com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$getAltIcon$2 r2 = new com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$getAltIcon$2
            r2.<init>(r6, r10, r4)
            kotlinx.coroutines.CoroutineDispatcher r10 = r6.backgroundDispatcher
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r10, r2, r0)
            if (r10 != r1) goto L88
            return r1
        L88:
            com.android.systemui.common.shared.model.Icon r10 = (com.android.systemui.common.shared.model.Icon) r10
        L8a:
            if (r8 == 0) goto L95
            if (r9 == 0) goto L95
            boolean r9 = r9.isBackgroundUpdated
            if (r9 != 0) goto L95
            com.android.systemui.common.shared.model.Icon r6 = r8.background
            goto La8
        L95:
            android.graphics.drawable.Icon r7 = r7.artwork
            if (r7 == 0) goto La7
            android.content.Context r6 = r6.applicationContext
            android.graphics.drawable.Drawable r6 = r7.loadDrawable(r6)
            if (r6 == 0) goto La7
            com.android.systemui.common.shared.model.Icon$Loaded r7 = new com.android.systemui.common.shared.model.Icon$Loaded
            r7.<init>(r6, r4, r4, r3)
            r4 = r7
        La7:
            r6 = r4
        La8:
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r10, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl.getIconAndBackground(com.android.systemui.media.controls.shared.model.MediaData, com.android.systemui.media.remedia.data.model.MediaDataModel, com.android.systemui.media.remedia.data.model.UpdateArtInfoModel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.media.remedia.data.repository.MediaPipelineRepository
    public final MediaData removeCurrentUserMediaEntry(InstanceId instanceId) {
        StateFlowImpl stateFlowImpl = this.mutableUserEntries;
        LinkedHashMap linkedHashMap = new LinkedHashMap((Map) stateFlowImpl.getValue());
        MediaData mediaData = (MediaData) linkedHashMap.remove(instanceId);
        stateFlowImpl.updateState(null, linkedHashMap);
        if (mediaData == null) {
            return null;
        }
        BuildersKt.launch$default(this.applicationScope, null, null, new MediaRepositoryImpl$removeCurrentUserMediaEntry$1$1(this, mediaData, null), 3);
        return mediaData;
    }

    public final void reorderMedia() {
        BuildersKt.launch$default(this.applicationScope, null, null, new C07121(null), 3);
        this.currentCarouselIndex$delegate.setIntValue(0);
    }

    public final void seek(InstanceId instanceId, long j) {
        MediaController mediaController = (MediaController) this.activeControllers.get(instanceId);
        if (mediaController != null) {
            mediaController.getTransportControls().seekTo(j);
            BuildersKt.launch$default(this.applicationScope, null, null, new MediaRepositoryImpl$seek$1$1(this, instanceId, j, null), 3);
        }
    }

    public final void updatePollingState(InstanceId instanceId, PlaybackState playbackState, boolean z) {
        MediaController mediaController = (MediaController) this.activeControllers.get(instanceId);
        if (mediaController == null) {
            return;
        }
        boolean zIsPlayingState = NotificationMediaManager.isPlayingState(playbackState.getState());
        CoroutineScope coroutineScope = this.applicationScope;
        if (!zIsPlayingState) {
            if (z) {
                Job job = (Job) this.positionPollers.get(instanceId);
                if (job != null) {
                    job.cancel(null);
                }
                this.positionPollers.remove(instanceId);
                BuildersKt.launch$default(coroutineScope, null, null, new MediaRepositoryImpl$checkPlaybackPosition$1(this, instanceId, mediaController.getPlaybackState(), null), 3);
                return;
            }
            return;
        }
        Job job2 = (Job) this.positionPollers.get(instanceId);
        if (job2 == null || !job2.isActive()) {
            Job job3 = (Job) this.positionPollers.get(instanceId);
            if (job3 != null) {
                job3.cancel(null);
            }
            this.positionPollers.put(instanceId, BuildersKt.launch$default(coroutineScope, this.backgroundDispatcher, null, new C07131(instanceId, null), 2));
        }
    }

    @Override // com.android.systemui.media.remedia.data.repository.MediaPipelineRepository
    public final boolean removeCurrentUserMediaEntry(InstanceId instanceId, MediaData mediaData) {
        boolean z;
        StateFlowImpl stateFlowImpl = this.mutableUserEntries;
        LinkedHashMap linkedHashMap = new LinkedHashMap((Map) stateFlowImpl.getValue());
        if (linkedHashMap.remove(instanceId, mediaData)) {
            stateFlowImpl.updateState(null, linkedHashMap);
            z = true;
        } else {
            z = false;
        }
        if (z) {
            BuildersKt.launch$default(this.applicationScope, null, null, new MediaRepositoryImpl$removeCurrentUserMediaEntry$2$1(this, mediaData, null), 3);
        }
        return z;
    }
}
