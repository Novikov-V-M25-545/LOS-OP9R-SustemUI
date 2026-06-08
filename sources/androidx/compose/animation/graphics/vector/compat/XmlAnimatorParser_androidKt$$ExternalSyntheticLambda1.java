package androidx.compose.animation.graphics.vector.compat;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class XmlAnimatorParser_androidKt$$ExternalSyntheticLambda1 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ValueType valueType = (ValueType) obj;
        return valueType == null ? XmlAnimatorParser_androidKt.FallbackValueType : valueType;
    }
}
