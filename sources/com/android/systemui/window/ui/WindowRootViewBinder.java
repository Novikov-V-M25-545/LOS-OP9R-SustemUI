package com.android.systemui.window.ui;

import android.app.ActivityManager;
import android.os.SystemProperties;
import android.os.Trace;
import android.util.Log;
import android.view.Choreographer;
import android.view.CrossWindowBlurListeners;
import android.view.View;
import android.view.ViewRootImpl;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import com.android.app.tracing.TrackGroupUtils;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.lifecycle.SysUiViewModelKt;
import com.android.systemui.lifecycle.WindowLifecycleState;
import com.android.systemui.scene.ui.view.WindowRootView;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.statusbar.BlurUtils;
import com.android.systemui.window.ui.viewmodel.WindowRootViewModel;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WindowRootViewBinder {

    /* JADX INFO: renamed from: com.android.systemui.window.ui.WindowRootViewBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ BlurUtils $blurUtils;
        final /* synthetic */ Choreographer $choreographer;
        final /* synthetic */ WindowRootView $view;
        final /* synthetic */ WindowRootViewModel.Factory $viewModelFactory;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.window.ui.WindowRootViewBinder$bind$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function3 {
            final /* synthetic */ BlurUtils $blurUtils;
            final /* synthetic */ Choreographer $choreographer;
            final /* synthetic */ WindowRootView $view;
            private /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.window.ui.WindowRootViewBinder$bind$1$2$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C05031 extends SuspendLambda implements Function2 {
                final /* synthetic */ BlurUtils $blurUtils;
                final /* synthetic */ WindowRootView $view;
                final /* synthetic */ WindowRootViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.window.ui.WindowRootViewBinder$bind$1$2$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C05041 implements FlowCollector {
                    public /* synthetic */ BlurUtils $blurUtils;
                    public /* synthetic */ WindowRootView $view;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        BlurUtils blurUtils = this.$blurUtils;
                        View rootView = this.$view.getRootView();
                        ViewRootImpl viewRootImpl = rootView != null ? rootView.getViewRootImpl() : null;
                        String str = BlurUtils.SET_PERSISTENT_EARLY_WAKEUP_TRACE_NAME;
                        blurUtils.persistentEarlyWakeupRequired = zBooleanValue;
                        if (viewRootImpl != null && blurUtils.supportsBlursOnWindows()) {
                            if (blurUtils.persistentEarlyWakeupRequired) {
                                if (!blurUtils.earlyWakeupEnabled) {
                                    Trace.instantForTrack(4096L, "BlurUtils", "setPersistentEarlyWakeup earlyWakeupStart");
                                    blurUtils.immediateEarlyWakeupStart(str);
                                }
                            } else if (blurUtils.earlyWakeupEnabled) {
                                int i = blurUtils.lastAppliedBlur;
                                if (i > 0) {
                                    Log.w("BlurUtils", "resetEarlyWakeup invoked when lastAppliedBlur " + i + " is non-zero, this means that the early wakeup signal was reset while blur was still active");
                                }
                                Trace.instantForTrack(4096L, "BlurUtils", "setPersistentEarlyWakeup earlyWakeupEnd");
                                blurUtils.earlyWakeupInfo.trace = str;
                                Trace.asyncTraceForTrackEnd(4096L, "BlurUtils", 0);
                                Trace.instantForTrack(4096L, "BlurUtils", "immediateEarlyWakeupEnd");
                                blurUtils.createTransaction().setEarlyWakeupEnd(blurUtils.earlyWakeupInfo).apply();
                                blurUtils.earlyWakeupEnabled = false;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C05031(WindowRootViewModel windowRootViewModel, BlurUtils blurUtils, WindowRootView windowRootView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = windowRootViewModel;
                    this.$blurUtils = blurUtils;
                    this.$view = windowRootView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C05031(this.$viewModel, this.$blurUtils, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C05031) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1 = this.$viewModel.isPersistentEarlyWakeupRequired;
                        BlurUtils blurUtils = this.$blurUtils;
                        WindowRootView windowRootView = this.$view;
                        C05041 c05041 = new C05041();
                        c05041.$blurUtils = blurUtils;
                        c05041.$view = windowRootView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowKt__TransformKt$onEach$$inlined$unsafeTransform$1.collect(c05041, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.window.ui.WindowRootViewBinder$bind$1$2$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C05052 extends SuspendLambda implements Function2 {
                final /* synthetic */ BlurUtils $blurUtils;
                final /* synthetic */ Choreographer $choreographer;
                final /* synthetic */ WindowRootView $view;
                final /* synthetic */ WindowRootViewModel $viewModel;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.window.ui.WindowRootViewBinder$bind$1$2$2$3, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function4 {
                    public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

                    public AnonymousClass3() {
                        super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        float fFloatValue = ((Number) obj).floatValue();
                        float fFloatValue2 = ((Number) obj2).floatValue();
                        Boolean bool = (Boolean) obj3;
                        bool.booleanValue();
                        return new Triple(new Float(fFloatValue), new Float(fFloatValue2), bool);
                    }
                }

                /* JADX INFO: renamed from: com.android.systemui.window.ui.WindowRootViewBinder$bind$1$2$2$5, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class AnonymousClass5 implements FlowCollector {
                    public /* synthetic */ BlurUtils $blurUtils;
                    public /* synthetic */ Choreographer $choreographer;
                    public /* synthetic */ Ref$BooleanRef $lastScheduleSurfaceOpaqueness;
                    public /* synthetic */ Ref$IntRef $lastScheduledBlurRadius;
                    public /* synthetic */ Ref$FloatRef $lastScheduledBlurScale;
                    public /* synthetic */ WindowRootViewBinder$bind$1$2$2$newFrameCallback$1 $newFrameCallback;
                    public /* synthetic */ Ref$BooleanRef $wasUpdateScheduledForThisFrame;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        Triple triple = (Triple) obj;
                        Ref$BooleanRef ref$BooleanRef = this.$lastScheduleSurfaceOpaqueness;
                        Ref$FloatRef ref$FloatRef = this.$lastScheduledBlurScale;
                        Ref$IntRef ref$IntRef = this.$lastScheduledBlurRadius;
                        float fFloatValue = ((Number) triple.component1()).floatValue();
                        float fFloatValue2 = ((Number) triple.component2()).floatValue();
                        boolean zBooleanValue = ((Boolean) triple.component3()).booleanValue();
                        int i = (int) fFloatValue;
                        Ref$BooleanRef ref$BooleanRef2 = this.$wasUpdateScheduledForThisFrame;
                        boolean z = ref$BooleanRef2.element;
                        Unit unit = Unit.INSTANCE;
                        if (z) {
                            if (ref$IntRef.element != i || ref$FloatRef.element != fFloatValue2) {
                                Log.w("WindowRootViewBinder", "Multiple blur values emitted in the same frame");
                            }
                            ref$IntRef.element = i;
                            ref$FloatRef.element = fFloatValue2;
                            ref$BooleanRef.element = zBooleanValue;
                            return unit;
                        }
                        Trace.traceCounter(4096L, TrackGroupUtils.trackGroup("windowBlur", "preparedBlurRadius"), (int) (fFloatValue * 100));
                        ref$IntRef.element = i;
                        ref$BooleanRef.element = zBooleanValue;
                        ref$BooleanRef2.element = true;
                        BlurUtils blurUtils = this.$blurUtils;
                        if ((blurUtils.supportsBlursOnWindows() || (CrossWindowBlurListeners.CROSS_WINDOW_BLUR_SUPPORTED && ActivityManager.isHighEndGfx() && !SystemProperties.getBoolean("persist.sysui.disableBlur", false) && blurUtils.lastAppliedBlur > 0 && i == 0)) && !blurUtils.earlyWakeupEnabled && blurUtils.lastAppliedBlur == 0 && i != 0) {
                            blurUtils.immediateEarlyWakeupStart(BlurUtils.PREPARE_BLUR_TRACE_NAME);
                        }
                        this.$choreographer.postFrameCallback(this.$newFrameCallback);
                        return unit;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C05052(WindowRootViewModel windowRootViewModel, BlurUtils blurUtils, WindowRootView windowRootView, Choreographer choreographer, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = windowRootViewModel;
                    this.$blurUtils = blurUtils;
                    this.$view = windowRootView;
                    this.$choreographer = choreographer;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C05052(this.$viewModel, this.$blurUtils, this.$view, this.$choreographer, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C05052) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    Unit unit = Unit.INSTANCE;
                    if (i != 0) {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    }
                    ResultKt.throwOnFailure(obj);
                    Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                    Ref$IntRef ref$IntRef = new Ref$IntRef();
                    Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
                    ref$FloatRef.element = 1.0f;
                    Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
                    BlurUtils blurUtils = this.$blurUtils;
                    WindowRootView windowRootView = this.$view;
                    WindowRootViewModel windowRootViewModel = this.$viewModel;
                    WindowRootViewBinder$bind$1$2$2$newFrameCallback$1 windowRootViewBinder$bind$1$2$2$newFrameCallback$1 = new WindowRootViewBinder$bind$1$2$2$newFrameCallback$1();
                    windowRootViewBinder$bind$1$2$2$newFrameCallback$1.$wasUpdateScheduledForThisFrame = ref$BooleanRef;
                    windowRootViewBinder$bind$1$2$2$newFrameCallback$1.$lastScheduledBlurRadius = ref$IntRef;
                    windowRootViewBinder$bind$1$2$2$newFrameCallback$1.$lastScheduledBlurScale = ref$FloatRef;
                    windowRootViewBinder$bind$1$2$2$newFrameCallback$1.$blurUtils = blurUtils;
                    windowRootViewBinder$bind$1$2$2$newFrameCallback$1.$view = windowRootView;
                    windowRootViewBinder$bind$1$2$2$newFrameCallback$1.$lastScheduleSurfaceOpaqueness = ref$BooleanRef2;
                    windowRootViewBinder$bind$1$2$2$newFrameCallback$1.$viewModel = windowRootViewModel;
                    VarHandle.storeStoreFence();
                    FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(windowRootViewModel.blurRadius, windowRootViewModel.blurScale, windowRootViewModel.isSurfaceOpaque, AnonymousClass3.INSTANCE);
                    BlurUtils blurUtils2 = this.$blurUtils;
                    Choreographer choreographer = this.$choreographer;
                    AnonymousClass5 anonymousClass5 = new AnonymousClass5();
                    anonymousClass5.$wasUpdateScheduledForThisFrame = ref$BooleanRef;
                    anonymousClass5.$lastScheduledBlurRadius = ref$IntRef;
                    anonymousClass5.$lastScheduledBlurScale = ref$FloatRef;
                    anonymousClass5.$lastScheduleSurfaceOpaqueness = ref$BooleanRef2;
                    anonymousClass5.$blurUtils = blurUtils2;
                    anonymousClass5.$choreographer = choreographer;
                    anonymousClass5.$newFrameCallback = windowRootViewBinder$bind$1$2$2$newFrameCallback$1;
                    VarHandle.storeStoreFence();
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 1;
                    WindowRootViewBinder$bind$1$2$2$invokeSuspend$$inlined$filter$1$2 windowRootViewBinder$bind$1$2$2$invokeSuspend$$inlined$filter$1$2 = new WindowRootViewBinder$bind$1$2$2$invokeSuspend$$inlined$filter$1$2();
                    windowRootViewBinder$bind$1$2$2$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = anonymousClass5;
                    VarHandle.storeStoreFence();
                    Object objCollect = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine.collect(windowRootViewBinder$bind$1$2$2$invokeSuspend$$inlined$filter$1$2, this);
                    if (objCollect != coroutineSingletons) {
                        objCollect = unit;
                    }
                    return objCollect == coroutineSingletons ? coroutineSingletons : unit;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(BlurUtils blurUtils, WindowRootView windowRootView, Choreographer choreographer, Continuation continuation) {
                super(3, continuation);
                this.$blurUtils = blurUtils;
                this.$view = windowRootView;
                this.$choreographer = choreographer;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$blurUtils, this.$view, this.$choreographer, (Continuation) obj3);
                anonymousClass2.L$0 = (CoroutineScope) obj;
                anonymousClass2.L$1 = (WindowRootViewModel) obj2;
                anonymousClass2.invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                WindowRootViewModel windowRootViewModel = (WindowRootViewModel) this.L$1;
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
                    Log.d("WindowRootViewBinder", "Launching coroutines that update window root view state");
                    CoroutineTracingKt.launchTraced$default(coroutineScope, "early-wakeup", null, null, new C05031(windowRootViewModel, this.$blurUtils, this.$view, null), 6);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, "WindowBlur", null, null, new C05052(windowRootViewModel, this.$blurUtils, this.$view, this.$choreographer, null), 6);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 1;
                    DelayKt.awaitCancellation(this);
                    return coroutineSingletons;
                } catch (Throwable th) {
                    Log.d("WindowRootViewBinder", "Wrapped up coroutines that update window root view state");
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(WindowRootView windowRootView, WindowRootViewModel.Factory factory, BlurUtils blurUtils, Choreographer choreographer, Continuation continuation) {
            super(3, continuation);
            this.$view = windowRootView;
            this.$viewModelFactory = factory;
            this.$blurUtils = blurUtils;
            this.$choreographer = choreographer;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            new AnonymousClass1(this.$view, this.$viewModelFactory, this.$blurUtils, this.$choreographer, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
            }
            ResultKt.throwOnFailure(obj);
            Log.d("WindowRootViewBinder", "Binding root view");
            WindowLifecycleState windowLifecycleState = WindowLifecycleState.ATTACHED;
            WindowRootView windowRootView = this.$view;
            WindowRootViewModel.Factory factory = this.$viewModelFactory;
            WindowRootViewBinder$bind$1$$ExternalSyntheticLambda0 windowRootViewBinder$bind$1$$ExternalSyntheticLambda0 = new WindowRootViewBinder$bind$1$$ExternalSyntheticLambda0();
            windowRootViewBinder$bind$1$$ExternalSyntheticLambda0.f$0 = factory;
            VarHandle.storeStoreFence();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$blurUtils, windowRootView, this.$choreographer, null);
            this.label = 1;
            SysUiViewModelKt.viewModel(windowRootView, "WindowRootViewBinder#bind", windowLifecycleState, windowRootViewBinder$bind$1$$ExternalSyntheticLambda0, anonymousClass2, this);
            return coroutineSingletons;
        }
    }

    public static void bind(NotificationShadeWindowView notificationShadeWindowView, WindowRootViewModel.Factory factory, BlurUtils blurUtils, Choreographer choreographer, CoroutineDispatcher coroutineDispatcher) {
        if (blurUtils == null || choreographer == null) {
            return;
        }
        RepeatWhenAttachedKt.repeatWhenAttached$default(notificationShadeWindowView, coroutineDispatcher, new AnonymousClass1(notificationShadeWindowView, factory, blurUtils, choreographer, null), 2);
    }
}
