package androidx.compose.animation.graphics.vector;

import androidx.compose.ui.graphics.vector.ImageVector;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnimatedImageVector {
    public static final Companion Companion = null;
    public final ImageVector imageVector;
    public final List targets;
    public final int totalDuration;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
    }

    public AnimatedImageVector(ImageVector imageVector, List list) {
        Object obj;
        Animator animator;
        this.imageVector = imageVector;
        this.targets = list;
        int totalDuration = 0;
        if (list.isEmpty()) {
            obj = null;
        } else {
            ArrayList arrayList = (ArrayList) list;
            obj = arrayList.get(0);
            int totalDuration2 = ((AnimatedVectorTarget) obj).animator.getTotalDuration();
            int i = 1;
            int size = arrayList.size() - 1;
            if (1 <= size) {
                while (true) {
                    Object obj2 = arrayList.get(i);
                    int totalDuration3 = ((AnimatedVectorTarget) obj2).animator.getTotalDuration();
                    if (totalDuration2 < totalDuration3) {
                        obj = obj2;
                        totalDuration2 = totalDuration3;
                    }
                    if (i == size) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        AnimatedVectorTarget animatedVectorTarget = (AnimatedVectorTarget) obj;
        if (animatedVectorTarget != null && (animator = animatedVectorTarget.animator) != null) {
            totalDuration = animator.getTotalDuration();
        }
        this.totalDuration = totalDuration;
    }
}
