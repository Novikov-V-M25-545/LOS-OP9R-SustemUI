package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.KeyframesSpec;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PropertyValuesHolderColor$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ PropertyValuesHolderColor f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        PropertyValuesHolderColor propertyValuesHolderColor = this.f$1;
        KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig = (KeyframesSpec.KeyframesSpecConfig) obj;
        keyframesSpecConfig.durationMillis = i;
        List list = propertyValuesHolderColor.animatorKeyframes;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Keyframe keyframe = (Keyframe) list.get(i2);
            keyframesSpecConfig.at((int) (i * keyframe.fraction), keyframe.value).easing = keyframe.interpolator;
        }
        return Unit.INSTANCE;
    }
}
