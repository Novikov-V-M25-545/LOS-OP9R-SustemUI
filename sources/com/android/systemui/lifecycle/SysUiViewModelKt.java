package com.android.systemui.lifecycle;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.app.tracing.coroutines.DebugSysProps;
import com.android.app.tracing.coroutines.TraceContextElementKt;
import com.android.app.tracing.coroutines.TraceStorage;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SysUiViewModelKt {
    public static final StaticProvidableCompositionLocal LocalCoroutineContext = new StaticProvidableCompositionLocal(new SysUiViewModelKt$$ExternalSyntheticLambda0());

    /* JADX INFO: renamed from: com.android.systemui.lifecycle.SysUiViewModelKt$viewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            SysUiViewModelKt.viewModel(null, null, null, null, null, this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.lifecycle.SysUiViewModelKt$viewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function3 $block;
        final /* synthetic */ Function0 $factory;
        final /* synthetic */ String $traceName;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.lifecycle.SysUiViewModelKt$viewModel$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ Object $instance;
            final /* synthetic */ String $traceName;
            int I$0;
            int I$1;
            int I$2;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(String str, Object obj, Continuation continuation) {
                super(2, continuation);
                this.$traceName = str;
                this.$instance = obj;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$traceName, this.$instance, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                TraceStorage traceStorage;
                TraceStorage traceStorage2;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        throw new KotlinNothingValueException();
                    }
                    ResultKt.throwOnFailure(obj);
                    String str = this.$traceName;
                    Object obj2 = this.$instance;
                    if (DebugSysProps.coroutineTracingEnabled && (traceStorage2 = (TraceStorage) TraceContextElementKt.traceThreadLocal.get()) != null) {
                        traceStorage2.beginCoroutineTrace(str);
                    }
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.I$2 = 0;
                    this.label = 1;
                    ((Activatable) obj2).activate(this);
                    return coroutineSingletons;
                } catch (Throwable th) {
                    if (DebugSysProps.coroutineTracingEnabled && (traceStorage = (TraceStorage) TraceContextElementKt.traceThreadLocal.get()) != null) {
                        traceStorage.endCoroutineTrace();
                    }
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function0 function0, Function3 function3, String str, Continuation continuation) {
            super(2, continuation);
            this.$factory = function0;
            this.$block = function3;
            this.$traceName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$factory, this.$block, this.$traceName, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Object objInvoke = this.$factory.invoke();
                if (objInvoke instanceof Activatable) {
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(this.$traceName, objInvoke, null), 7);
                }
                Function3 function3 = this.$block;
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (function3.invoke(coroutineScope, objInvoke, this) == coroutineSingletons) {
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

    public static final Object rememberViewModel(String str, Object obj, Function0 function0, Composer composer, int i, int i2) {
        if ((i2 & 2) != 0) {
            obj = Unit.INSTANCE;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.lifecycle.rememberViewModel (SysUiViewModel.kt:54)");
        }
        boolean zChanged = composer.changed(obj);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = function0.invoke();
            composer.updateRememberedValue(objRememberedValue);
        }
        if (objRememberedValue instanceof Activatable) {
            composer.startReplaceGroup(1641441342);
            boolean zChangedInstance = ((((i & 14) ^ 6) > 4 && composer.changed(str)) || (i & 6) == 4) | composer.changedInstance(objRememberedValue);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new SysUiViewModelKt$rememberViewModel$1$1(str, objRememberedValue, null);
                composer.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(composer, objRememberedValue, (Function2) objRememberedValue2);
        } else {
            composer.startReplaceGroup(1638851137);
        }
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return objRememberedValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void viewModel(android.view.View r4, java.lang.String r5, com.android.systemui.lifecycle.WindowLifecycleState r6, kotlin.jvm.functions.Function0 r7, kotlin.jvm.functions.Function3 r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            boolean r0 = r9 instanceof com.android.systemui.lifecycle.SysUiViewModelKt.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.lifecycle.SysUiViewModelKt$viewModel$1 r0 = (com.android.systemui.lifecycle.SysUiViewModelKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.lifecycle.SysUiViewModelKt$viewModel$1 r0 = new com.android.systemui.lifecycle.SysUiViewModelKt$viewModel$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L44
            if (r1 == r2) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            java.lang.Object r4 = r0.L$4
            kotlin.jvm.functions.Function3 r4 = (kotlin.jvm.functions.Function3) r4
            java.lang.Object r4 = r0.L$3
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            java.lang.Object r4 = r0.L$2
            com.android.systemui.lifecycle.WindowLifecycleState r4 = (com.android.systemui.lifecycle.WindowLifecycleState) r4
            java.lang.Object r4 = r0.L$1
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r4 = r0.L$0
            android.view.View r4 = (android.view.View) r4
            kotlin.KotlinNothingValueException r4 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r9)
            throw r4
        L44:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.lifecycle.SysUiViewModelKt$viewModel$2 r9 = new com.android.systemui.lifecycle.SysUiViewModelKt$viewModel$2
            r1 = 0
            r9.<init>(r7, r8, r5, r1)
            r0.L$0 = r1
            r0.L$1 = r1
            r0.L$2 = r1
            r0.L$3 = r1
            r0.L$4 = r1
            r0.label = r2
            com.android.systemui.lifecycle.RepeatWhenAttachedKt.repeatOnWindowLifecycle(r4, r6, r9, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.lifecycle.SysUiViewModelKt.viewModel(android.view.View, java.lang.String, com.android.systemui.lifecycle.WindowLifecycleState, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, kotlin.coroutines.jvm.internal.ContinuationImpl):void");
    }
}
