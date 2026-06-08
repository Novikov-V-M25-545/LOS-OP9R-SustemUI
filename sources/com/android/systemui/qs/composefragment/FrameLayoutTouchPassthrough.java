package com.android.systemui.qs.composefragment;

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferImpl;
import com.android.systemui.qs.composefragment.ui.NotificationScrimClipParams;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.util.kotlin.WithPrev;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FrameLayoutTouchPassthrough extends FrameLayout {
    public StateFlowImpl _clipData;
    public CoroutineDispatcher backgroundDispatcher;
    public QSFragmentCompose$onCreateView$canScrollQs$1 canScrollQs;
    public Path currentClippingPath;
    public boolean dirtyClipData;
    public float downX;
    public float downY;
    public Function0 emitMotionEventForFalsing;
    public QSFragmentCompose$$ExternalSyntheticLambda0 isInBottomReservedArea;
    public Configuration lastConfig;
    public TableLogBuffer logBuffer;
    public boolean preventingIntercept;
    public boolean qsVisible;
    public int touchSlop;

    /* JADX INFO: renamed from: com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02551 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ FrameLayoutTouchPassthrough this$0;

            /* JADX INFO: renamed from: com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C02561 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ FrameLayoutTouchPassthrough this$0;

                /* JADX INFO: renamed from: com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C02571 implements FlowCollector {
                    public /* synthetic */ FrameLayoutTouchPassthrough this$0;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        WithPrev withPrev = (WithPrev) obj;
                        Pair pair = (Pair) withPrev.previousValue;
                        Pair pair2 = (Pair) withPrev.newValue;
                        FrameLayoutTouchPassthrough frameLayoutTouchPassthrough = this.this$0;
                        ((TableLogBufferImpl) frameLayoutTouchPassthrough.logBuffer).logDiffs("params", (Diffable) pair.getSecond(), (Diffable) pair2.getSecond());
                        if (((Boolean) pair.getFirst()).booleanValue() != ((Boolean) pair2.getFirst()).booleanValue()) {
                            ((TableLogBufferImpl) frameLayoutTouchPassthrough.logBuffer).logChange("", "enabled", ((Boolean) pair2.getFirst()).booleanValue(), false);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02561(FrameLayoutTouchPassthrough frameLayoutTouchPassthrough, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = frameLayoutTouchPassthrough;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C02561(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C02561) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        SafeFlow safeFlowPairwise = FlowKt.pairwise(this.this$0._clipData, new Pair(Boolean.FALSE, new NotificationScrimClipParams()));
                        FrameLayoutTouchPassthrough frameLayoutTouchPassthrough = this.this$0;
                        C02571 c02571 = new C02571();
                        c02571.this$0 = frameLayoutTouchPassthrough;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (safeFlowPairwise.collect(c02571, this) == coroutineSingletons) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02551(FrameLayoutTouchPassthrough frameLayoutTouchPassthrough, Continuation continuation) {
                super(2, continuation);
                this.this$0 = frameLayoutTouchPassthrough;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C02551 c02551 = new C02551(this.this$0, continuation);
                c02551.L$0 = obj;
                return c02551;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C02551 c02551 = (C02551) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c02551.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                FrameLayoutTouchPassthrough frameLayoutTouchPassthrough = this.this$0;
                CoroutineTracingKt.launchTraced$default(coroutineScope, "FrameLayoutTouchPassthrough.logs", frameLayoutTouchPassthrough.backgroundDispatcher, null, new C02561(frameLayoutTouchPassthrough, null), 4);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = FrameLayoutTouchPassthrough.this.new AnonymousClass1((Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.STARTED;
                C02551 c02551 = new C02551(FrameLayoutTouchPassthrough.this, null);
                this.L$0 = null;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c02551, this) == coroutineSingletons) {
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

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchConfigurationChanged(Configuration configuration) {
        if (this.lastConfig.updateFrom(configuration) != 0) {
            super.dispatchConfigurationChanged(configuration);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.dirtyClipData) {
            this.dirtyClipData = false;
            this.currentClippingPath.rewind();
            Pair pair = (Pair) this._clipData.getValue();
            boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
            NotificationScrimClipParams notificationScrimClipParams = (NotificationScrimClipParams) pair.component2();
            if (zBooleanValue) {
                int width = getWidth() + notificationScrimClipParams.rightInset;
                int i = -notificationScrimClipParams.leftInset;
                int i2 = notificationScrimClipParams.top;
                int i3 = notificationScrimClipParams.bottom;
                float f = notificationScrimClipParams.radius;
                this.currentClippingPath.addRoundRect(i, i2, width, i3, f, f, Path.Direction.CW);
            }
        }
        if (!this.currentClippingPath.isEmpty()) {
            canvas.translate(0.0f, -getTranslationY());
            canvas.clipOutPath(this.currentClippingPath);
            canvas.translate(0.0f, getTranslationY());
        }
        if (this.qsVisible) {
            super.dispatchDraw(canvas);
        }
    }

    public final boolean isTransformedTouchPointInView(float f, float f2, View view, PointF pointF) {
        if ((!((Boolean) ((Pair) this._clipData.getValue()).getFirst()).booleanValue() || getTranslationY() + f2 <= ((NotificationScrimClipParams) ((Pair) this._clipData.getValue()).getSecond()).top) && !((Boolean) this.isInBottomReservedArea.invoke(Float.valueOf(f), Float.valueOf(f2))).booleanValue()) {
            return super.isTransformedTouchPointInView(f, f2, view, pointF);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.preventingIntercept = false;
            if (this.canScrollQs.forward()) {
                this.preventingIntercept = true;
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
            this.downY = motionEvent.getY();
            this.downX = motionEvent.getX();
        } else if (actionMasked == 2) {
            float y = motionEvent.getY();
            float x = motionEvent.getX();
            float f = y - this.downY;
            float f2 = x - this.downX;
            boolean z = f < ((float) (-this.touchSlop)) && !this.canScrollQs.forward();
            boolean z2 = Math.abs(f2) < Math.abs(f);
            if (z && z2) {
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r4) {
        /*
            r3 = this;
            int r0 = r4.getActionMasked()
            r1 = 1
            if (r0 == 0) goto L16
            if (r0 == r1) goto La
            goto L52
        La:
            boolean r0 = r3.preventingIntercept
            if (r0 == 0) goto L52
            kotlin.jvm.functions.Function0 r0 = r3.emitMotionEventForFalsing
            com.android.systemui.qs.composefragment.QSFragmentCompose$onCreateView$frame$1 r0 = (com.android.systemui.qs.composefragment.QSFragmentCompose$onCreateView$frame$1) r0
            r0.invoke()
            goto L52
        L16:
            r0 = 0
            r3.preventingIntercept = r0
            com.android.systemui.qs.composefragment.QSFragmentCompose$onCreateView$canScrollQs$1 r2 = r3.canScrollQs
            boolean r2 = r2.forward()
            if (r2 == 0) goto L2d
            r3.preventingIntercept = r1
            android.view.ViewParent r0 = r3.getParent()
            if (r0 == 0) goto L52
            r0.requestDisallowInterceptTouchEvent(r1)
            goto L52
        L2d:
            com.android.systemui.qs.composefragment.QSFragmentCompose$onCreateView$canScrollQs$1 r1 = r3.canScrollQs
            com.android.systemui.qs.composefragment.QSFragmentCompose r1 = r1.this$0
            androidx.compose.foundation.ScrollState r2 = r1.scrollState
            boolean r2 = r2.getCanScrollBackward()
            if (r2 == 0) goto L4c
            com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel r2 = r1.viewModel
            if (r2 != 0) goto L3e
            r2 = 0
        L3e:
            androidx.compose.runtime.DerivedSnapshotState r2 = r2.isQsFullyExpanded$delegate
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L52
        L4c:
            boolean r1 = r1.isCustomizing()
            if (r1 == 0) goto L57
        L52:
            boolean r3 = super.onTouchEvent(r4)
            return r3
        L57:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
