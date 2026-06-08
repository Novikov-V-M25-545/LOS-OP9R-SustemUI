package com.android.compose.lifecycle;

import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DisposableEffectWithLifecycleKt {
    /* JADX WARN: Removed duplicated region for block: B:30:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void DisposableEffectWithLifecycle(java.lang.Object r4, androidx.lifecycle.Lifecycle r5, androidx.lifecycle.Lifecycle.State r6, kotlin.jvm.functions.Function1 r7, androidx.compose.runtime.Composer r8, int r9, int r10) {
        /*
            r0 = r10 & 2
            if (r0 == 0) goto L10
            androidx.compose.runtime.ProvidableCompositionLocal r5 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.LocalLifecycleOwner
            java.lang.Object r5 = r8.consume(r5)
            androidx.lifecycle.LifecycleOwner r5 = (androidx.lifecycle.LifecycleOwner) r5
            androidx.lifecycle.Lifecycle r5 = r5.getLifecycle()
        L10:
            r10 = r10 & 4
            if (r10 == 0) goto L16
            androidx.lifecycle.Lifecycle$State r6 = androidx.lifecycle.Lifecycle.State.STARTED
        L16:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L21
            java.lang.String r10 = "com.android.compose.lifecycle.DisposableEffectWithLifecycle (DisposableEffectWithLifecycle.kt:57)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r10)
        L21:
            boolean r10 = r8.changedInstance(r5)
            r0 = r9 & 896(0x380, float:1.256E-42)
            r0 = r0 ^ 384(0x180, float:5.38E-43)
            r1 = 0
            r2 = 1
            r3 = 256(0x100, float:3.59E-43)
            if (r0 <= r3) goto L39
            int r0 = r6.ordinal()
            boolean r0 = r8.changed(r0)
            if (r0 != 0) goto L3d
        L39:
            r0 = r9 & 384(0x180, float:5.38E-43)
            if (r0 != r3) goto L3f
        L3d:
            r0 = r2
            goto L40
        L3f:
            r0 = r1
        L40:
            r10 = r10 | r0
            r0 = r9 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 ^ 3072(0xc00, float:4.305E-42)
            r3 = 2048(0x800, float:2.87E-42)
            if (r0 <= r3) goto L4f
            boolean r0 = r8.changed(r7)
            if (r0 != 0) goto L53
        L4f:
            r9 = r9 & 3072(0xc00, float:4.305E-42)
            if (r9 != r3) goto L54
        L53:
            r1 = r2
        L54:
            r9 = r10 | r1
            java.lang.Object r10 = r8.rememberedValue()
            if (r9 != 0) goto L64
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r10 != r9) goto L75
        L64:
            com.android.compose.lifecycle.DisposableEffectWithLifecycleKt$$ExternalSyntheticLambda0 r10 = new com.android.compose.lifecycle.DisposableEffectWithLifecycleKt$$ExternalSyntheticLambda0
            r10.<init>(r2)
            r10.f$0 = r5
            r10.f$1 = r6
            r10.f$2 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateRememberedValue(r10)
        L75:
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L82
            java.lang.String r7 = "androidx.compose.runtime.DisposableEffect (Effects.kt:228)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r7)
        L82:
            boolean r4 = r8.changed(r4)
            boolean r5 = r8.changed(r5)
            r4 = r4 | r5
            boolean r5 = r8.changed(r6)
            r4 = r4 | r5
            java.lang.Object r5 = r8.rememberedValue()
            if (r4 != 0) goto L9e
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r5 != r4) goto La6
        L9e:
            androidx.compose.runtime.DisposableEffectImpl r5 = new androidx.compose.runtime.DisposableEffectImpl
            r5.<init>(r10)
            r8.updateRememberedValue(r5)
        La6:
            androidx.compose.runtime.DisposableEffectImpl r5 = (androidx.compose.runtime.DisposableEffectImpl) r5
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto Lb1
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lb1:
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto Lba
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.lifecycle.DisposableEffectWithLifecycleKt.DisposableEffectWithLifecycle(java.lang.Object, androidx.lifecycle.Lifecycle, androidx.lifecycle.Lifecycle$State, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final DisposableEffectWithLifecycleKt$disposableEffectWithLifecycle$$inlined$onDispose$1 disposableEffectWithLifecycle(DisposableEffectScope disposableEffectScope, Lifecycle lifecycle, Lifecycle.State state, Function1 function1) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        DisposableEffectWithLifecycleKt$disposableEffectWithLifecycle$observer$1 disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$observer$1 = new DisposableEffectWithLifecycleKt$disposableEffectWithLifecycle$observer$1();
        disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$observer$1.$lifecycle = lifecycle;
        disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$observer$1.$minActiveState = state;
        disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$observer$1.$effectResult = ref$ObjectRef;
        disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$observer$1.$effect = function1;
        disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$observer$1.$this_disposableEffectWithLifecycle = disposableEffectScope;
        VarHandle.storeStoreFence();
        lifecycle.addObserver(disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$observer$1);
        if (!((LifecycleRegistry) lifecycle).state.isAtLeast(state)) {
            DisposableEffectResult disposableEffectResult = (DisposableEffectResult) ref$ObjectRef.element;
            if (disposableEffectResult != null) {
                disposableEffectResult.dispose();
            }
            ref$ObjectRef.element = null;
        } else if (ref$ObjectRef.element == null) {
            ref$ObjectRef.element = function1.invoke(disposableEffectScope);
        }
        DisposableEffectWithLifecycleKt$disposableEffectWithLifecycle$$inlined$onDispose$1 disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$$inlined$onDispose$1 = new DisposableEffectWithLifecycleKt$disposableEffectWithLifecycle$$inlined$onDispose$1();
        disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$$inlined$onDispose$1.$lifecycle$inlined = lifecycle;
        disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$$inlined$onDispose$1.$observer$inlined = disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$observer$1;
        disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$$inlined$onDispose$1.$effectResult$inlined = ref$ObjectRef;
        VarHandle.storeStoreFence();
        return disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$$inlined$onDispose$1;
    }
}
