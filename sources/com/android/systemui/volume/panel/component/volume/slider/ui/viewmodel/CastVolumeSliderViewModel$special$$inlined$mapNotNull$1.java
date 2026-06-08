package com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaDeviceSessionInteractor$playbackInfo$$inlined$map$1;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CastVolumeSliderViewModel$special$$inlined$mapNotNull$1 implements Flow {
    public /* synthetic */ MediaDeviceSessionInteractor$playbackInfo$$inlined$map$1 $this_unsafeTransform$inlined;
    public /* synthetic */ CastVolumeSliderViewModel this$0;

    /* JADX INFO: renamed from: com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.CastVolumeSliderViewModel$special$$inlined$mapNotNull$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ CastVolumeSliderViewModel this$0;

        /* JADX INFO: renamed from: com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.CastVolumeSliderViewModel$special$$inlined$mapNotNull$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            int I$1;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x00bd, code lost:
        
            if (r13.emit(r14, r1) == r2) goto L23;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) throws java.lang.Throwable {
            /*
                r12 = this;
                com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.CastVolumeSliderViewModel r0 = r12.this$0
                boolean r1 = r14 instanceof com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.CastVolumeSliderViewModel$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r14
                com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.CastVolumeSliderViewModel$special$$inlined$mapNotNull$1$2$1 r1 = (com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.CastVolumeSliderViewModel$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.CastVolumeSliderViewModel$special$$inlined$mapNotNull$1$2$1 r1 = new com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.CastVolumeSliderViewModel$special$$inlined$mapNotNull$1$2$1
                r1.<init>(r14)
            L1a:
                java.lang.Object r14 = r1.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r3 = r1.label
                r4 = 2
                r5 = 1
                r6 = 0
                if (r3 == 0) goto L54
                if (r3 == r5) goto L3e
                if (r3 != r4) goto L36
                java.lang.Object r12 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r12 = (kotlinx.coroutines.flow.FlowCollector) r12
                java.lang.Object r12 = r1.L$1
                com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.CastVolumeSliderViewModel$special$$inlined$mapNotNull$1$2$1 r12 = (com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.CastVolumeSliderViewModel$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r12
                kotlin.ResultKt.throwOnFailure(r14)
                goto Lc0
            L36:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L3e:
                int r12 = r1.I$0
                java.lang.Object r13 = r1.L$5
                android.media.session.MediaController$PlaybackInfo r13 = (android.media.session.MediaController.PlaybackInfo) r13
                java.lang.Object r13 = r1.L$4
                kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13
                java.lang.Object r13 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r13 = (kotlinx.coroutines.flow.FlowCollector) r13
                java.lang.Object r0 = r1.L$1
                com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.CastVolumeSliderViewModel$special$$inlined$mapNotNull$1$2$1 r0 = (com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.CastVolumeSliderViewModel$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r0
                kotlin.ResultKt.throwOnFailure(r14)
                goto La7
            L54:
                kotlin.ResultKt.throwOnFailure(r14)
                kotlinx.coroutines.flow.FlowCollector r12 = r12.$this_unsafeFlow
                android.media.session.MediaController$PlaybackInfo r13 = (android.media.session.MediaController.PlaybackInfo) r13
                com.android.systemui.volume.panel.shared.VolumePanelLogger r14 = r0.volumePanelLogger
                com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession r3 = r0.session
                android.media.session.MediaSession$Token r3 = r3.sessionToken
                int r7 = r13.getCurrentVolume()
                com.android.systemui.log.LogBuffer r14 = r14.logBuffer
                com.android.systemui.log.core.LogLevel r8 = com.android.systemui.log.core.LogLevel.DEBUG
                com.android.systemui.volume.panel.shared.VolumePanelLogger$$ExternalSyntheticLambda0 r9 = new com.android.systemui.volume.panel.shared.VolumePanelLogger$$ExternalSyntheticLambda0
                r10 = 2
                r9.<init>(r10)
                java.lang.String r10 = "SysUI_VolumePanel"
                com.android.systemui.log.core.LogMessage r8 = r14.obtain(r10, r8, r9, r6)
                java.lang.String r3 = r3.toString()
                r9 = r8
                com.android.systemui.log.LogMessageImpl r9 = (com.android.systemui.log.LogMessageImpl) r9
                r9.str1 = r3
                r9.int1 = r7
                r14.commit(r8)
                kotlin.coroutines.CoroutineContext r14 = r0.uiBackgroundContext
                com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.CastVolumeSliderViewModel$slider$1$1 r3 = new com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.CastVolumeSliderViewModel$slider$1$1
                r3.<init>(r0, r13, r6)
                r1.L$0 = r6
                r1.L$1 = r6
                r1.L$2 = r6
                r1.L$3 = r12
                r1.L$4 = r6
                r1.L$5 = r6
                r13 = 0
                r1.I$0 = r13
                r1.I$1 = r13
                r1.label = r5
                java.lang.Object r14 = kotlinx.coroutines.BuildersKt.withContext(r14, r3, r1)
                if (r14 != r2) goto La4
                goto Lbf
            La4:
                r11 = r13
                r13 = r12
                r12 = r11
            La7:
                if (r14 == 0) goto Lc0
                r1.L$0 = r6
                r1.L$1 = r6
                r1.L$2 = r6
                r1.L$3 = r6
                r1.L$4 = r6
                r1.L$5 = r6
                r1.I$0 = r12
                r1.label = r4
                java.lang.Object r12 = r13.emit(r14, r1)
                if (r12 != r2) goto Lc0
            Lbf:
                return r2
            Lc0:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.CastVolumeSliderViewModel$special$$inlined$mapNotNull$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        MediaDeviceSessionInteractor$playbackInfo$$inlined$map$1 mediaDeviceSessionInteractor$playbackInfo$$inlined$map$1 = this.$this_unsafeTransform$inlined;
        CastVolumeSliderViewModel castVolumeSliderViewModel = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = castVolumeSliderViewModel;
        VarHandle.storeStoreFence();
        Object objCollect = mediaDeviceSessionInteractor$playbackInfo$$inlined$map$1.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
