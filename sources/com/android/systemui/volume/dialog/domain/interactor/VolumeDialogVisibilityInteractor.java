package com.android.systemui.volume.dialog.domain.interactor;

import android.os.Trace;
import com.android.systemui.accessibility.data.repository.AccessibilityRepositoryImpl;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.util.settings.repository.UserAwareSecureSettingsRepository;
import com.android.systemui.volume.dialog.data.VolumeDialogVisibilityRepository;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel;
import com.android.systemui.volume.dialog.utils.VolumeTracerImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogVisibilityInteractor {
    public final AccessibilityRepositoryImpl accessibilityRepository;
    public final VolumeDialogController controller;
    public final long defaultTimeout;
    public final ReadonlyStateFlow dialogVisibility;
    public final SharedFlowImpl mutableDismissDialogEvents;
    public final VolumeDialogVisibilityRepository repository;
    public final UserAwareSecureSettingsRepository secureSettingsRepository;
    public final VolumeDialogStateInteractor stateInteractor;
    public final VolumeTracerImpl tracer;

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VolumeDialogVisibilityInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
        
            if (kotlinx.coroutines.DelayKt.m2668delayVtjQ1oo(r3, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                kotlin.ResultKt.throwOnFailure(r6)
                goto L37
            L10:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L18:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L2a
            L1c:
                kotlin.ResultKt.throwOnFailure(r6)
                com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor r6 = com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor.this
                r5.label = r3
                java.lang.Object r6 = com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor.m2601access$computeTimeout5sfh64U(r6, r5)
                if (r6 != r0) goto L2a
                goto L36
            L2a:
                kotlin.time.Duration r6 = (kotlin.time.Duration) r6
                long r3 = r6.rawValue
                r5.label = r2
                java.lang.Object r5 = kotlinx.coroutines.DelayKt.m2668delayVtjQ1oo(r3, r5)
                if (r5 != r0) goto L37
            L36:
                return r0
            L37:
                com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel$DismissRequested r5 = new com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel$DismissRequested
                r6 = 3
                r5.<init>(r6)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = VolumeDialogVisibilityInteractor.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass3 anonymousClass3 = (AnonymousClass3) create((VolumeDialogVisibilityModel) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass3.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            VolumeDialogVisibilityModel volumeDialogVisibilityModel;
            VolumeDialogVisibilityModel volumeDialogVisibilityModel2 = (VolumeDialogVisibilityModel) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VolumeDialogVisibilityInteractor volumeDialogVisibilityInteractor = VolumeDialogVisibilityInteractor.this;
            StateFlowImpl stateFlowImpl = volumeDialogVisibilityInteractor.repository.mutableDialogVisibility;
            do {
                value = stateFlowImpl.getValue();
                volumeDialogVisibilityModel = (VolumeDialogVisibilityModel) value;
                if (volumeDialogVisibilityModel.getClass() != volumeDialogVisibilityModel2.getClass()) {
                    volumeDialogVisibilityInteractor.tracer.getClass();
                    Trace.beginAsyncSection(VolumeTracerImpl.getMethodName(volumeDialogVisibilityModel2), volumeDialogVisibilityModel2.hashCode());
                    volumeDialogVisibilityModel = volumeDialogVisibilityModel2;
                }
            } while (!stateFlowImpl.compareAndSet(value, volumeDialogVisibilityModel));
            if (volumeDialogVisibilityModel2 instanceof VolumeDialogVisibilityModel.Visible) {
                VolumeDialogVisibilityInteractor.this.resetDismissTimeout();
            }
            return Unit.INSTANCE;
        }
    }

    public VolumeDialogVisibilityInteractor(CoroutineScope coroutineScope, VolumeDialogCallbacksInteractor volumeDialogCallbacksInteractor, VolumeDialogStateInteractor volumeDialogStateInteractor, VolumeTracerImpl volumeTracerImpl, VolumeDialogVisibilityRepository volumeDialogVisibilityRepository, AccessibilityRepositoryImpl accessibilityRepositoryImpl, VolumeDialogController volumeDialogController, UserAwareSecureSettingsRepository userAwareSecureSettingsRepository, ShadeInteractor shadeInteractor, DesktopAudioTileDetailsFeatureInteractor desktopAudioTileDetailsFeatureInteractor) {
        this.stateInteractor = volumeDialogStateInteractor;
        this.tracer = volumeTracerImpl;
        this.repository = volumeDialogVisibilityRepository;
        this.accessibilityRepository = accessibilityRepositoryImpl;
        this.controller = volumeDialogController;
        this.secureSettingsRepository = userAwareSecureSettingsRepository;
        int i = Duration.$r8$clinit;
        this.defaultTimeout = DurationKt.toDuration(3, DurationUnit.SECONDS);
        desktopAudioTileDetailsFeatureInteractor.getClass();
        SharedFlowImpl sharedFlowImplMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 1, null, 5);
        this.mutableDismissDialogEvents = sharedFlowImplMutableSharedFlow$default;
        this.dialogVisibility = FlowKt.stateIn(FlowKt.onEach(volumeDialogVisibilityRepository.dialogVisibility, new VolumeDialogVisibilityInteractor$dialogVisibility$1(this, null)), coroutineScope, SharingStarted.Companion.Eagerly, VolumeDialogVisibilityModel.Invisible.Companion.$$INSTANCE);
        ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(FlowKt.mapLatest(sharedFlowImplMutableSharedFlow$default, new AnonymousClass1(null)), volumeDialogCallbacksInteractor.event);
        VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1 volumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1 = new VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1();
        volumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = channelLimitedFlowMergeMerge;
        volumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1.this$0 = this;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(volumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1, new AnonymousClass3(null)), coroutineScope);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX INFO: renamed from: access$computeTimeout-5sfh64U, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m2601access$computeTimeout5sfh64U(com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            com.android.systemui.accessibility.data.repository.AccessibilityRepositoryImpl r0 = r8.accessibilityRepository
            boolean r1 = r9 instanceof com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$computeTimeout$1
            if (r1 == 0) goto L15
            r1 = r9
            com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$computeTimeout$1 r1 = (com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$computeTimeout$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$computeTimeout$1 r1 = new com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$computeTimeout$1
            r1.<init>(r8, r9)
        L1a:
            java.lang.Object r9 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L3a
            if (r3 == r5) goto L36
            if (r3 != r4) goto L2e
            long r1 = r1.J$0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L73
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L57
        L3a:
            kotlin.ResultKt.throwOnFailure(r9)
            int r9 = kotlin.time.Duration.$r8$clinit
            com.android.systemui.util.settings.repository.UserAwareSecureSettingsRepository r9 = r8.secureSettingsRepository
            long r6 = r8.defaultTimeout
            kotlin.time.DurationUnit r3 = kotlin.time.DurationUnit.MILLISECONDS
            int r3 = kotlin.time.Duration.m2664toIntimpl(r6, r3)
            r1.label = r5
            com.android.systemui.util.settings.repository.UserAwareSettingsRepository r9 = (com.android.systemui.util.settings.repository.UserAwareSettingsRepository) r9
            java.lang.String r5 = "volume_dialog_dismiss_timeout"
            java.lang.Object r9 = r9.getInt(r3, r5, r1)
            if (r9 != r2) goto L57
            goto L71
        L57:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            kotlin.time.DurationUnit r3 = kotlin.time.DurationUnit.MILLISECONDS
            long r5 = kotlin.time.DurationKt.toDuration(r9, r3)
            com.android.systemui.volume.dialog.domain.interactor.VolumeDialogStateInteractor r8 = r8.stateInteractor
            kotlinx.coroutines.flow.ReadonlyStateFlow r8 = r8.volumeDialogState
            r1.J$0 = r5
            r1.label = r4
            java.lang.Object r9 = kotlinx.coroutines.flow.FlowKt.first(r1, r8)
            if (r9 != r2) goto L72
        L71:
            return r2
        L72:
            r1 = r5
        L73:
            com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel r9 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel) r9
            boolean r8 = r9.isHovering
            r3 = 4
            if (r8 == 0) goto L7f
            long r8 = r0.m930getRecommendedTimeoutUqaQ4Hc(r3, r1)
            goto L8f
        L7f:
            com.android.systemui.volume.dialog.shared.model.VolumeDialogSafetyWarningModel r8 = r9.isShowingSafetyWarning
            boolean r8 = r8 instanceof com.android.systemui.volume.dialog.shared.model.VolumeDialogSafetyWarningModel.Visible
            if (r8 == 0) goto L8b
            r8 = 6
            long r8 = r0.m930getRecommendedTimeoutUqaQ4Hc(r8, r1)
            goto L8f
        L8b:
            long r8 = r0.m930getRecommendedTimeoutUqaQ4Hc(r3, r1)
        L8f:
            kotlin.time.Duration r8 = kotlin.time.Duration.m2656boximpl(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor.m2601access$computeTimeout5sfh64U(com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void dismissDialog(int i) {
        Object value;
        VolumeDialogVisibilityModel volumeDialogVisibilityModel;
        StateFlowImpl stateFlowImpl = this.repository.mutableDialogVisibility;
        do {
            value = stateFlowImpl.getValue();
            volumeDialogVisibilityModel = (VolumeDialogVisibilityModel) value;
            VolumeDialogVisibilityModel.Dismissed dismissed = new VolumeDialogVisibilityModel.Dismissed(i);
            if (volumeDialogVisibilityModel.getClass() != VolumeDialogVisibilityModel.Dismissed.class) {
                this.tracer.getClass();
                Trace.beginAsyncSection(VolumeTracerImpl.getMethodName(dismissed), Integer.hashCode(i));
                volumeDialogVisibilityModel = dismissed;
            }
        } while (!stateFlowImpl.compareAndSet(value, volumeDialogVisibilityModel));
    }

    public final void resetDismissTimeout() {
        this.controller.userActivity();
        this.mutableDismissDialogEvents.tryEmit(Unit.INSTANCE);
    }
}
