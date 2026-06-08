package androidx.window.embedding;

import androidx.window.core.FailedSpecification;
import androidx.window.core.SpecificationComputer;
import androidx.window.core.ValidSpecification;
import androidx.window.core.VerificationMode;
import androidx.window.core.WindowStrictModeException;
import androidx.window.embedding.EmbeddingAnimationParams;
import java.lang.invoke.VarHandle;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SplitAttributes {
    public EmbeddingAnimationParams animationParams;
    public DividerAttributes dividerAttributes;
    public LayoutDirection layoutDirection;
    public SplitType splitType;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Builder {
        public EmbeddingAnimationParams animationParams;
        public DividerAttributes dividerAttributes;
        public SplitType splitType = SplitType.SPLIT_TYPE_EQUAL;
        public LayoutDirection layoutDirection = LayoutDirection.LOCALE;

        public Builder() {
            EmbeddingAnimationParams embeddingAnimationParams = new EmbeddingAnimationParams();
            embeddingAnimationParams.animationBackground = EmbeddingAnimationBackground.DEFAULT;
            EmbeddingAnimationParams.AnimationSpec animationSpec = EmbeddingAnimationParams.AnimationSpec.DEFAULT;
            embeddingAnimationParams.openAnimation = animationSpec;
            embeddingAnimationParams.closeAnimation = animationSpec;
            embeddingAnimationParams.changeAnimation = animationSpec;
            VarHandle.storeStoreFence();
            this.animationParams = embeddingAnimationParams;
            this.dividerAttributes = DividerAttributes.NO_DIVIDER;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LayoutDirection {
        public final String description;
        public final int value;
        public static final LayoutDirection LOCALE = new LayoutDirection("LOCALE", 0);
        public static final LayoutDirection LEFT_TO_RIGHT = new LayoutDirection("LEFT_TO_RIGHT", 1);
        public static final LayoutDirection RIGHT_TO_LEFT = new LayoutDirection("RIGHT_TO_LEFT", 2);
        public static final LayoutDirection TOP_TO_BOTTOM = new LayoutDirection("TOP_TO_BOTTOM", 3);
        public static final LayoutDirection BOTTOM_TO_TOP = new LayoutDirection("BOTTOM_TO_TOP", 4);

        public LayoutDirection(String str, int i) {
            this.description = str;
            this.value = i;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof LayoutDirection)) {
                return false;
            }
            LayoutDirection layoutDirection = (LayoutDirection) obj;
            return this.description.equals(layoutDirection.description) && this.value == layoutDirection.value;
        }

        public final int hashCode() {
            return (this.description.hashCode() * 31) + this.value;
        }

        public final String toString() {
            return this.description;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SplitType {
        public final String description;
        public final float value;
        public static final SplitType SPLIT_TYPE_EXPAND = new SplitType("expandContainers", 0.0f);
        public static final SplitType SPLIT_TYPE_EQUAL = Companion.ratio(0.5f);
        public static final SplitType SPLIT_TYPE_HINGE = new SplitType("hinge", -1.0f);

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public abstract class Companion {
            public static SplitType ratio(float f) {
                Float fValueOf = Float.valueOf(f);
                VerificationMode verificationMode = VerificationMode.STRICT;
                ValidSpecification validSpecification = new ValidSpecification();
                validSpecification.value = fValueOf;
                validSpecification.tag = "SplitAttributes";
                validSpecification.verificationMode = verificationMode;
                VarHandle.storeStoreFence();
                SplitAttributes$SplitType$Companion$$ExternalSyntheticLambda0 splitAttributes$SplitType$Companion$$ExternalSyntheticLambda0 = new SplitAttributes$SplitType$Companion$$ExternalSyntheticLambda0();
                splitAttributes$SplitType$Companion$$ExternalSyntheticLambda0.f$0 = f;
                VarHandle.storeStoreFence();
                Object obj = validSpecification.value;
                SpecificationComputer specificationComputer = validSpecification;
                if (!((Boolean) splitAttributes$SplitType$Companion$$ExternalSyntheticLambda0.invoke(obj)).booleanValue()) {
                    String str = validSpecification.tag;
                    VerificationMode verificationMode2 = validSpecification.verificationMode;
                    FailedSpecification failedSpecification = new FailedSpecification();
                    failedSpecification.value = obj;
                    failedSpecification.tag = str;
                    failedSpecification.message = "Ratio must be in range (0.0, 1.0). Use SplitType.expandContainers() instead of 0 or 1.";
                    failedSpecification.verificationMode = verificationMode2;
                    WindowStrictModeException windowStrictModeException = new WindowStrictModeException("Ratio must be in range (0.0, 1.0). Use SplitType.expandContainers() instead of 0 or 1. value: " + obj);
                    windowStrictModeException.setStackTrace((StackTraceElement[]) ArraysKt.drop(2, windowStrictModeException.getStackTrace()).toArray(new StackTraceElement[0]));
                    failedSpecification.exception = windowStrictModeException;
                    VarHandle.storeStoreFence();
                    specificationComputer = failedSpecification;
                }
                Object objCompute = specificationComputer.compute();
                objCompute.getClass();
                float fFloatValue = ((Number) objCompute).floatValue();
                return new SplitType("ratio:" + fFloatValue, fFloatValue);
            }
        }

        public SplitType(String str, float f) {
            this.description = str;
            this.value = f;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SplitType)) {
                return false;
            }
            SplitType splitType = (SplitType) obj;
            return this.value == splitType.value && Intrinsics.areEqual(this.description, splitType.description);
        }

        public final int hashCode() {
            return (Float.hashCode(this.value) * 31) + this.description.hashCode();
        }

        public final String toString() {
            return this.description;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SplitAttributes)) {
            return false;
        }
        SplitAttributes splitAttributes = (SplitAttributes) obj;
        return Intrinsics.areEqual(this.splitType, splitAttributes.splitType) && Intrinsics.areEqual(this.layoutDirection, splitAttributes.layoutDirection) && Intrinsics.areEqual(this.animationParams, splitAttributes.animationParams) && Intrinsics.areEqual(this.dividerAttributes, splitAttributes.dividerAttributes);
    }

    public final int hashCode() {
        return this.dividerAttributes.hashCode() + ((this.animationParams.hashCode() + ((this.layoutDirection.hashCode() + (this.splitType.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SplitAttributes:{splitType=" + this.splitType + ", layoutDir=" + this.layoutDirection + ", animationParams=" + this.animationParams + ", dividerAttributes=" + this.dividerAttributes + " }";
    }
}
