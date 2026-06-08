package com.android.systemui.volume.panel.component.volume.domain.interactor;

import com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaDeviceSessions;
import com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class AudioSlidersInteractor$volumePanelSliders$1 extends SuspendLambda implements Function6 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ Object L$3;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ AudioSlidersInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.volume.panel.component.volume.domain.interactor.AudioSlidersInteractor$volumePanelSliders$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ FlowCollector $$this$combineTransform;
        final /* synthetic */ MediaDeviceSessions $activeSessions;
        final /* synthetic */ Integer $audioSharingVolume;
        final /* synthetic */ MediaDeviceSession $defaultSession;
        final /* synthetic */ boolean $isOngoingCall;
        Object L$0;
        int label;
        final /* synthetic */ AudioSlidersInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FlowCollector flowCollector, boolean z, AudioSlidersInteractor audioSlidersInteractor, MediaDeviceSession mediaDeviceSession, MediaDeviceSessions mediaDeviceSessions, Integer num, Continuation continuation) {
            super(2, continuation);
            this.$$this$combineTransform = flowCollector;
            this.$isOngoingCall = z;
            this.this$0 = audioSlidersInteractor;
            this.$defaultSession = mediaDeviceSession;
            this.$activeSessions = mediaDeviceSessions;
            this.$audioSharingVolume = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$$this$combineTransform, this.$isOngoingCall, this.this$0, this.$defaultSession, this.$activeSessions, this.$audioSharingVolume, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r12.label
                r2 = 1
                if (r1 == 0) goto L1a
                if (r1 != r2) goto L12
                java.lang.Object r12 = r12.L$0
                java.util.List r12 = (java.util.List) r12
                kotlin.ResultKt.throwOnFailure(r13)
                goto La7
            L12:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1a:
                kotlin.ResultKt.throwOnFailure(r13)
                boolean r13 = r12.$isOngoingCall
                com.android.systemui.volume.panel.component.volume.domain.interactor.AudioSlidersInteractor r1 = r12.this$0
                com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession r3 = r12.$defaultSession
                com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaDeviceSessions r4 = r12.$activeSessions
                java.lang.Integer r5 = r12.$audioSharingVolume
                kotlin.collections.builders.ListBuilder r6 = kotlin.collections.CollectionsKt__CollectionsJVMKt.createListBuilder()
                r7 = 0
                if (r13 == 0) goto L31
                com.android.systemui.volume.panel.component.volume.domain.interactor.AudioSlidersInteractor.access$addStream(r1, r6, r7)
            L31:
                com.android.systemui.volume.panel.component.volume.domain.model.SliderType$AudioSharingStream r8 = com.android.systemui.volume.panel.component.volume.domain.model.SliderType.AudioSharingStream.INSTANCE
                r9 = 3
                r10 = 0
                if (r3 == 0) goto L68
                com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession r11 = r4.remote
                android.media.session.MediaSession$Token r3 = r3.sessionToken
                if (r11 == 0) goto L40
                android.media.session.MediaSession$Token r11 = r11.sessionToken
                goto L41
            L40:
                r11 = r10
            L41:
                boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r11)
                if (r3 != r2) goto L68
                com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession r3 = r4.remote
                r1.getClass()
                if (r3 == 0) goto L5f
                boolean r4 = r3.canAdjustVolume
                if (r4 != r2) goto L5f
                com.android.systemui.volume.panel.component.volume.domain.model.SliderType$MediaDeviceCast r4 = new com.android.systemui.volume.panel.component.volume.domain.model.SliderType$MediaDeviceCast
                r4.<init>()
                r4.session = r3
                java.lang.invoke.VarHandle.storeStoreFence()
                r6.add(r4)
            L5f:
                com.android.systemui.volume.panel.component.volume.domain.interactor.AudioSlidersInteractor.access$addStream(r1, r6, r9)
                if (r5 == 0) goto L85
                r6.add(r8)
                goto L85
            L68:
                com.android.systemui.volume.panel.component.volume.domain.interactor.AudioSlidersInteractor.access$addStream(r1, r6, r9)
                if (r5 == 0) goto L70
                r6.add(r8)
            L70:
                com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession r3 = r4.remote
                if (r3 == 0) goto L85
                boolean r4 = r3.canAdjustVolume
                if (r4 != r2) goto L85
                com.android.systemui.volume.panel.component.volume.domain.model.SliderType$MediaDeviceCast r4 = new com.android.systemui.volume.panel.component.volume.domain.model.SliderType$MediaDeviceCast
                r4.<init>()
                r4.session = r3
                java.lang.invoke.VarHandle.storeStoreFence()
                r6.add(r4)
            L85:
                if (r13 != 0) goto L8a
                com.android.systemui.volume.panel.component.volume.domain.interactor.AudioSlidersInteractor.access$addStream(r1, r6, r7)
            L8a:
                r13 = 2
                com.android.systemui.volume.panel.component.volume.domain.interactor.AudioSlidersInteractor.access$addStream(r1, r6, r13)
                r13 = 5
                com.android.systemui.volume.panel.component.volume.domain.interactor.AudioSlidersInteractor.access$addStream(r1, r6, r13)
                r13 = 4
                com.android.systemui.volume.panel.component.volume.domain.interactor.AudioSlidersInteractor.access$addStream(r1, r6, r13)
                kotlin.collections.builders.ListBuilder r13 = r6.build()
                kotlinx.coroutines.flow.FlowCollector r1 = r12.$$this$combineTransform
                r12.L$0 = r10
                r12.label = r2
                java.lang.Object r12 = r1.emit(r13, r12)
                if (r12 != r0) goto La7
                return r0
            La7:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.volume.domain.interactor.AudioSlidersInteractor$volumePanelSliders$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSlidersInteractor$volumePanelSliders$1(AudioSlidersInteractor audioSlidersInteractor, Continuation continuation) {
        super(6, continuation);
        this.this$0 = audioSlidersInteractor;
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        AudioSlidersInteractor$volumePanelSliders$1 audioSlidersInteractor$volumePanelSliders$1 = new AudioSlidersInteractor$volumePanelSliders$1(this.this$0, (Continuation) obj6);
        audioSlidersInteractor$volumePanelSliders$1.L$0 = (FlowCollector) obj;
        audioSlidersInteractor$volumePanelSliders$1.L$1 = (MediaDeviceSessions) obj2;
        audioSlidersInteractor$volumePanelSliders$1.L$2 = (MediaDeviceSession) obj3;
        audioSlidersInteractor$volumePanelSliders$1.Z$0 = zBooleanValue;
        audioSlidersInteractor$volumePanelSliders$1.L$3 = (Integer) obj5;
        return audioSlidersInteractor$volumePanelSliders$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        MediaDeviceSessions mediaDeviceSessions = (MediaDeviceSessions) this.L$1;
        MediaDeviceSession mediaDeviceSession = (MediaDeviceSession) this.L$2;
        boolean z = this.Z$0;
        Integer num = (Integer) this.L$3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(flowCollector, z, this.this$0, mediaDeviceSession, mediaDeviceSessions, num, null);
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.Z$0 = z;
            this.label = 1;
            if (CoroutineScopeKt.coroutineScope(this, anonymousClass1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
