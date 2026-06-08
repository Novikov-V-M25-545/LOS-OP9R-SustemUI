package com.android.systemui.volume.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ AudioOutputInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2$1, reason: invalid class name */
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
            return AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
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
    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2$1 r0 = (com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2$1 r0 = new com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r6 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            java.lang.Object r6 = r0.L$1
            com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2$1 r6 = (com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2.AnonymousClass1) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lb9
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
            com.android.settingslib.media.MediaDevice r7 = (com.android.settingslib.media.MediaDevice) r7
            r2 = 0
            if (r7 == 0) goto La4
            com.android.systemui.volume.domain.interactor.AudioOutputInteractor r6 = r6.this$0
            r6.getClass()
            boolean r6 = r7 instanceof com.android.settingslib.media.BluetoothMediaDevice
            if (r6 == 0) goto L5d
            com.android.systemui.volume.domain.model.AudioOutputDevice$Bluetooth r6 = new com.android.systemui.volume.domain.model.AudioOutputDevice$Bluetooth
            com.android.settingslib.media.BluetoothMediaDevice r7 = (com.android.settingslib.media.BluetoothMediaDevice) r7
            java.lang.String r4 = r7.getName()
            android.graphics.drawable.Drawable r5 = r7.getIcon()
            com.android.settingslib.bluetooth.CachedBluetoothDevice r7 = r7.mCachedDevice
            r6.<init>(r4, r5, r7)
            goto La5
        L5d:
            int r6 = r7.getDeviceType()
            r4 = 3
            if (r6 == r4) goto L96
            int r6 = r7.getDeviceType()
            r4 = 2
            if (r6 != r4) goto L6c
            goto L96
        L6c:
            int r6 = r7.getDeviceType()
            r4 = 6
            if (r6 != r4) goto L88
            com.android.systemui.volume.domain.model.AudioOutputDevice$Remote r6 = new com.android.systemui.volume.domain.model.AudioOutputDevice$Remote
            java.lang.String r4 = r7.getName()
            android.graphics.drawable.Drawable r7 = r7.getIcon()
            r6.<init>()
            r6.name = r4
            r6.icon = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            goto La5
        L88:
            com.android.systemui.volume.domain.model.AudioOutputDevice$BuiltIn r6 = new com.android.systemui.volume.domain.model.AudioOutputDevice$BuiltIn
            java.lang.String r4 = r7.getName()
            android.graphics.drawable.Drawable r7 = r7.getIcon()
            r6.<init>(r7, r4)
            goto La5
        L96:
            com.android.systemui.volume.domain.model.AudioOutputDevice$Wired r6 = new com.android.systemui.volume.domain.model.AudioOutputDevice$Wired
            java.lang.String r4 = r7.getName()
            android.graphics.drawable.Drawable r7 = r7.getIcon()
            r6.<init>(r7, r4)
            goto La5
        La4:
            r6 = r2
        La5:
            r0.L$0 = r2
            r0.L$1 = r2
            r0.L$2 = r2
            r0.L$3 = r2
            r7 = 0
            r0.I$0 = r7
            r0.label = r3
            java.lang.Object r6 = r8.emit(r6, r0)
            if (r6 != r1) goto Lb9
            return r1
        Lb9:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
