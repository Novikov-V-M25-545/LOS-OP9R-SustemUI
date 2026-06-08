package androidx.compose.ui.layout;

import android.view.View;
import androidx.collection.MutableObjectList;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InsetsListener extends WindowInsetsAnimationCompat.Callback implements Runnable, OnApplyWindowInsetsListener, View.OnAttachStateChangeListener {
    public SnapshotStateList displayCutoutRulers;
    public MutableObjectList displayCutouts;
    public ParcelableSnapshotMutableIntState generation;
    public MutableScatterMap insetsValues;
    public boolean prepared;
    public int runningAnimationMask;
    public WindowInsetsCompat savedInsets;

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        if (this.prepared) {
            this.savedInsets = windowInsetsCompat;
            return windowInsetsCompat;
        }
        if (this.runningAnimationMask == 0) {
            updateInsets(windowInsetsCompat);
        }
        return windowInsetsCompat;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public final void onEnd(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        boolean z = false;
        this.prepared = false;
        int typeMask = windowInsetsAnimationCompat.mImpl.mWrapped.getTypeMask();
        this.runningAnimationMask &= ~typeMask;
        this.savedInsets = null;
        WindowInsetsRulers windowInsetsRulers = (WindowInsetsRulers) WindowInsetsRulers_androidKt.AnimatableRulers.get(typeMask);
        if (windowInsetsRulers != null) {
            Object obj = this.insetsValues.get(windowInsetsRulers);
            obj.getClass();
            WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues = (WindowWindowInsetsAnimationValues) obj;
            windowWindowInsetsAnimationValues.fraction$delegate.setFloatValue(0.0f);
            windowWindowInsetsAnimationValues.alpha$delegate.setFloatValue(1.0f);
            windowWindowInsetsAnimationValues.durationMillis$delegate.setLongValue(0L);
            windowWindowInsetsAnimationValues.fraction$delegate.setFloatValue(0.0f);
            windowWindowInsetsAnimationValues.isAnimating$delegate.setValue(Boolean.FALSE);
            windowWindowInsetsAnimationValues.sourceValueInsets = -1L;
            windowWindowInsetsAnimationValues.targetValueInsets = -1L;
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = this.generation;
            parcelableSnapshotMutableIntState.setIntValue(parcelableSnapshotMutableIntState.getIntValue() + 1);
            synchronized (SnapshotKt.lock) {
                MutableScatterSet mutableScatterSet = SnapshotKt.globalSnapshot.modified;
                if (mutableScatterSet != null) {
                    if (mutableScatterSet.isNotEmpty()) {
                        z = true;
                    }
                }
            }
            if (z) {
                SnapshotKt.advanceGlobalSnapshot(SnapshotKt.emptyLambda);
            }
        }
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public final void onPrepare(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        this.prepared = true;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public final WindowInsetsCompat onProgress(WindowInsetsCompat windowInsetsCompat, List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            WindowInsetsAnimationCompat windowInsetsAnimationCompat = (WindowInsetsAnimationCompat) list.get(i);
            WindowInsetsRulers windowInsetsRulers = (WindowInsetsRulers) WindowInsetsRulers_androidKt.AnimatableRulers.get(windowInsetsAnimationCompat.mImpl.mWrapped.getTypeMask());
            if (windowInsetsRulers != null) {
                Object obj = this.insetsValues.get(windowInsetsRulers);
                obj.getClass();
                WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues = (WindowWindowInsetsAnimationValues) obj;
                if (((Boolean) windowWindowInsetsAnimationValues.isAnimating$delegate.getValue()).booleanValue()) {
                    WindowInsetsAnimationCompat.Impl30 impl30 = windowInsetsAnimationCompat.mImpl;
                    windowWindowInsetsAnimationValues.fraction$delegate.setFloatValue(impl30.mWrapped.getInterpolatedFraction());
                    windowWindowInsetsAnimationValues.alpha$delegate.setFloatValue(impl30.mWrapped.getAlpha());
                    windowWindowInsetsAnimationValues.durationMillis$delegate.setLongValue(impl30.mWrapped.getDurationMillis());
                }
            }
        }
        updateInsets(windowInsetsCompat);
        return windowInsetsCompat;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public final WindowInsetsAnimationCompat.BoundsCompat onStart(WindowInsetsAnimationCompat windowInsetsAnimationCompat, WindowInsetsAnimationCompat.BoundsCompat boundsCompat) {
        WindowInsetsCompat windowInsetsCompat = this.savedInsets;
        boolean z = false;
        this.prepared = false;
        this.savedInsets = null;
        if (windowInsetsAnimationCompat.mImpl.mWrapped.getDurationMillis() > 0 && windowInsetsCompat != null) {
            int typeMask = windowInsetsAnimationCompat.mImpl.mWrapped.getTypeMask();
            this.runningAnimationMask |= typeMask;
            WindowInsetsRulers windowInsetsRulers = (WindowInsetsRulers) WindowInsetsRulers_androidKt.AnimatableRulers.get(typeMask);
            if (windowInsetsRulers != null) {
                Object obj = this.insetsValues.get(windowInsetsRulers);
                obj.getClass();
                WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues = (WindowWindowInsetsAnimationValues) obj;
                Insets insets = windowInsetsCompat.mImpl.getInsets(typeMask);
                long j = (((long) insets.left) << 48) | (((long) insets.top) << 32) | (((long) insets.right) << 16) | ((long) insets.bottom);
                long j2 = windowWindowInsetsAnimationValues.current;
                if (!ValueInsets.m573equalsimpl0(j, j2)) {
                    windowWindowInsetsAnimationValues.sourceValueInsets = j2;
                    windowWindowInsetsAnimationValues.targetValueInsets = j;
                    windowWindowInsetsAnimationValues.isAnimating$delegate.setValue(Boolean.TRUE);
                    WindowInsetsAnimationCompat.Impl30 impl30 = windowInsetsAnimationCompat.mImpl;
                    windowWindowInsetsAnimationValues.fraction$delegate.setFloatValue(impl30.mWrapped.getInterpolatedFraction());
                    windowWindowInsetsAnimationValues.alpha$delegate.setFloatValue(impl30.mWrapped.getAlpha());
                    windowWindowInsetsAnimationValues.durationMillis$delegate.setLongValue(impl30.mWrapped.getDurationMillis());
                    ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = this.generation;
                    parcelableSnapshotMutableIntState.setIntValue(parcelableSnapshotMutableIntState.getIntValue() + 1);
                    synchronized (SnapshotKt.lock) {
                        MutableScatterSet mutableScatterSet = SnapshotKt.globalSnapshot.modified;
                        if (mutableScatterSet != null) {
                            if (mutableScatterSet.isNotEmpty()) {
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        SnapshotKt.advanceGlobalSnapshot(SnapshotKt.emptyLambda);
                        return boundsCompat;
                    }
                }
            }
        }
        return boundsCompat;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(view, this);
        ViewCompat.setWindowInsetsAnimationCallback(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(view, null);
        view.setWindowInsetsAnimationCallback(null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.prepared) {
            this.runningAnimationMask = 0;
            this.prepared = false;
            WindowInsetsCompat windowInsetsCompat = this.savedInsets;
            if (windowInsetsCompat != null) {
                updateInsets(windowInsetsCompat);
                this.savedInsets = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x030d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateInsets(androidx.core.view.WindowInsetsCompat r34) {
        /*
            Method dump skipped, instruction units count: 794
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.layout.InsetsListener.updateInsets(androidx.core.view.WindowInsetsCompat):void");
    }
}
