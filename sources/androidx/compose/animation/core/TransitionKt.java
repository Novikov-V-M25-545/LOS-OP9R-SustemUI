package androidx.compose.animation.core;

import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function1;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TransitionKt {
    static {
        LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new TransitionKt$$ExternalSyntheticLambda3());
    }

    public static final void UpdateInitialAndTargetValues(Transition transition, Transition.TransitionAnimationState transitionAnimationState, Object obj, Object obj2, FiniteAnimationSpec finiteAnimationSpec, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(867041821);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(transition) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(transitionAnimationState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? composerStartRestartGroup.changed(obj) : composerStartRestartGroup.changedInstance(obj) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & LineageHardwareManager.FEATURE_AUTO_CONTRAST) == 0 ? composerStartRestartGroup.changed(obj2) : composerStartRestartGroup.changedInstance(obj2) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? composerStartRestartGroup.changed(finiteAnimationSpec) : composerStartRestartGroup.changedInstance(finiteAnimationSpec) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.animation.core.UpdateInitialAndTargetValues (Transition.kt:1907)");
            }
            if (transition.isSeeking()) {
                transitionAnimationState.updateInitialAndTargetValue$animation_core_release(obj, obj2, finiteAnimationSpec);
            } else {
                transitionAnimationState.updateTargetValue$animation_core_release(obj2, finiteAnimationSpec);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TransitionKt$$ExternalSyntheticLambda8 transitionKt$$ExternalSyntheticLambda8 = new TransitionKt$$ExternalSyntheticLambda8();
            transitionKt$$ExternalSyntheticLambda8.f$0 = transition;
            transitionKt$$ExternalSyntheticLambda8.f$1 = transitionAnimationState;
            transitionKt$$ExternalSyntheticLambda8.f$2 = obj;
            transitionKt$$ExternalSyntheticLambda8.f$3 = obj2;
            transitionKt$$ExternalSyntheticLambda8.f$4 = finiteAnimationSpec;
            transitionKt$$ExternalSyntheticLambda8.f$5 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(transitionKt$$ExternalSyntheticLambda8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.animation.core.Transition createChildTransitionInternal(androidx.compose.animation.core.Transition r9, java.lang.Object r10, java.lang.Object r11, java.lang.String r12, androidx.compose.runtime.Composer r13, int r14) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lb
            java.lang.String r0 = "androidx.compose.animation.core.createChildTransitionInternal (Transition.kt:1780)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0)
        Lb:
            r0 = r14 & 14
            r0 = r0 ^ 6
            r1 = 1
            r2 = 0
            r3 = 4
            if (r0 <= r3) goto L1a
            boolean r4 = r13.changed(r9)
            if (r4 != 0) goto L1e
        L1a:
            r4 = r14 & 6
            if (r4 != r3) goto L20
        L1e:
            r4 = r1
            goto L21
        L20:
            r4 = r2
        L21:
            java.lang.Object r5 = r13.rememberedValue()
            if (r4 != 0) goto L2f
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r5 != r4) goto L49
        L2f:
            androidx.compose.animation.core.Transition r5 = new androidx.compose.animation.core.Transition
            androidx.compose.animation.core.MutableTransitionState r4 = new androidx.compose.animation.core.MutableTransitionState
            r4.<init>(r10)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = r9.label
            java.lang.String r8 = " > "
            java.lang.String r12 = androidx.compose.animation.core.TransitionKt$$ExternalSyntheticOutline0.m(r6, r7, r8, r12)
            r5.<init>(r4, r9, r12)
            r13.updateRememberedValue(r5)
        L49:
            androidx.compose.animation.core.Transition r5 = (androidx.compose.animation.core.Transition) r5
            if (r0 <= r3) goto L53
            boolean r12 = r13.changed(r9)
            if (r12 != 0) goto L59
        L53:
            r12 = r14 & 6
            if (r12 != r3) goto L58
            goto L59
        L58:
            r1 = r2
        L59:
            boolean r12 = r13.changed(r5)
            r12 = r12 | r1
            java.lang.Object r14 = r13.rememberedValue()
            if (r12 != 0) goto L6c
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r14 != r12) goto L7b
        L6c:
            androidx.compose.animation.core.TransitionKt$$ExternalSyntheticLambda1 r14 = new androidx.compose.animation.core.TransitionKt$$ExternalSyntheticLambda1
            r14.<init>(r2)
            r14.f$0 = r9
            r14.f$1 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r13.updateRememberedValue(r14)
        L7b:
            kotlin.jvm.functions.Function1 r14 = (kotlin.jvm.functions.Function1) r14
            androidx.compose.runtime.EffectsKt.DisposableEffect(r5, r14, r13)
            boolean r9 = r9.isSeeking()
            if (r9 == 0) goto L8a
            r5.seek(r10, r11)
            goto L94
        L8a:
            r5.updateTarget$animation_core_release(r11)
            androidx.compose.runtime.ParcelableSnapshotMutableState r9 = r5.isSeeking$delegate
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            r9.setValue(r10)
        L94:
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L9d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L9d:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.TransitionKt.createChildTransitionInternal(androidx.compose.animation.core.Transition, java.lang.Object, java.lang.Object, java.lang.String, androidx.compose.runtime.Composer, int):androidx.compose.animation.core.Transition");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006f  */
    /* JADX WARN: Type inference failed for: r8v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r9v3, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.animation.core.Transition.DeferredAnimation createDeferredAnimation(androidx.compose.animation.core.Transition r5, androidx.compose.animation.core.TwoWayConverterImpl r6, java.lang.String r7, androidx.compose.runtime.Composer r8, int r9, int r10) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.TransitionKt.createDeferredAnimation(androidx.compose.animation.core.Transition, androidx.compose.animation.core.TwoWayConverterImpl, java.lang.String, androidx.compose.runtime.Composer, int, int):androidx.compose.animation.core.Transition$DeferredAnimation");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.animation.core.Transition.TransitionAnimationState createTransitionAnimation(androidx.compose.animation.core.Transition r13, java.lang.Object r14, java.lang.Object r15, androidx.compose.animation.core.FiniteAnimationSpec r16, androidx.compose.animation.core.TwoWayConverterImpl r17, androidx.compose.runtime.Composer r18, int r19) {
        /*
            r0 = r17
            r5 = r18
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Lf
            java.lang.String r1 = "androidx.compose.animation.core.createTransitionAnimation (Transition.kt:1869)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1)
        Lf:
            r1 = r19 & 14
            r7 = r1 ^ 6
            r8 = 1
            r9 = 0
            r10 = 4
            if (r7 <= r10) goto L1e
            boolean r2 = r5.changed(r13)
            if (r2 != 0) goto L22
        L1e:
            r2 = r19 & 6
            if (r2 != r10) goto L24
        L22:
            r2 = r8
            goto L25
        L24:
            r2 = r9
        L25:
            java.lang.Object r3 = r5.rememberedValue()
            if (r2 != 0) goto L36
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L34
            goto L36
        L34:
            r12 = r15
            goto L5e
        L36:
            androidx.compose.runtime.snapshots.Snapshot r2 = androidx.compose.runtime.snapshots.Snapshot.Companion.getCurrentThreadSnapshot()
            if (r2 == 0) goto L41
            kotlin.jvm.functions.Function1 r3 = r2.getReadObserver()
            goto L42
        L41:
            r3 = 0
        L42:
            androidx.compose.runtime.snapshots.Snapshot r4 = androidx.compose.runtime.snapshots.Snapshot.Companion.makeCurrentNonObservable(r2)
            androidx.compose.animation.core.Transition$TransitionAnimationState r6 = new androidx.compose.animation.core.Transition$TransitionAnimationState     // Catch: java.lang.Throwable -> Lc1
            kotlin.jvm.functions.Function1 r11 = r0.convertToVector     // Catch: java.lang.Throwable -> Lc1
            r12 = r15
            java.lang.Object r11 = r11.invoke(r15)     // Catch: java.lang.Throwable -> Lc1
            androidx.compose.animation.core.AnimationVector r11 = (androidx.compose.animation.core.AnimationVector) r11     // Catch: java.lang.Throwable -> Lc1
            r11.reset$animation_core_release()     // Catch: java.lang.Throwable -> Lc1
            r6.<init>(r14, r11, r0)     // Catch: java.lang.Throwable -> Lc1
            androidx.compose.runtime.snapshots.Snapshot.Companion.restoreNonObservable(r2, r4, r3)
            r5.updateRememberedValue(r6)
            r3 = r6
        L5e:
            androidx.compose.animation.core.Transition$TransitionAnimationState r3 = (androidx.compose.animation.core.Transition.TransitionAnimationState) r3
            int r0 = r19 >> 3
            r0 = r0 & 8
            int r2 = r0 << 6
            r1 = r1 | r2
            int r2 = r19 << 3
            r4 = r2 & 896(0x380, float:1.256E-42)
            r1 = r1 | r4
            int r0 = r0 << 9
            r0 = r0 | r1
            r1 = r2 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r1
            r1 = 57344(0xe000, float:8.0356E-41)
            r1 = r1 & r2
            r6 = r0 | r1
            r0 = r13
            r2 = r14
            r4 = r16
            r1 = r3
            r3 = r12
            UpdateInitialAndTargetValues(r0, r1, r2, r3, r4, r5, r6)
            if (r7 <= r10) goto L89
            boolean r2 = r5.changed(r13)
            if (r2 != 0) goto L8f
        L89:
            r2 = r19 & 6
            if (r2 != r10) goto L8e
            goto L8f
        L8e:
            r8 = r9
        L8f:
            boolean r2 = r5.changed(r1)
            r2 = r2 | r8
            java.lang.Object r3 = r5.rememberedValue()
            if (r2 != 0) goto La2
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto Lb2
        La2:
            androidx.compose.animation.core.TransitionKt$$ExternalSyntheticLambda1 r3 = new androidx.compose.animation.core.TransitionKt$$ExternalSyntheticLambda1
            r2 = 2
            r3.<init>(r2)
            r3.f$0 = r13
            r3.f$1 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r3)
        Lb2:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.runtime.EffectsKt.DisposableEffect(r1, r3, r5)
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto Lc0
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lc0:
            return r1
        Lc1:
            r0 = move-exception
            r13 = r0
            androidx.compose.runtime.snapshots.Snapshot.Companion.restoreNonObservable(r2, r4, r3)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.TransitionKt.createTransitionAnimation(androidx.compose.animation.core.Transition, java.lang.Object, java.lang.Object, androidx.compose.animation.core.FiniteAnimationSpec, androidx.compose.animation.core.TwoWayConverterImpl, androidx.compose.runtime.Composer, int):androidx.compose.animation.core.Transition$TransitionAnimationState");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.animation.core.Transition rememberTransition(androidx.compose.animation.core.MutableTransitionState r5, java.lang.String r6, androidx.compose.runtime.Composer r7, int r8, int r9) {
        /*
            r9 = r9 & 2
            r0 = 0
            if (r9 == 0) goto L6
            r6 = r0
        L6:
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L11
            java.lang.String r9 = "androidx.compose.animation.core.rememberTransition (Transition.kt:804)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r9)
        L11:
            r9 = r8 & 14
            r9 = r9 ^ 6
            r1 = 1
            r2 = 4
            r3 = 0
            if (r9 <= r2) goto L20
            boolean r9 = r7.changed(r5)
            if (r9 != 0) goto L24
        L20:
            r8 = r8 & 6
            if (r8 != r2) goto L26
        L24:
            r8 = r1
            goto L27
        L26:
            r8 = r3
        L27:
            java.lang.Object r9 = r7.rememberedValue()
            if (r8 != 0) goto L35
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r9 != r8) goto L51
        L35:
            androidx.compose.runtime.snapshots.Snapshot r8 = androidx.compose.runtime.snapshots.Snapshot.Companion.getCurrentThreadSnapshot()
            if (r8 == 0) goto L40
            kotlin.jvm.functions.Function1 r9 = r8.getReadObserver()
            goto L41
        L40:
            r9 = r0
        L41:
            androidx.compose.runtime.snapshots.Snapshot r2 = androidx.compose.runtime.snapshots.Snapshot.Companion.makeCurrentNonObservable(r8)
            androidx.compose.animation.core.Transition r4 = new androidx.compose.animation.core.Transition     // Catch: java.lang.Throwable -> L93
            r4.<init>(r5, r0, r6)     // Catch: java.lang.Throwable -> L93
            androidx.compose.runtime.snapshots.Snapshot.Companion.restoreNonObservable(r8, r2, r9)
            r7.updateRememberedValue(r4)
            r9 = r4
        L51:
            androidx.compose.animation.core.Transition r9 = (androidx.compose.animation.core.Transition) r9
            r6 = -1357127072(0xffffffffaf1be260, float:-1.4177592E-10)
            r7.startReplaceGroup(r6)
            androidx.compose.runtime.ParcelableSnapshotMutableState r5 = r5.targetState$delegate
            java.lang.Object r5 = r5.getValue()
            r9.animateTo$animation_core_release(r5, r7, r3)
            r7.endReplaceGroup()
            boolean r5 = r7.changed(r9)
            java.lang.Object r6 = r7.rememberedValue()
            if (r5 != 0) goto L77
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L84
        L77:
            androidx.compose.animation.core.TransitionKt$$ExternalSyntheticLambda4 r6 = new androidx.compose.animation.core.TransitionKt$$ExternalSyntheticLambda4
            r6.<init>(r1)
            r6.f$0 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r6)
        L84:
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            androidx.compose.runtime.EffectsKt.DisposableEffect(r9, r6, r7)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L92
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L92:
            return r9
        L93:
            r5 = move-exception
            androidx.compose.runtime.snapshots.Snapshot.Companion.restoreNonObservable(r8, r2, r9)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.TransitionKt.rememberTransition(androidx.compose.animation.core.MutableTransitionState, java.lang.String, androidx.compose.runtime.Composer, int, int):androidx.compose.animation.core.Transition");
    }

    public static final Transition updateTransition(Object obj, String str, Composer composer, int i, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.animation.core.updateTransition (Transition.kt:87)");
        }
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = new Transition(new MutableTransitionState(obj), null, str);
            composer.updateRememberedValue(objRememberedValue);
        }
        Transition transition = (Transition) objRememberedValue;
        transition.animateTo$animation_core_release(obj, composer, (i & 8) | 48 | (i & 14));
        Object objRememberedValue2 = composer.rememberedValue();
        Object obj2 = objRememberedValue2;
        if (objRememberedValue2 == companion.getEmpty()) {
            TransitionKt$$ExternalSyntheticLambda4 transitionKt$$ExternalSyntheticLambda4 = new TransitionKt$$ExternalSyntheticLambda4(0);
            transitionKt$$ExternalSyntheticLambda4.f$0 = transition;
            VarHandle.storeStoreFence();
            composer.updateRememberedValue(transitionKt$$ExternalSyntheticLambda4);
            obj2 = transitionKt$$ExternalSyntheticLambda4;
        }
        EffectsKt.DisposableEffect(transition, (Function1) obj2, composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return transition;
    }

    public static final Transition updateTransition(MutableTransitionState mutableTransitionState, String str, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.animation.core.updateTransition (Transition.kt:863)");
        }
        Transition transitionRememberTransition = rememberTransition(mutableTransitionState, str, composer, i & 126, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return transitionRememberTransition;
    }
}
