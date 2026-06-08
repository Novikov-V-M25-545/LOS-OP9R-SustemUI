package androidx.constraintlayout.motion.widget;

import android.util.SparseIntArray;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.SharedValues;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTransitionController {
    public ArrayList mAnimations;
    public MotionLayout mMotionLayout;
    public HashSet mRelatedViews;
    public ArrayList mRemoveList;
    public String mTAG;
    public ArrayList mViewTransitions;

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.ViewTransitionController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 {
    }

    public static void listenForSharedVariable(ViewTransition viewTransition) {
        if (ConstraintLayout.sSharedValues == null) {
            SharedValues sharedValues = new SharedValues();
            new SparseIntArray();
            sharedValues.mValuesListeners = new HashMap();
            ConstraintLayout.sSharedValues = sharedValues;
        }
        SharedValues sharedValues2 = ConstraintLayout.sSharedValues;
        int i = viewTransition.mSharedValueID;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        HashSet hashSet = (HashSet) sharedValues2.mValuesListeners.get(Integer.valueOf(i));
        if (hashSet == null) {
            hashSet = new HashSet();
            sharedValues2.mValuesListeners.put(Integer.valueOf(i), hashSet);
        }
        hashSet.add(new WeakReference(anonymousClass1));
    }
}
