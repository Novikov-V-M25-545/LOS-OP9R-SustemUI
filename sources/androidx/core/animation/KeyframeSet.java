package androidx.core.animation;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeyframeSet implements Cloneable {
    public TypeEvaluator mEvaluator;
    public final List mKeyframes;
    public final int mNumKeyframes;

    public KeyframeSet(Keyframe... keyframeArr) {
        int length = keyframeArr.length;
        this.mNumKeyframes = length;
        this.mKeyframes = Arrays.asList(keyframeArr);
        Keyframe keyframe = keyframeArr[0];
        keyframeArr[length - 1].getClass();
    }

    public abstract KeyframeSet clone();

    public final String toString() {
        String str = " ";
        for (int i = 0; i < this.mNumKeyframes; i++) {
            str = str + ((Keyframe) this.mKeyframes.get(i)).getValue() + "  ";
        }
        return str;
    }
}
