package androidx.compose.animation.graphics.vector;

import androidx.collection.MutableScatterMap;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnimatorSet extends Animator {
    public final List animators;
    public final Ordering ordering;
    public final int totalDuration;

    public AnimatorSet(List list, Ordering ordering) {
        Object obj;
        this.animators = list;
        this.ordering = ordering;
        int iOrdinal = ordering.ordinal();
        int totalDuration = 0;
        int i = 1;
        if (iOrdinal == 0) {
            if (list.isEmpty()) {
                obj = null;
            } else {
                ArrayList arrayList = (ArrayList) list;
                Object obj2 = arrayList.get(0);
                int totalDuration2 = ((Animator) obj2).getTotalDuration();
                int size = arrayList.size() - 1;
                if (1 <= size) {
                    while (true) {
                        Object obj3 = arrayList.get(i);
                        int totalDuration3 = ((Animator) obj3).getTotalDuration();
                        if (totalDuration2 < totalDuration3) {
                            obj2 = obj3;
                            totalDuration2 = totalDuration3;
                        }
                        if (i == size) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                obj = obj2;
            }
            Animator animator = (Animator) obj;
            if (animator != null) {
                totalDuration = animator.getTotalDuration();
            }
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            ArrayList arrayList2 = (ArrayList) list;
            int size2 = arrayList2.size();
            int totalDuration4 = 0;
            while (totalDuration < size2) {
                totalDuration4 += ((Animator) arrayList2.get(totalDuration)).getTotalDuration();
                totalDuration++;
            }
            totalDuration = totalDuration4;
        }
        this.totalDuration = totalDuration;
    }

    @Override // androidx.compose.animation.graphics.vector.Animator
    public final void collectPropertyValues(MutableScatterMap mutableScatterMap, int i, int i2) {
        int iOrdinal = this.ordering.ordinal();
        int i3 = 0;
        if (iOrdinal == 0) {
            ArrayList arrayList = (ArrayList) this.animators;
            int size = arrayList.size();
            while (i3 < size) {
                ((Animator) arrayList.get(i3)).collectPropertyValues(mutableScatterMap, i, i2);
                i3++;
            }
            return;
        }
        if (iOrdinal != 1) {
            throw new NoWhenBranchMatchedException();
        }
        ArrayList arrayList2 = (ArrayList) this.animators;
        int size2 = arrayList2.size();
        while (i3 < size2) {
            Animator animator = (Animator) arrayList2.get(i3);
            animator.collectPropertyValues(mutableScatterMap, i, i2);
            i2 += animator.getTotalDuration();
            i3++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnimatorSet)) {
            return false;
        }
        AnimatorSet animatorSet = (AnimatorSet) obj;
        return Intrinsics.areEqual(this.animators, animatorSet.animators) && this.ordering == animatorSet.ordering;
    }

    @Override // androidx.compose.animation.graphics.vector.Animator
    public final int getTotalDuration() {
        return this.totalDuration;
    }

    public final int hashCode() {
        return this.ordering.hashCode() + (this.animators.hashCode() * 31);
    }

    public final String toString() {
        return "AnimatorSet(animators=" + this.animators + ", ordering=" + this.ordering + ')';
    }
}
