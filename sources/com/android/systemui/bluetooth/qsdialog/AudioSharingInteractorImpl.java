package com.android.systemui.bluetooth.qsdialog;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel$special$$inlined$map$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioSharingInteractorImpl implements AudioSharingInteractor {
    public final AudioSharingRepository audioSharingRepository;
    public final BufferedChannel audioSharingStartedEvents = ChannelKt.Channel$default(-2, 6, null);
    public final Flow audioSourceStateUpdate;
    public final CoroutineDispatcher backgroundDispatcher;
    public final Flow isAudioSharingOn;
    public final LocalBluetoothManager localBluetoothManager;
    public final BluetoothTileDialogLogger logger;

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int I$0;
        Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingInteractorImpl.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x00c2, code lost:
        
            if (r10.collect(r4, r9) == r0) goto L24;
         */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r9.label
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L29
                if (r1 == r5) goto L25
                if (r1 == r4) goto L21
                if (r1 != r3) goto L19
                java.lang.Object r9 = r9.L$0
                com.android.settingslib.bluetooth.LocalBluetoothLeBroadcast r9 = (com.android.settingslib.bluetooth.LocalBluetoothLeBroadcast) r9
                kotlin.ResultKt.throwOnFailure(r10)
                goto Lc5
            L19:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L21:
                kotlin.ResultKt.throwOnFailure(r10)
                goto L5d
            L25:
                kotlin.ResultKt.throwOnFailure(r10)
                goto L3a
            L29:
                kotlin.ResultKt.throwOnFailure(r10)
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r10 = com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.this
                r9.label = r5
                com.android.systemui.bluetooth.qsdialog.AudioSharingRepository r10 = r10.audioSharingRepository
                java.lang.Object r10 = r10.audioSharingAvailable(r9)
                if (r10 != r0) goto L3a
                goto Lc4
            L3a:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                if (r10 == 0) goto Lc5
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r10 = com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.this
                com.android.systemui.bluetooth.qsdialog.AudioSharingRepository r10 = r10.audioSharingRepository
                kotlinx.coroutines.flow.StateFlow r10 = r10.isAudioSharingProfilesReady()
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$invokeSuspend$$inlined$filter$1 r1 = new com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$invokeSuspend$$inlined$filter$1
                r1.<init>(r2)
                r1.$this_unsafeTransform$inlined = r10
                java.lang.invoke.VarHandle.storeStoreFence()
                r9.label = r4
                java.lang.Object r10 = kotlinx.coroutines.flow.FlowKt.first(r9, r1)
                if (r10 != r0) goto L5d
                goto Lc4
            L5d:
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r10 = com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.this
                com.android.systemui.bluetooth.qsdialog.AudioSharingRepository r10 = r10.audioSharingRepository
                com.android.settingslib.bluetooth.LocalBluetoothLeBroadcast r10 = r10.getLeAudioBroadcastProfile()
                if (r10 == 0) goto Lc5
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r1 = com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.this
                kotlinx.coroutines.channels.BufferedChannel r6 = r1.audioSharingStartedEvents
                kotlinx.coroutines.flow.ChannelAsFlow r6 = kotlinx.coroutines.flow.FlowKt.receiveAsFlow(r6)
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$invokeSuspend$$inlined$filter$1 r7 = new com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$invokeSuspend$$inlined$filter$1
                r7.<init>(r5)
                r7.$this_unsafeTransform$inlined = r6
                java.lang.invoke.VarHandle.storeStoreFence()
                kotlinx.coroutines.flow.Flow r6 = com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastCallbackExtKt.getOnBroadcastStartedOrStopped(r10)
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$invokeSuspend$lambda$5$$inlined$filterNot$1 r8 = new com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$invokeSuspend$lambda$5$$inlined$filterNot$1
                r8.<init>(r2)
                r8.$this_unsafeTransform$inlined = r6
                r8.$profile$inlined = r10
                java.lang.invoke.VarHandle.storeStoreFence()
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$invokeSuspend$$inlined$filter$1 r6 = new com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$invokeSuspend$$inlined$filter$1
                r6.<init>(r4)
                r6.$this_unsafeTransform$inlined = r8
                java.lang.invoke.VarHandle.storeStoreFence()
                kotlinx.coroutines.flow.Flow[] r4 = new kotlinx.coroutines.flow.Flow[]{r7, r6}
                kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge r4 = kotlinx.coroutines.flow.FlowKt.merge(r4)
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$invokeSuspend$lambda$5$$inlined$filterNot$1 r6 = new com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$invokeSuspend$lambda$5$$inlined$filterNot$1
                r6.<init>(r5)
                r6.$this_unsafeTransform$inlined = r4
                r6.$profile$inlined = r10
                java.lang.invoke.VarHandle.storeStoreFence()
                kotlinx.coroutines.CoroutineDispatcher r10 = r1.backgroundDispatcher
                kotlinx.coroutines.flow.Flow r10 = kotlinx.coroutines.flow.FlowKt.flowOn(r6, r10)
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$2$5 r4 = new com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$2$5
                r4.<init>()
                r4.this$0 = r1
                java.lang.invoke.VarHandle.storeStoreFence()
                r1 = 0
                r9.L$0 = r1
                r9.I$0 = r2
                r9.label = r3
                java.lang.Object r9 = r10.collect(r4, r9)
                if (r9 != r0) goto Lc5
            Lc4:
                return r0
            Lc5:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$isAudioSharingOn$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = AudioSharingInteractorImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
        
            if (r0.emit(r7, r6) == r1) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = r6.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r6.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L25
                if (r2 == r4) goto L1d
                if (r2 != r3) goto L15
                kotlin.ResultKt.throwOnFailure(r7)
                goto L46
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1d:
                java.lang.Object r0 = r6.L$1
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                kotlin.ResultKt.throwOnFailure(r7)
                goto L39
            L25:
                kotlin.ResultKt.throwOnFailure(r7)
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r7 = com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.this
                r6.L$0 = r5
                r6.L$1 = r0
                r6.label = r4
                com.android.systemui.bluetooth.qsdialog.AudioSharingRepository r7 = r7.audioSharingRepository
                java.lang.Object r7 = r7.audioSharingAvailable(r6)
                if (r7 != r1) goto L39
                goto L45
            L39:
                r6.L$0 = r5
                r6.L$1 = r5
                r6.label = r3
                java.lang.Object r6 = r0.emit(r7, r6)
                if (r6 != r1) goto L46
            L45:
                return r1
            L46:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$isAvailableAudioSharingMediaBluetoothDevice$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05932 extends SuspendLambda implements Function2 {
        final /* synthetic */ CachedBluetoothDevice $cachedBluetoothDevice;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05932(CachedBluetoothDevice cachedBluetoothDevice, Continuation continuation) {
            super(2, continuation);
            this.$cachedBluetoothDevice = cachedBluetoothDevice;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingInteractorImpl.this.new C05932(this.$cachedBluetoothDevice, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05932) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AudioSharingInteractorImpl audioSharingInteractorImpl = AudioSharingInteractorImpl.this;
                this.label = 1;
                obj = audioSharingInteractorImpl.audioSharingRepository.audioSharingAvailable(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boolean.valueOf(((Boolean) obj).booleanValue() ? BluetoothUtils.isAvailableAudioSharingMediaBluetoothDevice(this.$cachedBluetoothDevice, AudioSharingInteractorImpl.this.localBluetoothManager) : false);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$qsDialogImprovementAvailable$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05942 extends SuspendLambda implements Function2 {
        int label;

        public C05942(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingInteractorImpl.this.new C05942(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((C05942) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return Boolean.TRUE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$startAudioSharing$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05951 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C05951(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return AudioSharingInteractorImpl.startAudioSharing$suspendImpl(AudioSharingInteractorImpl.this, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$stopAudioSharing$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05961 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C05961(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return AudioSharingInteractorImpl.stopAudioSharing$suspendImpl(AudioSharingInteractorImpl.this, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$switchActive$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05971 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05971(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return AudioSharingInteractorImpl.switchActive$suspendImpl(AudioSharingInteractorImpl.this, null, this);
        }
    }

    public AudioSharingInteractorImpl(Context context, LocalBluetoothManager localBluetoothManager, AudioSharingRepository audioSharingRepository, BluetoothTileDialogLogger bluetoothTileDialogLogger, CoroutineDispatcher coroutineDispatcher) {
        this.localBluetoothManager = localBluetoothManager;
        this.audioSharingRepository = audioSharingRepository;
        this.logger = bluetoothTileDialogLogger;
        this.backgroundDispatcher = coroutineDispatcher;
        Flow flowFlowOn = FlowKt.flowOn(FlowKt.transformLatest(FlowKt.flow(new AnonymousClass1(null)), new AudioSharingInteractorImpl$special$$inlined$flatMapLatest$1(this, null)), coroutineDispatcher);
        this.isAudioSharingOn = flowFlowOn;
        this.audioSourceStateUpdate = FlowKt.flowOn(FlowKt.transformLatest(FlowKt.onEach(flowFlowOn, new AudioSharingInteractorImpl$audioSourceStateUpdate$1(this, null)), new AudioSharingInteractorImpl$special$$inlined$flatMapLatest$2(this, null)), coroutineDispatcher);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object startAudioSharing$suspendImpl(com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            boolean r0 = r7 instanceof com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.C05951
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$startAudioSharing$1 r0 = (com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.C05951) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$startAudioSharing$1 r0 = new com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$startAudioSharing$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            if (r2 == 0) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r6 = r0.L$0
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r6 = (com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl) r6
            kotlin.ResultKt.throwOnFailure(r7)
            return r5
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            java.lang.Object r6 = r0.L$0
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r6 = (com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L50
        L40:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.L$0 = r6
            r0.label = r4
            com.android.systemui.bluetooth.qsdialog.AudioSharingRepository r7 = r6.audioSharingRepository
            java.lang.Object r7 = r7.audioSharingAvailable(r0)
            if (r7 != r1) goto L50
            goto L6b
        L50:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L59
            goto L6c
        L59:
            kotlinx.coroutines.channels.BufferedChannel r7 = r6.audioSharingStartedEvents
            r7.mo2676trySendJP2dKIU(r5)
            com.android.systemui.bluetooth.qsdialog.AudioSharingRepository r6 = r6.audioSharingRepository
            r7 = 0
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r6 = r6.startAudioSharing(r0)
            if (r6 != r1) goto L6c
        L6b:
            return r1
        L6c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.startAudioSharing$suspendImpl(com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object stopAudioSharing$suspendImpl(com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            boolean r0 = r7 instanceof com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.C05961
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$stopAudioSharing$1 r0 = (com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.C05961) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$stopAudioSharing$1 r0 = new com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$stopAudioSharing$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L40
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r6 = r0.L$0
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r6 = (com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl) r6
            kotlin.ResultKt.throwOnFailure(r7)
            return r3
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            java.lang.Object r6 = r0.L$0
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r6 = (com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L50
        L40:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.L$0 = r6
            r0.label = r5
            com.android.systemui.bluetooth.qsdialog.AudioSharingRepository r7 = r6.audioSharingRepository
            java.lang.Object r7 = r7.audioSharingAvailable(r0)
            if (r7 != r1) goto L50
            goto L66
        L50:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L59
            goto L67
        L59:
            com.android.systemui.bluetooth.qsdialog.AudioSharingRepository r6 = r6.audioSharingRepository
            r7 = 0
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r6 = r6.stopAudioSharing(r0)
            if (r6 != r1) goto L67
        L66:
            return r1
        L67:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.stopAudioSharing$suspendImpl(com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object switchActive$suspendImpl(com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r6, com.android.settingslib.bluetooth.CachedBluetoothDevice r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            boolean r0 = r8 instanceof com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.C05971
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$switchActive$1 r0 = (com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.C05971) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$switchActive$1 r0 = new com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$switchActive$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L49
            if (r2 == r5) goto L3c
            if (r2 != r4) goto L34
            java.lang.Object r6 = r0.L$1
            com.android.settingslib.bluetooth.CachedBluetoothDevice r6 = (com.android.settingslib.bluetooth.CachedBluetoothDevice) r6
            java.lang.Object r6 = r0.L$0
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r6 = (com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl) r6
            kotlin.ResultKt.throwOnFailure(r8)
            return r3
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            java.lang.Object r6 = r0.L$1
            r7 = r6
            com.android.settingslib.bluetooth.CachedBluetoothDevice r7 = (com.android.settingslib.bluetooth.CachedBluetoothDevice) r7
            java.lang.Object r6 = r0.L$0
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r6 = (com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5b
        L49:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r5
            com.android.systemui.bluetooth.qsdialog.AudioSharingRepository r8 = r6.audioSharingRepository
            java.lang.Object r8 = r8.audioSharingAvailable(r0)
            if (r8 != r1) goto L5b
            goto L73
        L5b:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L64
            goto L74
        L64:
            com.android.systemui.bluetooth.qsdialog.AudioSharingRepository r6 = r6.audioSharingRepository
            r8 = 0
            r0.L$0 = r8
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r6 = r6.setActive(r7, r0)
            if (r6 != r1) goto L74
        L73:
            return r1
        L74:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.switchActive$suspendImpl(com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl, com.android.settingslib.bluetooth.CachedBluetoothDevice, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public final Object audioSharingAvailable(SuspendLambda suspendLambda) {
        return this.audioSharingRepository.audioSharingAvailable(suspendLambda);
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public final Flow getAudioSourceStateUpdate() {
        return this.audioSourceStateUpdate;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public final Object handleAudioSourceWhenReady(Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public final Flow isAudioSharingOn() {
        return this.isAudioSharingOn;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public final Object isAvailableAudioSharingMediaBluetoothDevice(CachedBluetoothDevice cachedBluetoothDevice, AudioSharingDialogViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1 anonymousClass1) {
        return BuildersKt.withContext(this.backgroundDispatcher, new C05932(cachedBluetoothDevice, null), anonymousClass1);
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public final Object qsDialogImprovementAvailable(SuspendLambda suspendLambda) {
        return BuildersKt.withContext(this.backgroundDispatcher, new C05942(null), suspendLambda);
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public final Object startAudioSharing(SuspendLambda suspendLambda) {
        return startAudioSharing$suspendImpl(this, suspendLambda);
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public final Object stopAudioSharing(Continuation continuation) {
        return stopAudioSharing$suspendImpl(this, (ContinuationImpl) continuation);
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public final Object switchActive(CachedBluetoothDevice cachedBluetoothDevice, Continuation continuation) {
        return switchActive$suspendImpl(this, cachedBluetoothDevice, (ContinuationImpl) continuation);
    }
}
