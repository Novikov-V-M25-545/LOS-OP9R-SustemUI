package com.android.systemui.volume.panel.component.spatial.domain.interactor;

import android.media.AudioDeviceAttributes;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.settingslib.media.domain.interactor.SpatializerInteractor;
import com.android.settingslib.volume.data.repository.AudioRepository;
import com.android.systemui.volume.domain.interactor.AudioOutputInteractor;
import com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel;
import com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SpatialAudioComponentInteractor {
    public final AudioRepository audioRepository;
    public final CoroutineContext backgroundCoroutineContext;
    public final SharedFlowImpl changes;
    public final ReadonlyStateFlow currentAudioDeviceAttributes;
    public final ReadonlyStateFlow isAvailable;
    public final ReadonlyStateFlow isEnabled;
    public final SpatializerInteractor spatializerInteractor;
    public static final AudioDeviceAttributes builtinSpeaker = new AudioDeviceAttributes(2, 2, "");
    public static final Set audioProfiles = ArraysKt.toSet(new Integer[]{2, 22, 21});

    /* JADX INFO: renamed from: com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$setEnabled$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return SpatialAudioComponentInteractor.this.setEnabled(null, this);
        }
    }

    public SpatialAudioComponentInteractor(AudioOutputInteractor audioOutputInteractor, SpatializerInteractor spatializerInteractor, AudioRepository audioRepository, CoroutineContext coroutineContext, CoroutineScope coroutineScope) {
        this.spatializerInteractor = spatializerInteractor;
        this.audioRepository = audioRepository;
        this.backgroundCoroutineContext = coroutineContext;
        SharedFlowImpl sharedFlowImplMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this.changes = sharedFlowImplMutableSharedFlow$default;
        ReadonlyStateFlow readonlyStateFlow = audioOutputInteractor.currentAudioDevice;
        SpatialAudioComponentInteractor$special$$inlined$map$1 spatialAudioComponentInteractor$special$$inlined$map$1 = new SpatialAudioComponentInteractor$special$$inlined$map$1();
        spatialAudioComponentInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        spatialAudioComponentInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(spatialAudioComponentInteractor$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), builtinSpeaker);
        this.currentAudioDeviceAttributes = readonlyStateFlowStateIn;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(readonlyStateFlowStateIn, FlowKt.onStart(sharedFlowImplMutableSharedFlow$default, new SpatialAudioComponentInteractor$isAvailable$1(2, null)), new SpatialAudioComponentInteractor$isAvailable$2(this, null));
        SpatialAudioAvailabilityModel.Unavailable unavailable = SpatialAudioAvailabilityModel.Unavailable.INSTANCE;
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, coroutineScope, startedEagerly, unavailable);
        this.isAvailable = readonlyStateFlowStateIn2;
        this.isEnabled = FlowKt.stateIn(FlowKt.combine(FlowKt.onStart(sharedFlowImplMutableSharedFlow$default, new SpatialAudioComponentInteractor$isEnabled$1(2, null)), readonlyStateFlowStateIn, readonlyStateFlowStateIn2, new SpatialAudioComponentInteractor$isEnabled$2(this, null)), coroutineScope, startedEagerly, SpatialAudioEnabledModel.Unknown.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$getAudioDeviceAttributes(com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor r8, com.android.systemui.volume.domain.model.AudioOutputDevice r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor.access$getAudioDeviceAttributes(com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor, com.android.systemui.volume.domain.model.AudioOutputDevice, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00ae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object setEnabled(com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r11
            com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$setEnabled$1 r0 = (com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$setEnabled$1 r0 = new com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$setEnabled$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            com.android.settingslib.media.domain.interactor.SpatializerInteractor r3 = r9.spatializerInteractor
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            if (r2 == 0) goto L5a
            if (r2 == r6) goto L4e
            if (r2 == r5) goto L42
            if (r2 != r4) goto L3a
            java.lang.Object r9 = r0.L$1
            android.media.AudioDeviceAttributes r9 = (android.media.AudioDeviceAttributes) r9
            java.lang.Object r9 = r0.L$0
            com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel r9 = (com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel) r9
            kotlin.ResultKt.throwOnFailure(r11)
            return r8
        L3a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L42:
            java.lang.Object r10 = r0.L$1
            android.media.AudioDeviceAttributes r10 = (android.media.AudioDeviceAttributes) r10
            java.lang.Object r10 = r0.L$0
            com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel r10 = (com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto L9f
        L4e:
            java.lang.Object r10 = r0.L$1
            android.media.AudioDeviceAttributes r10 = (android.media.AudioDeviceAttributes) r10
            java.lang.Object r2 = r0.L$0
            com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel r2 = (com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel) r2
            kotlin.ResultKt.throwOnFailure(r11)
            goto L8a
        L5a:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlinx.coroutines.flow.ReadonlyStateFlow r11 = r9.currentAudioDeviceAttributes
            kotlinx.coroutines.flow.StateFlow r11 = r11.$$delegate_0
            java.lang.Object r11 = r11.getValue()
            android.media.AudioDeviceAttributes r11 = (android.media.AudioDeviceAttributes) r11
            if (r11 != 0) goto L6a
            goto Lae
        L6a:
            boolean r2 = r10 instanceof com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel.SpatialAudioEnabled
            r0.L$0 = r10
            r0.L$1 = r11
            r0.label = r6
            com.android.settingslib.media.data.repository.SpatializerRepositoryImpl r6 = r3.repository
            if (r2 == 0) goto L7f
            java.lang.Object r2 = r6.addSpatialAudioCompatibleDevice(r11, r0)
            if (r2 != r1) goto L7d
            goto L85
        L7d:
            r2 = r8
            goto L85
        L7f:
            java.lang.Object r2 = r6.removeSpatialAudioCompatibleDevice(r11, r0)
            if (r2 != r1) goto L7d
        L85:
            if (r2 != r1) goto L88
            goto Lad
        L88:
            r2 = r10
            r10 = r11
        L8a:
            boolean r11 = r2 instanceof com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel.HeadTrackingEnabled
            r0.L$0 = r7
            r0.L$1 = r7
            r0.label = r5
            com.android.settingslib.media.data.repository.SpatializerRepositoryImpl r2 = r3.repository
            java.lang.Object r10 = r2.setHeadTrackingEnabled(r10, r11, r0)
            if (r10 != r1) goto L9b
            goto L9c
        L9b:
            r10 = r8
        L9c:
            if (r10 != r1) goto L9f
            goto Lad
        L9f:
            r0.L$0 = r7
            r0.L$1 = r7
            r0.label = r4
            kotlinx.coroutines.flow.SharedFlowImpl r9 = r9.changes
            java.lang.Object r9 = r9.emit(r8, r0)
            if (r9 != r1) goto Lae
        Lad:
            return r1
        Lae:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor.setEnabled(com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
