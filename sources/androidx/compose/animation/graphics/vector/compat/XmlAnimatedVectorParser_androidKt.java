package androidx.compose.animation.graphics.vector.compat;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.compose.animation.graphics.res.AnimatorResources_androidKt;
import androidx.compose.animation.graphics.vector.AnimatedVectorTarget;
import androidx.compose.animation.graphics.vector.Animator;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class XmlAnimatedVectorParser_androidKt {
    public static final AnimatedVectorTarget parseAnimatedVectorTarget(Resources resources, Resources.Theme theme, AttributeSet attributeSet) {
        TypedArray typedArrayObtainAttributes;
        int[] iArr = AndroidVectorResources.STYLEABLE_ANIMATED_VECTOR_DRAWABLE_TARGET;
        if (theme == null || (typedArrayObtainAttributes = theme.obtainStyledAttributes(attributeSet, iArr, 0, 0)) == null) {
            typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, iArr);
        }
        try {
            String string = typedArrayObtainAttributes.getString(0);
            if (string == null) {
                string = "";
            }
            Animator animatorLoadAnimatorResource = AnimatorResources_androidKt.loadAnimatorResource(typedArrayObtainAttributes.getResourceId(1, 0), theme, resources);
            AnimatedVectorTarget animatedVectorTarget = new AnimatedVectorTarget();
            animatedVectorTarget.name = string;
            animatedVectorTarget.animator = animatorLoadAnimatorResource;
            VarHandle.storeStoreFence();
            typedArrayObtainAttributes.recycle();
            return animatedVectorTarget;
        } catch (Throwable th) {
            typedArrayObtainAttributes.recycle();
            throw th;
        }
    }
}
