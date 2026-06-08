package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.Easing;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PropertyValuesHolder2D extends PropertyValuesHolder {
    public Easing interpolator;
    public List pathData;
    public String xPropertyName;
    public String yPropertyName;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PropertyValuesHolder2D)) {
            return false;
        }
        PropertyValuesHolder2D propertyValuesHolder2D = (PropertyValuesHolder2D) obj;
        return Intrinsics.areEqual(this.xPropertyName, propertyValuesHolder2D.xPropertyName) && Intrinsics.areEqual(this.yPropertyName, propertyValuesHolder2D.yPropertyName) && Intrinsics.areEqual(this.pathData, propertyValuesHolder2D.pathData) && Intrinsics.areEqual(this.interpolator, propertyValuesHolder2D.interpolator);
    }

    public final int hashCode() {
        return this.interpolator.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.pathData, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.xPropertyName.hashCode() * 31, this.yPropertyName, 31), 31);
    }

    public final String toString() {
        return "PropertyValuesHolder2D(xPropertyName=" + this.xPropertyName + ", yPropertyName=" + this.yPropertyName + ", pathData=" + this.pathData + ", interpolator=" + this.interpolator + ')';
    }
}
