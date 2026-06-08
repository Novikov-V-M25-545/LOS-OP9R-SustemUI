package androidx.compose.ui.platform;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.MutableObjectList;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.BroadcastFrameClock;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionImpl;
import androidx.compose.runtime.Latch;
import androidx.compose.runtime.MonotonicFrameClock;
import androidx.compose.runtime.NestedContentMap;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.PausableMonotonicFrameClock;
import androidx.compose.runtime.Recomposer;
import androidx.compose.runtime.Recomposer$$ExternalSyntheticLambda0;
import androidx.compose.runtime.Recomposer$$ExternalSyntheticLambda1;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.AtomicInt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.SnapshotThreadLocal;
import androidx.compose.ui.MotionDurationScale;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.customview.poolingcontainer.PoolingContainer;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.android.HandlerDispatcherKt;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractComposeView extends ViewGroup {
    public WeakReference cachedViewTreeCompositionContext;
    public WrappedComposition composition;
    public boolean creatingComposition;
    public Function0 disposeViewCompositionStrategy;
    public boolean isTransitionGroupSet;
    public CompositionContext parentContext;
    public IBinder previousAttachedWindowToken;

    public /* synthetic */ AbstractComposeView(Context context) {
        this(context, null, 0);
    }

    public abstract void Content(Composer composer, int i);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        checkAddView();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        checkAddView();
        return super.addViewInLayout(view, i, layoutParams);
    }

    public final void checkAddView() {
        if (this.creatingComposition) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public final void disposeComposition() {
        WrappedComposition wrappedComposition = this.composition;
        if (wrappedComposition != null) {
            wrappedComposition.dispose();
        }
        this.composition = null;
        requestLayout();
    }

    public final void ensureCompositionCreated() {
        if (this.composition == null) {
            try {
                this.creatingComposition = true;
                this.composition = Wrapper_androidKt.setContent(this, resolveParentCompositionContext(), ComposableLambdaKt.composableLambdaInstance(-656146368, true, new Function2() { // from class: androidx.compose.ui.platform.AbstractComposeView.ensureCompositionCreated.1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Composer composer = (Composer) obj;
                        int iIntValue = ((Number) obj2).intValue();
                        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("androidx.compose.ui.platform.AbstractComposeView.ensureCompositionCreated.<anonymous> (ComposeView.android.kt:249)");
                            }
                            AbstractComposeView.this.Content(composer, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                }));
            } finally {
                this.creatingComposition = false;
            }
        }
    }

    public abstract boolean getShouldCreateCompositionOnAttachedToWindow();

    public void internalOnLayout$ui_release(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }

    public void internalOnMeasure$ui_release(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i, i2);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i2)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.isTransitionGroupSet || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        IBinder windowToken = getWindowToken();
        if (this.previousAttachedWindowToken != windowToken) {
            this.previousAttachedWindowToken = windowToken;
            this.cachedViewTreeCompositionContext = null;
        }
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            ensureCompositionCreated();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        internalOnLayout$ui_release(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ensureCompositionCreated();
        internalOnMeasure$ui_release(i, i2);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i);
        }
    }

    public final CompositionContext resolveParentCompositionContext() {
        Recomposer recomposer;
        CoroutineContext coroutineContext;
        PausableMonotonicFrameClock pausableMonotonicFrameClock;
        CompositionContext compositionContext = this.parentContext;
        if (compositionContext == null) {
            compositionContext = WindowRecomposer_androidKt.getCompositionContext(this);
            if (compositionContext == null) {
                Object parent = getParent();
                while (compositionContext == null && (parent instanceof View)) {
                    View view = (View) parent;
                    compositionContext = WindowRecomposer_androidKt.getCompositionContext(view);
                    parent = view.getParent();
                }
            }
            if (compositionContext != null) {
                CompositionContext compositionContext2 = (!(compositionContext instanceof Recomposer) || ((Recomposer.State) ((Recomposer) compositionContext)._state.getValue()).compareTo(Recomposer.State.ShuttingDown) > 0) ? compositionContext : null;
                if (compositionContext2 != null) {
                    this.cachedViewTreeCompositionContext = new WeakReference(compositionContext2);
                }
            } else {
                compositionContext = null;
            }
            if (compositionContext == null) {
                WeakReference weakReference = this.cachedViewTreeCompositionContext;
                if (weakReference == null || (compositionContext = (CompositionContext) weakReference.get()) == null || ((compositionContext instanceof Recomposer) && ((Recomposer.State) ((Recomposer) compositionContext)._state.getValue()).compareTo(Recomposer.State.ShuttingDown) <= 0)) {
                    compositionContext = null;
                }
                if (compositionContext == null) {
                    if (!isAttachedToWindow()) {
                        InlineClassHelperKt.throwIllegalStateException("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
                    }
                    Object parent2 = getParent();
                    View view2 = this;
                    while (parent2 instanceof View) {
                        View view3 = (View) parent2;
                        if (view3.getId() == 16908290) {
                            break;
                        }
                        view2 = view3;
                        parent2 = view3.getParent();
                    }
                    CompositionContext compositionContext3 = WindowRecomposer_androidKt.getCompositionContext(view2);
                    if (compositionContext3 == null) {
                        ((WindowRecomposerFactory$Companion$$ExternalSyntheticLambda0) WindowRecomposerPolicy.factory.get()).getClass();
                        CoroutineContext coroutineContext2 = EmptyCoroutineContext.INSTANCE;
                        coroutineContext2.getClass();
                        Lazy lazy = AndroidUiDispatcher.Main$delegate;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            coroutineContext = (CoroutineContext) AndroidUiDispatcher.Main$delegate.getValue();
                        } else {
                            coroutineContext = (CoroutineContext) AndroidUiDispatcher.currentThread.get();
                            if (coroutineContext == null) {
                                throw new IllegalStateException("no AndroidUiDispatcher for this thread");
                            }
                        }
                        CoroutineContext coroutineContextPlus = coroutineContext.plus(coroutineContext2);
                        MonotonicFrameClock monotonicFrameClock = (MonotonicFrameClock) coroutineContextPlus.get(MonotonicFrameClock.Key.$$INSTANCE);
                        int i = 1;
                        if (monotonicFrameClock != null) {
                            pausableMonotonicFrameClock = new PausableMonotonicFrameClock();
                            pausableMonotonicFrameClock.frameClock = monotonicFrameClock;
                            Latch latch = new Latch();
                            Object obj = new Object();
                            latch.lock = obj;
                            latch.awaiters = new ArrayList();
                            latch.spareList = new ArrayList();
                            latch._isOpen = true;
                            VarHandle.storeStoreFence();
                            pausableMonotonicFrameClock.latch = latch;
                            VarHandle.storeStoreFence();
                            synchronized (obj) {
                                latch._isOpen = false;
                            }
                        } else {
                            pausableMonotonicFrameClock = null;
                        }
                        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                        MotionDurationScale motionDurationScale = (MotionDurationScale) coroutineContextPlus.get(MotionDurationScale.Key.$$INSTANCE);
                        CoroutineContext coroutineContext3 = motionDurationScale;
                        if (motionDurationScale == null) {
                            MotionDurationScaleImpl motionDurationScaleImpl = new MotionDurationScaleImpl();
                            motionDurationScaleImpl.scaleFactor$delegate = new ParcelableSnapshotMutableFloatState(1.0f);
                            VarHandle.storeStoreFence();
                            ref$ObjectRef.element = motionDurationScaleImpl;
                            coroutineContext3 = motionDurationScaleImpl;
                        }
                        if (pausableMonotonicFrameClock != null) {
                            coroutineContext2 = pausableMonotonicFrameClock;
                        }
                        CoroutineContext coroutineContextPlus2 = coroutineContextPlus.plus(coroutineContext2).plus(coroutineContext3);
                        recomposer = new Recomposer();
                        Recomposer$$ExternalSyntheticLambda1 recomposer$$ExternalSyntheticLambda1 = new Recomposer$$ExternalSyntheticLambda1();
                        recomposer$$ExternalSyntheticLambda1.f$0 = recomposer;
                        VarHandle.storeStoreFence();
                        BroadcastFrameClock broadcastFrameClock = new BroadcastFrameClock();
                        broadcastFrameClock.onNewAwaiters = recomposer$$ExternalSyntheticLambda1;
                        broadcastFrameClock.lock = new Object();
                        broadcastFrameClock.pendingAwaitersCountUnlocked = new AtomicInt(0);
                        broadcastFrameClock.awaiters = new MutableObjectList();
                        broadcastFrameClock.spareList = new MutableObjectList();
                        VarHandle.storeStoreFence();
                        recomposer.broadcastFrameClock = broadcastFrameClock;
                        Object obj2 = new Object();
                        recomposer.stateLock = obj2;
                        recomposer._knownCompositions = new ArrayList();
                        recomposer.snapshotInvalidations = new MutableScatterSet();
                        recomposer.compositionInvalidations = new MutableVector(0, new CompositionImpl[16]);
                        recomposer.compositionsAwaitingApply = new ArrayList();
                        recomposer.movableContentAwaitingInsert = new ArrayList();
                        recomposer.movableContentRemoved = new MutableScatterMap();
                        NestedContentMap nestedContentMap = new NestedContentMap();
                        nestedContentMap.contentMap = new MutableScatterMap();
                        nestedContentMap.containerMap = new MutableScatterMap();
                        VarHandle.storeStoreFence();
                        recomposer.movableContentNestedStatesAvailable = nestedContentMap;
                        recomposer.movableContentStatesAvailable = new MutableScatterMap();
                        recomposer.movableContentNestedExtractionsPending = new MutableScatterMap();
                        recomposer._state = StateFlowKt.MutableStateFlow(Recomposer.State.Inactive);
                        recomposer.pausedScopes = new SnapshotThreadLocal();
                        JobImpl jobImpl = new JobImpl((Job) coroutineContextPlus2.get(Job.Key.$$INSTANCE));
                        Recomposer$$ExternalSyntheticLambda0 recomposer$$ExternalSyntheticLambda0 = new Recomposer$$ExternalSyntheticLambda0(i);
                        recomposer$$ExternalSyntheticLambda0.f$0 = recomposer;
                        VarHandle.storeStoreFence();
                        jobImpl.invokeOnCompletion(recomposer$$ExternalSyntheticLambda0);
                        recomposer.effectJob = jobImpl;
                        recomposer.effectCoroutineContext = coroutineContextPlus2.plus(broadcastFrameClock).plus(jobImpl);
                        recomposer.recomposerInfo = new Recomposer.Companion();
                        VarHandle.storeStoreFence();
                        synchronized (obj2) {
                            recomposer.frameClockPaused = true;
                        }
                        ContextScope contextScopeCoroutineScope = CoroutineScopeKt.CoroutineScope(coroutineContextPlus2);
                        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(view2);
                        Lifecycle lifecycle = lifecycleOwner != null ? lifecycleOwner.getLifecycle() : null;
                        if (lifecycle == null) {
                            InlineClassHelperKt.throwIllegalStateExceptionForNullCheck("ViewTreeLifecycleOwner not found from " + view2);
                            throw new KotlinNothingValueException();
                        }
                        WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$1 windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$1 = new WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$1();
                        windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$1.$this_createLifecycleAwareWindowRecomposer = view2;
                        windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$1.$recomposer = recomposer;
                        VarHandle.storeStoreFence();
                        view2.addOnAttachStateChangeListener(windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$1);
                        WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 = new WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2();
                        windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2.$runRecomposeScope = contextScopeCoroutineScope;
                        windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2.$pausableClock = pausableMonotonicFrameClock;
                        windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2.$recomposer = recomposer;
                        windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2.$systemDurationScaleSettingConsumer = ref$ObjectRef;
                        windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2.$this_createLifecycleAwareWindowRecomposer = view2;
                        VarHandle.storeStoreFence();
                        lifecycle.addObserver(windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2);
                        view2.setTag(R.id.androidx_compose_ui_view_composition_context, recomposer);
                        GlobalScope globalScope = GlobalScope.INSTANCE;
                        Handler handler = view2.getHandler();
                        int i2 = HandlerDispatcherKt.$r8$clinit;
                        StandaloneCoroutine standaloneCoroutineLaunch$default = BuildersKt.launch$default(globalScope, new HandlerContext(handler, "windowRecomposer cleanup", false).immediate, null, new WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1(recomposer, view2, null), 2);
                        WindowRecomposerPolicy$createAndInstallWindowRecomposer$1 windowRecomposerPolicy$createAndInstallWindowRecomposer$1 = new WindowRecomposerPolicy$createAndInstallWindowRecomposer$1();
                        windowRecomposerPolicy$createAndInstallWindowRecomposer$1.$unsetJob = standaloneCoroutineLaunch$default;
                        VarHandle.storeStoreFence();
                        view2.addOnAttachStateChangeListener(windowRecomposerPolicy$createAndInstallWindowRecomposer$1);
                    } else {
                        if (!(compositionContext3 instanceof Recomposer)) {
                            throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
                        }
                        recomposer = (Recomposer) compositionContext3;
                    }
                    Recomposer recomposer2 = ((Recomposer.State) recomposer._state.getValue()).compareTo(Recomposer.State.ShuttingDown) > 0 ? recomposer : null;
                    if (recomposer2 != null) {
                        this.cachedViewTreeCompositionContext = new WeakReference(recomposer2);
                    }
                    return recomposer;
                }
            }
        }
        return compositionContext;
    }

    public final void setParentCompositionContext(CompositionContext compositionContext) {
        if (this.parentContext != compositionContext) {
            this.parentContext = compositionContext;
            if (compositionContext != null) {
                this.cachedViewTreeCompositionContext = null;
            }
            WrappedComposition wrappedComposition = this.composition;
            if (wrappedComposition != null) {
                wrappedComposition.dispose();
                this.composition = null;
                if (isAttachedToWindow()) {
                    ensureCompositionCreated();
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.isTransitionGroupSet = true;
    }

    public final void setViewCompositionStrategy() {
        Function0 function0Access$installForLifecycle;
        Function0 function0 = this.disposeViewCompositionStrategy;
        if (function0 != null) {
            function0.invoke();
        }
        if (isAttachedToWindow()) {
            LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(this);
            if (lifecycleOwner == null) {
                InlineClassHelperKt.throwIllegalStateExceptionForNullCheck("View tree for " + this + " has no ViewTreeLifecycleOwner");
                throw new KotlinNothingValueException();
            }
            function0Access$installForLifecycle = ViewCompositionStrategy_androidKt.access$installForLifecycle(this, lifecycleOwner.getLifecycle());
        } else {
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            final ViewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed$installFor$listener$1 viewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed$installFor$listener$1 = new ViewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed$installFor$listener$1();
            viewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed$installFor$listener$1.$view = this;
            viewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed$installFor$listener$1.$disposer = ref$ObjectRef;
            VarHandle.storeStoreFence();
            addOnAttachStateChangeListener(viewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed$installFor$listener$1);
            ref$ObjectRef.element = new Function0() { // from class: androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed$installFor$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    this.$view.removeOnAttachStateChangeListener(viewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed$installFor$listener$1);
                    return Unit.INSTANCE;
                }
            };
            function0Access$installForLifecycle = new Function0() { // from class: androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed$installFor$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ((Function0) ref$ObjectRef.element).invoke();
                    return Unit.INSTANCE;
                }
            };
        }
        this.disposeViewCompositionStrategy = function0Access$installForLifecycle;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public AbstractComposeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        final ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$installFor$listener$1 viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$installFor$listener$1 = new ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$installFor$listener$1();
        viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$installFor$listener$1.$view = this;
        VarHandle.storeStoreFence();
        addOnAttachStateChangeListener(viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$installFor$listener$1);
        final ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 = new ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0();
        viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        PoolingContainer.getPoolingContainerListenerHolder(this).listeners.add(viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0);
        this.disposeViewCompositionStrategy = new Function0() { // from class: androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$installFor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                this.$view.removeOnAttachStateChangeListener(viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$installFor$listener$1);
                AbstractComposeView abstractComposeView = this.$view;
                PoolingContainer.getPoolingContainerListenerHolder(abstractComposeView).listeners.remove(viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0);
                return Unit.INSTANCE;
            }
        };
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        checkAddView();
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        checkAddView();
        return super.addViewInLayout(view, i, layoutParams, z);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        checkAddView();
        super.addView(view, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        checkAddView();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        checkAddView();
        super.addView(view, i, layoutParams);
    }
}
