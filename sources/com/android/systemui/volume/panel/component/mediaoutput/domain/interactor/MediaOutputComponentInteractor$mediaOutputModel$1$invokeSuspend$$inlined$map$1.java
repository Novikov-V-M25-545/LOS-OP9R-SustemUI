package com.android.systemui.volume.panel.component.mediaoutput.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.volume.domain.model.AudioOutputDevice;
import com.android.systemui.volume.panel.shared.model.ResultKt$filterData$$inlined$map$1;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1 implements Flow {
    public /* synthetic */ AudioOutputDevice $currentAudioDevice$inlined;
    public /* synthetic */ boolean $isInAudioSharing$inlined;
    public /* synthetic */ ResultKt$filterData$$inlined$map$1 $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ AudioOutputDevice $currentAudioDevice$inlined;
        public /* synthetic */ boolean $isInAudioSharing$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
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

        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r7.$isInAudioSharing$inlined
                com.android.systemui.volume.domain.model.AudioOutputDevice r1 = r7.$currentAudioDevice$inlined
                boolean r2 = r9 instanceof com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r2 == 0) goto L17
                r2 = r9
                com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1$2$1 r2 = (com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r2
                int r3 = r2.label
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r5 = r3 & r4
                if (r5 == 0) goto L17
                int r3 = r3 - r4
                r2.label = r3
                goto L1c
            L17:
                com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1$2$1 r2 = new com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1$2$1
                r2.<init>(r9)
            L1c:
                java.lang.Object r9 = r2.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r4 = r2.label
                r5 = 1
                if (r4 == 0) goto L3b
                if (r4 != r5) goto L33
                java.lang.Object r7 = r2.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r2.L$1
                com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1$2$1 r7 = (com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto L85
            L33:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L3b:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r7 = r7.$this_unsafeFlow
                com.android.systemui.volume.panel.component.mediaoutput.shared.model.SessionWithPlaybackState r8 = (com.android.systemui.volume.panel.component.mediaoutput.shared.model.SessionWithPlaybackState) r8
                if (r8 != 0) goto L56
                com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel$Idle r8 = new com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel$Idle
                boolean r9 = r1 instanceof com.android.systemui.volume.domain.model.AudioOutputDevice.Unknown
                r9 = r9 ^ r5
                r8.<init>()
                r8.device = r1
                r8.isInAudioSharing = r0
                r8.canOpenAudioSwitcher = r9
                java.lang.invoke.VarHandle.storeStoreFence()
                goto L70
            L56:
                com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel$MediaSession r9 = new com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel$MediaSession
                com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession r4 = r8.session
                boolean r8 = r8.isPlaybackActive
                boolean r6 = r1 instanceof com.android.systemui.volume.domain.model.AudioOutputDevice.Unknown
                r6 = r6 ^ r5
                r9.<init>()
                r9.session = r4
                r9.isPlaybackActive = r8
                r9.device = r1
                r9.isInAudioSharing = r0
                r9.canOpenAudioSwitcher = r6
                java.lang.invoke.VarHandle.storeStoreFence()
                r8 = r9
            L70:
                r9 = 0
                r2.L$0 = r9
                r2.L$1 = r9
                r2.L$2 = r9
                r2.L$3 = r9
                r9 = 0
                r2.I$0 = r9
                r2.label = r5
                java.lang.Object r7 = r7.emit(r8, r2)
                if (r7 != r3) goto L85
                return r3
            L85:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        ResultKt$filterData$$inlined$map$1 resultKt$filterData$$inlined$map$1 = this.$this_unsafeTransform$inlined;
        AudioOutputDevice audioOutputDevice = this.$currentAudioDevice$inlined;
        boolean z = this.$isInAudioSharing$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.$currentAudioDevice$inlined = audioOutputDevice;
        anonymousClass2.$isInAudioSharing$inlined = z;
        VarHandle.storeStoreFence();
        Object objCollect = resultKt$filterData$$inlined$map$1.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
