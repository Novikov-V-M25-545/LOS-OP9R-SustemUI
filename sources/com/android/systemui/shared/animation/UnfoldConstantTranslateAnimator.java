package com.android.systemui.shared.animation;

import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UnfoldConstantTranslateAnimator implements UnfoldTransitionProgressProvider.TransitionProgressListener {
    public final UnfoldTransitionProgressProvider progressProvider;
    public ViewGroup rootView;
    public float translationMax;
    public final Set viewsIdToTranslate;
    public List viewsToTranslate = EmptyList.INSTANCE;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Direction {
        public static final /* synthetic */ Direction[] $VALUES;
        public static final Direction END;
        public static final Direction START;
        private final float multiplier;

        static {
            Direction direction = new Direction(0, "START", -1.0f);
            START = direction;
            Direction direction2 = new Direction(1, "END", 1.0f);
            END = direction2;
            Direction[] directionArr = {direction, direction2};
            $VALUES = directionArr;
            EnumEntriesKt.enumEntries(directionArr);
        }

        public Direction(int i, String str, float f) {
            this.multiplier = f;
        }

        public static Direction valueOf(String str) {
            return (Direction) Enum.valueOf(Direction.class, str);
        }

        public static Direction[] values() {
            return (Direction[]) $VALUES.clone();
        }

        public final float getMultiplier() {
            return this.multiplier;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ViewToTranslate {
        public Direction direction;
        public Function2 translateFunc;
        public WeakReference view;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ViewToTranslate)) {
                return false;
            }
            ViewToTranslate viewToTranslate = (ViewToTranslate) obj;
            return Intrinsics.areEqual(this.view, viewToTranslate.view) && this.direction == viewToTranslate.direction && Intrinsics.areEqual(this.translateFunc, viewToTranslate.translateFunc);
        }

        public final int hashCode() {
            return this.translateFunc.hashCode() + ((this.direction.hashCode() + (this.view.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "ViewToTranslate(view=" + this.view + ", direction=" + this.direction + ", translateFunc=" + this.translateFunc + ")";
        }
    }

    public UnfoldConstantTranslateAnimator(Set set, UnfoldTransitionProgressProvider unfoldTransitionProgressProvider) {
        this.viewsIdToTranslate = set;
        this.progressProvider = unfoldTransitionProgressProvider;
    }

    public final void init(ViewGroup viewGroup, float f) {
        if (this.rootView == null) {
            this.progressProvider.addCallback(this);
        }
        this.rootView = viewGroup;
        this.translationMax = f;
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionFinished() {
        translateViews(1.0f);
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionProgress(float f) {
        translateViews(f);
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionStarted() {
        ViewGroup viewGroup = this.rootView;
        if (viewGroup == null) {
            viewGroup = null;
        }
        FilteringSequence filteringSequenceFilter = SequencesKt.filter(CollectionsKt.asSequence(this.viewsIdToTranslate), new UnfoldConstantTranslateAnimator$$ExternalSyntheticLambda0());
        UnfoldConstantTranslateAnimator$$ExternalSyntheticLambda1 unfoldConstantTranslateAnimator$$ExternalSyntheticLambda1 = new UnfoldConstantTranslateAnimator$$ExternalSyntheticLambda1();
        unfoldConstantTranslateAnimator$$ExternalSyntheticLambda1.f$0 = viewGroup;
        VarHandle.storeStoreFence();
        this.viewsToTranslate = SequencesKt.toList(SequencesKt.mapNotNull(filteringSequenceFilter, unfoldConstantTranslateAnimator$$ExternalSyntheticLambda1));
    }

    public final void translateViews(float f) {
        float f2 = (f - 1.0f) * this.translationMax;
        ViewGroup viewGroup = this.rootView;
        if (viewGroup == null) {
            viewGroup = null;
        }
        int i = viewGroup.getLayoutDirection() == 1 ? -1 : 1;
        for (ViewToTranslate viewToTranslate : this.viewsToTranslate) {
            WeakReference weakReference = viewToTranslate.view;
            Direction direction = viewToTranslate.direction;
            Function2 function2 = viewToTranslate.translateFunc;
            View view = (View) weakReference.get();
            if (view != null) {
                function2.invoke(view, Float.valueOf(direction.getMultiplier() * f2 * i));
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ViewIdToTranslate {
        public final Direction direction;
        public final Function0 shouldBeAnimated;
        public final Function2 translateFunc;
        public final int viewId;

        public ViewIdToTranslate(int i, Direction direction, Function0 function0, Function2 function2) {
            this.viewId = i;
            this.direction = direction;
            this.shouldBeAnimated = function0;
            this.translateFunc = function2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ViewIdToTranslate)) {
                return false;
            }
            ViewIdToTranslate viewIdToTranslate = (ViewIdToTranslate) obj;
            return this.viewId == viewIdToTranslate.viewId && this.direction == viewIdToTranslate.direction && Intrinsics.areEqual(this.shouldBeAnimated, viewIdToTranslate.shouldBeAnimated) && Intrinsics.areEqual(this.translateFunc, viewIdToTranslate.translateFunc);
        }

        public final int hashCode() {
            return this.translateFunc.hashCode() + ((this.shouldBeAnimated.hashCode() + ((this.direction.hashCode() + (Integer.hashCode(this.viewId) * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "ViewIdToTranslate(viewId=" + this.viewId + ", direction=" + this.direction + ", shouldBeAnimated=" + this.shouldBeAnimated + ", translateFunc=" + this.translateFunc + ")";
        }

        public /* synthetic */ ViewIdToTranslate(int i, Direction direction, Function0 function0) {
            this(i, direction, function0, new UnfoldConstantTranslateAnimator$ViewIdToTranslate$$ExternalSyntheticLambda0());
        }
    }
}
