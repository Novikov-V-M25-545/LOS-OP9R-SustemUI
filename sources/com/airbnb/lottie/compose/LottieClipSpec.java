package com.airbnb.lottie.compose;

import com.airbnb.lottie.LottieComposition;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LottieClipSpec {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Frame extends LottieClipSpec {
        public Integer actualMaxFrame;
        public Integer min;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Frame) && this.min.equals(((Frame) obj).min);
        }

        @Override // com.airbnb.lottie.compose.LottieClipSpec
        public final float getMaxProgress$external__lottie__android_common__lottie_compose(LottieComposition lottieComposition) {
            if (this.actualMaxFrame == null) {
                return 1.0f;
            }
            return RangesKt.coerceIn(r1.intValue() / lottieComposition.endFrame, 0.0f, 1.0f);
        }

        @Override // com.airbnb.lottie.compose.LottieClipSpec
        public final float getMinProgress$external__lottie__android_common__lottie_compose(LottieComposition lottieComposition) {
            if (this.min == null) {
                return 0.0f;
            }
            return RangesKt.coerceIn(r1.intValue() / lottieComposition.endFrame, 0.0f, 1.0f);
        }

        public final int hashCode() {
            return Boolean.hashCode(true) + (this.min.hashCode() * 961);
        }

        public final String toString() {
            return "Frame(min=" + this.min + ", max=null, maxInclusive=true)";
        }
    }

    public abstract float getMaxProgress$external__lottie__android_common__lottie_compose(LottieComposition lottieComposition);

    public abstract float getMinProgress$external__lottie__android_common__lottie_compose(LottieComposition lottieComposition);
}
