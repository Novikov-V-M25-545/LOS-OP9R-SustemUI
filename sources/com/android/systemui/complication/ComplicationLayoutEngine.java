package com.android.systemui.complication;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import com.android.systemui.complication.Complication;
import com.android.systemui.touch.TouchInsetManager;
import com.android.systemui.touch.TouchInsetManager$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ComplicationLayoutEngine implements Complication.VisibilityController {
    public Provider mComplicationMarginsProvider;
    public Provider mDefaultDirectionalSpacingProvider;
    public boolean mDestroyed;
    public HashMap mEntries;
    public int mFadeInDuration;
    public int mFadeOutDuration;
    public ConstraintLayout mLayout;
    public HashMap mPositionDirectionMarginMapping;
    public HashMap mPositions;
    public Rect mScreenBounds;
    public TouchInsetManager.TouchInsetSession mSession;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DirectionGroup {
        public PositionGroup mParent;
        public ArrayList mViews;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Margins {
        public final int bottom;
        public final int end;
        public final int start;
        public final int top;

        public Margins(int i, int i2, int i3, int i4) {
            this.start = i;
            this.top = i2;
            this.end = i3;
            this.bottom = i4;
        }

        public static Margins combine(Margins margins, Margins margins2) {
            return new Margins(margins.start + margins2.start, margins.top + margins2.top, margins.end + margins2.end, margins.bottom + margins2.bottom);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PositionGroup {
        public int mDefaultDirectionalSpacing;
        public HashMap mDirectionGroups;
        public HashMap mDirectionalMargins;

        public final void onEntriesChanged() {
            ViewEntry viewEntry = null;
            for (DirectionGroup directionGroup : this.mDirectionGroups.values()) {
                ViewEntry viewEntry2 = directionGroup.mViews.isEmpty() ? null : (ViewEntry) directionGroup.mViews.get(0);
                if (viewEntry == null || (viewEntry2 != null && viewEntry2.compareTo(viewEntry) > 0)) {
                    viewEntry = viewEntry2;
                }
            }
            if (viewEntry == null) {
                return;
            }
            for (DirectionGroup directionGroup2 : this.mDirectionGroups.values()) {
                View view = viewEntry.mView;
                ArrayList arrayList = directionGroup2.mViews;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ViewEntry viewEntry3 = (ViewEntry) obj;
                    viewEntry3.getClass();
                    ComplicationLayoutParams complicationLayoutParams = viewEntry3.mLayoutParams;
                    Constraints.LayoutParams layoutParams = new Constraints.LayoutParams(((ViewGroup.LayoutParams) complicationLayoutParams).width, ((ViewGroup.LayoutParams) complicationLayoutParams).height);
                    ComplicationLayoutParams complicationLayoutParams2 = viewEntry3.mLayoutParams;
                    int i2 = complicationLayoutParams2.mDirection;
                    boolean z = view == viewEntry3.mView;
                    ComplicationLayoutEngine$ViewEntry$$ExternalSyntheticLambda0 complicationLayoutEngine$ViewEntry$$ExternalSyntheticLambda0 = new ComplicationLayoutEngine$ViewEntry$$ExternalSyntheticLambda0();
                    complicationLayoutEngine$ViewEntry$$ExternalSyntheticLambda0.f$0 = viewEntry3;
                    complicationLayoutEngine$ViewEntry$$ExternalSyntheticLambda0.f$1 = z;
                    complicationLayoutEngine$ViewEntry$$ExternalSyntheticLambda0.f$2 = i2;
                    complicationLayoutEngine$ViewEntry$$ExternalSyntheticLambda0.f$3 = layoutParams;
                    complicationLayoutEngine$ViewEntry$$ExternalSyntheticLambda0.f$4 = view;
                    VarHandle.storeStoreFence();
                    ComplicationLayoutParams.iteratePositions(complicationLayoutEngine$ViewEntry$$ExternalSyntheticLambda0, complicationLayoutParams2.mPosition);
                    int i3 = viewEntry3.mLayoutParams.mConstraint;
                    if (i3 != -1) {
                        if (i2 == 1 || i2 == 2) {
                            layoutParams.matchConstraintMaxHeight = i3;
                        } else if (i2 == 4 || i2 == 8) {
                            layoutParams.matchConstraintMaxWidth = i3;
                        }
                    }
                    viewEntry3.mView.setLayoutParams(layoutParams);
                    view = viewEntry3.mView;
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ViewEntry implements Comparable {
        public ComplicationLayoutParams mLayoutParams;
        public DirectionGroup mParent;
        public TouchInsetManager.TouchInsetSession mTouchInsetSession;
        public View mView;

        @Override // java.lang.Comparable
        public final int compareTo(ViewEntry viewEntry) {
            viewEntry.getClass();
            int i = viewEntry.mLayoutParams.mWeight;
            int i2 = this.mLayoutParams.mWeight;
            if (i != i2) {
                return i2 > i ? 1 : -1;
            }
            return 0;
        }
    }

    public static void addToMapping(Map map, int i, int i2, Margins margins) {
        if (!map.containsKey(Integer.valueOf(i))) {
            map.put(Integer.valueOf(i), new HashMap());
        }
        ((HashMap) map.get(Integer.valueOf(i))).put(Integer.valueOf(i2), margins);
    }

    public static void updatePositionDirectionalMarginsMapping(Map map, Margins margins) {
        Margins margins2 = new Margins(margins.start, 0, 0, 0);
        Margins margins3 = new Margins(0, margins.top, 0, 0);
        Margins margins4 = new Margins(0, 0, margins.end, 0);
        Margins margins5 = new Margins(0, 0, 0, margins.bottom);
        addToMapping(map, 5, 8, margins3);
        addToMapping(map, 5, 2, margins2);
        addToMapping(map, 6, 8, margins5);
        addToMapping(map, 6, 1, margins2);
        addToMapping(map, 9, 4, margins3);
        addToMapping(map, 9, 2, margins4);
        addToMapping(map, 10, 4, margins5);
        addToMapping(map, 10, 1, margins4);
    }

    public final void removeComplication(ComplicationId complicationId) {
        ViewEntry viewEntry = (ViewEntry) this.mEntries.remove(complicationId);
        if (viewEntry == null) {
            Log.e("ComplicationLayoutEng", "could not find id:" + complicationId);
            return;
        }
        boolean z = this.mDestroyed;
        DirectionGroup directionGroup = viewEntry.mParent;
        directionGroup.mViews.remove(viewEntry);
        directionGroup.mParent.onEntriesChanged();
        if (!z) {
            ((ViewGroup) viewEntry.mView.getParent()).removeView(viewEntry.mView);
        }
        TouchInsetManager.TouchInsetSession touchInsetSession = viewEntry.mTouchInsetSession;
        View view = viewEntry.mView;
        Executor executor = touchInsetSession.mExecutor;
        TouchInsetManager$$ExternalSyntheticLambda0 touchInsetManager$$ExternalSyntheticLambda0 = new TouchInsetManager$$ExternalSyntheticLambda0(1);
        touchInsetManager$$ExternalSyntheticLambda0.f$1 = touchInsetSession;
        touchInsetManager$$ExternalSyntheticLambda0.f$0 = view;
        VarHandle.storeStoreFence();
        executor.execute(touchInsetManager$$ExternalSyntheticLambda0);
    }
}
