package androidx.compose.ui.window;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.WindowManager;
import android.window.OnBackInvokedDispatcher;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PopupLayout extends AbstractComposeView {
    public static final Function1 onCommitAffectingPopupPosition = new Function1() { // from class: androidx.compose.ui.window.PopupLayout$Companion$onCommitAffectingPopupPosition$1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            PopupLayout popupLayout = (PopupLayout) obj;
            if (popupLayout.isAttachedToWindow()) {
                popupLayout.updatePosition();
            }
            return Unit.INSTANCE;
        }
    };
    public Api33Impl$$ExternalSyntheticLambda0 backCallback;
    public DerivedSnapshotState canCalculatePosition$delegate;
    public View composeView;
    public ParcelableSnapshotMutableState content$delegate;
    public int[] locationOnScreen;
    public Function0 onDismissRequest;
    public WindowManager.LayoutParams params;
    public IntRect parentBounds;
    public ParcelableSnapshotMutableState parentLayoutCoordinates$delegate;
    public LayoutDirection parentLayoutDirection;
    public ParcelableSnapshotMutableState popupContentSize$delegate;
    public PopupLayoutHelperImpl29 popupLayoutHelper;
    public PopupPositionProvider positionProvider;
    public Rect previousWindowVisibleFrame;
    public PopupProperties properties;
    public boolean shouldCreateCompositionOnAttachedToWindow;
    public SnapshotStateObserver snapshotStateObserver;
    public WindowManager windowManager;

    /* JADX INFO: renamed from: androidx.compose.ui.window.PopupLayout$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            outline.setRect(0, 0, view.getWidth(), view.getHeight());
            outline.setAlpha(0.0f);
        }
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final void Content(Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-857613600);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.ui.window.PopupLayout.Content (AndroidPopup.android.kt:572)");
            }
            ((Function2) this.content$delegate.getValue()).invoke(composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.ui.window.PopupLayout.Content.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    PopupLayout.this.Content((Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.properties.dismissOnBackPress) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getKeyCode() == 4 || keyEvent.getKeyCode() == 111) {
            KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
            if (keyDispatcherState == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                keyDispatcherState.startTracking(keyEvent, this);
                return true;
            }
            if (keyEvent.getAction() == 1 && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                Function0 function0 = this.onDismissRequest;
                if (function0 != null) {
                    function0.invoke();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.shouldCreateCompositionOnAttachedToWindow;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final void internalOnLayout$ui_release(boolean z, int i, int i2, int i3, int i4) {
        super.internalOnLayout$ui_release(z, i, i2, i3, i4);
        this.properties.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        this.params.width = childAt.getMeasuredWidth();
        this.params.height = childAt.getMeasuredHeight();
        PopupLayoutHelperImpl29 popupLayoutHelperImpl29 = this.popupLayoutHelper;
        WindowManager windowManager = this.windowManager;
        WindowManager.LayoutParams layoutParams = this.params;
        popupLayoutHelperImpl29.getClass();
        windowManager.updateViewLayout(this, layoutParams);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final void internalOnMeasure$ui_release(int i, int i2) {
        this.properties.getClass();
        Rect rect = this.previousWindowVisibleFrame;
        PopupLayoutHelperImpl29 popupLayoutHelperImpl29 = this.popupLayoutHelper;
        View view = this.composeView;
        popupLayoutHelperImpl29.getClass();
        view.getWindowVisibleDisplayFrame(rect);
        int i3 = rect.left;
        int i4 = rect.top;
        super.internalOnMeasure$ui_release(View.MeasureSpec.makeMeasureSpec(rect.right - i3, ConstraintSet.Layout.UNSET_GONE_MARGIN), View.MeasureSpec.makeMeasureSpec(rect.bottom - i4, ConstraintSet.Layout.UNSET_GONE_MARGIN));
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
        super.onAttachedToWindow();
        this.snapshotStateObserver.start();
        if (this.properties.dismissOnBackPress) {
            if (this.backCallback == null) {
                Function0 function0 = this.onDismissRequest;
                Api33Impl$$ExternalSyntheticLambda0 api33Impl$$ExternalSyntheticLambda0 = new Api33Impl$$ExternalSyntheticLambda0();
                api33Impl$$ExternalSyntheticLambda0.f$0 = function0;
                VarHandle.storeStoreFence();
                this.backCallback = api33Impl$$ExternalSyntheticLambda0;
            }
            Api33Impl$$ExternalSyntheticLambda0 api33Impl$$ExternalSyntheticLambda02 = this.backCallback;
            if (api33Impl$$ExternalSyntheticLambda02 == null || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = findOnBackInvokedDispatcher()) == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(1000000, api33Impl$$ExternalSyntheticLambda02);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
        super.onDetachedFromWindow();
        Snapshot$Companion$$ExternalSyntheticLambda0 snapshot$Companion$$ExternalSyntheticLambda0 = this.snapshotStateObserver.applyUnsubscribe;
        if (snapshot$Companion$$ExternalSyntheticLambda0 != null) {
            snapshot$Companion$$ExternalSyntheticLambda0.dispose();
        }
        this.snapshotStateObserver.clear();
        Api33Impl$$ExternalSyntheticLambda0 api33Impl$$ExternalSyntheticLambda0 = this.backCallback;
        if (api33Impl$$ExternalSyntheticLambda0 != null && (onBackInvokedDispatcherFindOnBackInvokedDispatcher = findOnBackInvokedDispatcher()) != null) {
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(api33Impl$$ExternalSyntheticLambda0);
        }
        this.backCallback = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.properties.dismissOnClickOutside) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            Function0 function0 = this.onDismissRequest;
            if (function0 != null) {
                function0.invoke();
            }
            return true;
        }
        if (motionEvent == null || motionEvent.getAction() != 4) {
            return super.onTouchEvent(motionEvent);
        }
        Function0 function02 = this.onDismissRequest;
        if (function02 != null) {
            function02.invoke();
        }
        return true;
    }

    public final void updateParameters(Function0 function0, PopupProperties popupProperties, LayoutDirection layoutDirection) {
        int i;
        this.onDismissRequest = function0;
        if (!Intrinsics.areEqual(this.properties, popupProperties)) {
            popupProperties.getClass();
            this.properties = popupProperties;
            WindowManager.LayoutParams layoutParams = this.params;
            boolean zIsFlagSecureEnabled = AndroidPopup_androidKt.isFlagSecureEnabled(this.composeView);
            boolean z = popupProperties.inheritSecurePolicy;
            int i2 = popupProperties.flags;
            if (z && zIsFlagSecureEnabled) {
                i2 |= LineageHardwareManager.FEATURE_DISPLAY_MODES;
            } else if (z && !zIsFlagSecureEnabled) {
                i2 &= -8193;
            }
            layoutParams.flags = i2;
            PopupLayoutHelperImpl29 popupLayoutHelperImpl29 = this.popupLayoutHelper;
            WindowManager windowManager = this.windowManager;
            WindowManager.LayoutParams layoutParams2 = this.params;
            popupLayoutHelperImpl29.getClass();
            windowManager.updateViewLayout(this, layoutParams2);
        }
        int iOrdinal = layoutDirection.ordinal();
        if (iOrdinal != 0) {
            i = 1;
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            i = 0;
        }
        super.setLayoutDirection(i);
    }

    public final void updateParentBounds$ui_release() {
        LayoutCoordinates layoutCoordinates = (LayoutCoordinates) this.parentLayoutCoordinates$delegate.getValue();
        if (layoutCoordinates != null) {
            if (!layoutCoordinates.isAttached()) {
                layoutCoordinates = null;
            }
            if (layoutCoordinates == null) {
                return;
            }
            long jMo551getSizeYbymL2g = layoutCoordinates.mo551getSizeYbymL2g();
            long jMo556localToWindowMKHz9U = layoutCoordinates.mo556localToWindowMKHz9U(0L);
            IntRect intRectM759IntRectVbeCjmY = IntRectKt.m759IntRectVbeCjmY((((long) Math.round(Float.intBitsToFloat((int) (jMo556localToWindowMKHz9U >> 32)))) << 32) | (4294967295L & ((long) Math.round(Float.intBitsToFloat((int) (jMo556localToWindowMKHz9U & 4294967295L))))), jMo551getSizeYbymL2g);
            if (intRectM759IntRectVbeCjmY.equals(this.parentBounds)) {
                return;
            }
            this.parentBounds = intRectM759IntRectVbeCjmY;
            updatePosition();
        }
    }

    public final void updatePosition() {
        IntSize intSize;
        final IntRect intRect = this.parentBounds;
        if (intRect == null || (intSize = (IntSize) this.popupContentSize$delegate.getValue()) == null) {
            return;
        }
        final long j = intSize.packedValue;
        Rect rect = this.previousWindowVisibleFrame;
        PopupLayoutHelperImpl29 popupLayoutHelperImpl29 = this.popupLayoutHelper;
        View view = this.composeView;
        popupLayoutHelperImpl29.getClass();
        view.getWindowVisibleDisplayFrame(rect);
        final long j2 = (((long) (rect.bottom - rect.top)) & 4294967295L) | (((long) (rect.right - rect.left)) << 32);
        final Ref$LongRef ref$LongRef = new Ref$LongRef();
        ref$LongRef.element = 0L;
        this.snapshotStateObserver.observeReads(this, onCommitAffectingPopupPosition, new Function0() { // from class: androidx.compose.ui.window.PopupLayout.updatePosition.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Ref$LongRef ref$LongRef2 = ref$LongRef;
                PopupLayout popupLayout = this;
                ref$LongRef2.element = popupLayout.positionProvider.mo49calculatePositionllwVHH4(intRect, j2, popupLayout.parentLayoutDirection, j);
                return Unit.INSTANCE;
            }
        });
        WindowManager.LayoutParams layoutParams = this.params;
        long j3 = ref$LongRef.element;
        layoutParams.x = (int) (j3 >> 32);
        layoutParams.y = (int) (j3 & 4294967295L);
        if (this.properties.excludeFromSystemGesture) {
            this.popupLayoutHelper.getClass();
            setSystemGestureExclusionRects(CollectionsKt__CollectionsKt.mutableListOf(new Rect(0, 0, (int) (j2 >> 32), (int) (j2 & 4294967295L))));
        }
        PopupLayoutHelperImpl29 popupLayoutHelperImpl292 = this.popupLayoutHelper;
        WindowManager windowManager = this.windowManager;
        WindowManager.LayoutParams layoutParams2 = this.params;
        popupLayoutHelperImpl292.getClass();
        windowManager.updateViewLayout(this, layoutParams2);
    }

    @Override // android.view.View
    public final void setLayoutDirection(int i) {
    }
}
