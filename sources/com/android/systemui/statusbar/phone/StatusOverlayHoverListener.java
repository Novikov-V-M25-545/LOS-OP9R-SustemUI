package com.android.systemui.statusbar.phone;

import android.content.res.Resources;
import android.graphics.drawable.PaintDrawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusOverlayHoverListener implements View.OnHoverListener {
    public final int bottomHoverMargin;
    public int bottomHoverMarginInPx;
    public float cornerRadius;
    public int darkColor;
    public HoverTheme lastTheme;
    public int leftHoverMarginInPx;
    public int lightColor;
    public final Resources resources;
    public int rightHoverMarginInPx;
    public final Flow themeFlow;
    public final int topHoverMargin;
    public int topHoverMarginInPx;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.StatusOverlayHoverListener$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ ConfigurationController $configurationController;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ StatusOverlayHoverListener this$0;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.StatusOverlayHoverListener$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03911 extends SuspendLambda implements Function2 {
            final /* synthetic */ LifecycleOwner $$this$repeatWhenAttached;
            final /* synthetic */ ConfigurationController $configurationController;
            Object L$0;
            int label;
            final /* synthetic */ StatusOverlayHoverListener this$0;

            /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.StatusOverlayHoverListener$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C03921 extends SuspendLambda implements Function2 {
                final /* synthetic */ ConfigurationController $configurationController;
                final /* synthetic */ StatusOverlayHoverListener$1$1$configurationListener$1 $configurationListener;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03921(ConfigurationController configurationController, StatusOverlayHoverListener$1$1$configurationListener$1 statusOverlayHoverListener$1$1$configurationListener$1, Continuation continuation) {
                    super(2, continuation);
                    this.$configurationController = configurationController;
                    this.$configurationListener = statusOverlayHoverListener$1$1$configurationListener$1;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C03921(this.$configurationController, this.$configurationListener, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    C03921 c03921 = (C03921) create((CoroutineScope) obj, (Continuation) obj2);
                    Unit unit = Unit.INSTANCE;
                    c03921.invokeSuspend(unit);
                    return unit;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.$configurationController.addCallback(this.$configurationListener);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03911(LifecycleOwner lifecycleOwner, ConfigurationController configurationController, StatusOverlayHoverListener statusOverlayHoverListener, Continuation continuation) {
                super(2, continuation);
                this.$$this$repeatWhenAttached = lifecycleOwner;
                this.$configurationController = configurationController;
                this.this$0 = statusOverlayHoverListener;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03911(this.$$this$repeatWhenAttached, this.$configurationController, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03911) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                StatusOverlayHoverListener$1$1$configurationListener$1 statusOverlayHoverListener$1$1$configurationListener$1;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StatusOverlayHoverListener statusOverlayHoverListener = this.this$0;
                    StatusOverlayHoverListener$1$1$configurationListener$1 statusOverlayHoverListener$1$1$configurationListener$12 = new StatusOverlayHoverListener$1$1$configurationListener$1();
                    statusOverlayHoverListener$1$1$configurationListener$12.this$0 = statusOverlayHoverListener;
                    VarHandle.storeStoreFence();
                    LifecycleOwner lifecycleOwner = this.$$this$repeatWhenAttached;
                    Lifecycle.State state = Lifecycle.State.CREATED;
                    C03921 c03921 = new C03921(this.$configurationController, statusOverlayHoverListener$1$1$configurationListener$12, null);
                    this.L$0 = statusOverlayHoverListener$1$1$configurationListener$12;
                    this.label = 1;
                    if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c03921, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    statusOverlayHoverListener$1$1$configurationListener$1 = statusOverlayHoverListener$1$1$configurationListener$12;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    statusOverlayHoverListener$1$1$configurationListener$1 = (StatusOverlayHoverListener$1$1$configurationListener$1) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                this.$configurationController.removeCallback(statusOverlayHoverListener$1$1$configurationListener$1);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.StatusOverlayHoverListener$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ StatusOverlayHoverListener this$0;

            /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.StatusOverlayHoverListener$1$2$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C03931 implements FlowCollector {
                public /* synthetic */ StatusOverlayHoverListener this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    this.this$0.lastTheme = (HoverTheme) obj;
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(StatusOverlayHoverListener statusOverlayHoverListener, Continuation continuation) {
                super(2, continuation);
                this.this$0 = statusOverlayHoverListener;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StatusOverlayHoverListener statusOverlayHoverListener = this.this$0;
                    Flow flow = statusOverlayHoverListener.themeFlow;
                    C03931 c03931 = new C03931();
                    c03931.this$0 = statusOverlayHoverListener;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flow.collect(c03931, this) == coroutineSingletons) {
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
        public AnonymousClass1(ConfigurationController configurationController, StatusOverlayHoverListener statusOverlayHoverListener, Continuation continuation) {
            super(3, continuation);
            this.$configurationController = configurationController;
            this.this$0 = statusOverlayHoverListener;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$configurationController, this.this$0, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, null, new C03911(lifecycleOwner, this.$configurationController, this.this$0, null), 7);
            CoroutineTracingKt.launchTraced$default(LifecycleKt.getCoroutineScope(lifecycleOwner.getLifecycle()), null, null, null, new AnonymousClass2(this.this$0, null), 7);
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ StatusOverlayHoverListener(View view, ConfigurationController configurationController, Resources resources, Flow flow) {
        this(view, configurationController, resources, flow, 0, 0);
    }

    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 9) {
            if (motionEvent.getAction() != 10) {
                return true;
            }
            view.getOverlay().clear();
            return true;
        }
        PaintDrawable paintDrawable = new PaintDrawable(this.lastTheme == HoverTheme.LIGHT ? this.lightColor : this.darkColor);
        paintDrawable.setCornerRadius(this.cornerRadius);
        paintDrawable.setBounds(this.leftHoverMarginInPx, this.topHoverMarginInPx, view.getWidth() - this.rightHoverMarginInPx, view.getHeight() - this.bottomHoverMarginInPx);
        view.getOverlay().add(paintDrawable);
        return true;
    }

    public final void updateResources() {
        this.lightColor = this.resources.getColor(R.color.status_bar_icons_hover_color_light);
        this.darkColor = this.resources.getColor(R.color.status_bar_icons_hover_color_dark);
        this.cornerRadius = this.resources.getDimension(R.dimen.status_icons_hover_state_background_radius);
        float f = 0;
        this.leftHoverMarginInPx = (int) TypedValue.applyDimension(1, f, this.resources.getDisplayMetrics());
        this.rightHoverMarginInPx = (int) TypedValue.applyDimension(1, f, this.resources.getDisplayMetrics());
        this.topHoverMarginInPx = (int) TypedValue.applyDimension(1, this.topHoverMargin, this.resources.getDisplayMetrics());
        this.bottomHoverMarginInPx = (int) TypedValue.applyDimension(1, this.bottomHoverMargin, this.resources.getDisplayMetrics());
    }

    public StatusOverlayHoverListener(View view, ConfigurationController configurationController, Resources resources, Flow flow, int i, int i2) {
        this.resources = resources;
        this.themeFlow = flow;
        this.topHoverMargin = i;
        this.bottomHoverMargin = i2;
        this.lastTheme = HoverTheme.LIGHT;
        RepeatWhenAttachedKt.repeatWhenAttached$default(view, null, new AnonymousClass1(configurationController, this, null), 3);
        updateResources();
    }
}
