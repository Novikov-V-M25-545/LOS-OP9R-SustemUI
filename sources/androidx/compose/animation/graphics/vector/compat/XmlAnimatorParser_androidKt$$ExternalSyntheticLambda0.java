package androidx.compose.animation.graphics.vector.compat;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.graphics.vector.Keyframe;
import java.io.IOException;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class XmlAnimatorParser_androidKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ XmlPullParser f$0;
    public /* synthetic */ Resources f$1;
    public /* synthetic */ Resources.Theme f$2;
    public /* synthetic */ AttributeSet f$3;
    public /* synthetic */ Easing f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes;
        ValueType valueTypeInferValueType;
        XmlPullParser xmlPullParser = this.f$0;
        Resources resources = this.f$1;
        Resources.Theme theme = this.f$2;
        AttributeSet attributeSet = this.f$3;
        Easing easing = this.f$4;
        ValueType valueType = (ValueType) obj;
        List list = (List) obj2;
        ValueType valueType2 = XmlAnimatorParser_androidKt.FallbackValueType;
        xmlPullParser.next();
        ValueType valueType3 = null;
        while (!XmlPullParserUtils_androidKt.isAtEnd(xmlPullParser) && (xmlPullParser.getEventType() != 3 || !Intrinsics.areEqual(xmlPullParser.getName(), "propertyValuesHolder"))) {
            if (xmlPullParser.getEventType() == 2 && Intrinsics.areEqual(xmlPullParser.getName(), "keyframe")) {
                int[] iArr = AndroidVectorResources.STYLEABLE_KEYFRAME;
                if (theme == null || (typedArrayObtainAttributes = theme.obtainStyledAttributes(attributeSet, iArr, 0, 0)) == null) {
                    typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, iArr);
                }
                if (valueType == null) {
                    try {
                        valueTypeInferValueType = XmlAnimatorParser_androidKt.inferValueType(typedArrayObtainAttributes.getInt(2, 4), typedArrayObtainAttributes.peekValue(0).type);
                        if (valueTypeInferValueType == null) {
                            valueTypeInferValueType = valueType2;
                        }
                    } catch (Throwable th) {
                        typedArrayObtainAttributes.recycle();
                        throw th;
                    }
                } else {
                    valueTypeInferValueType = valueType;
                }
                Pair pair = new Pair(XmlAnimatorParser_androidKt.getKeyframe(typedArrayObtainAttributes, typedArrayObtainAttributes.getFloat(3, 0.0f), XmlAnimatorParser_androidKt.getInterpolator(typedArrayObtainAttributes, resources, theme, 1, easing), valueTypeInferValueType, 0), valueTypeInferValueType);
                typedArrayObtainAttributes.recycle();
                Keyframe keyframe = (Keyframe) pair.component1();
                ValueType valueType4 = (ValueType) pair.component2();
                if (valueType3 == null) {
                    valueType3 = valueType4;
                }
                list.add(keyframe);
            }
            xmlPullParser.next();
        }
        return valueType3 == null ? valueType == null ? valueType2 : valueType : valueType3;
    }
}
