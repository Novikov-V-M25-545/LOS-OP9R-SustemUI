package androidx.compose.ui.layout;

import androidx.compose.ui.layout.Placeable;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class RectRulersKt {
    public static final RectRulersImpl RectRulers(String str) {
        RectRulersImpl rectRulersImpl = new RectRulersImpl();
        rectRulersImpl.name = str;
        rectRulersImpl.left = new VerticalRuler(null);
        rectRulersImpl.top = new HorizontalRuler(null);
        rectRulersImpl.right = new VerticalRuler(null);
        rectRulersImpl.bottom = new HorizontalRuler(null);
        VarHandle.storeStoreFence();
        return rectRulersImpl;
    }

    public static final InnerRectRulers innermostOf(RectRulers... rectRulersArr) {
        InnerRectRulers innerRectRulers = new InnerRectRulers();
        innerRectRulers.rulers = rectRulersArr;
        int length = rectRulersArr.length;
        final VerticalRuler[] verticalRulerArr = new VerticalRuler[length];
        for (int i = 0; i < length; i++) {
            verticalRulerArr[i] = rectRulersArr[i].getLeft();
        }
        innerRectRulers.left = new VerticalRuler(new Function2() { // from class: androidx.compose.ui.layout.VerticalRuler$Companion$maxOf$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Float.valueOf(RulerKt.access$mergeRulerValues((Placeable.PlacementScope) obj, true, verticalRulerArr, ((Number) obj2).floatValue()));
            }
        });
        int length2 = rectRulersArr.length;
        final HorizontalRuler[] horizontalRulerArr = new HorizontalRuler[length2];
        for (int i2 = 0; i2 < length2; i2++) {
            horizontalRulerArr[i2] = rectRulersArr[i2].getTop();
        }
        innerRectRulers.top = new HorizontalRuler(new Function2() { // from class: androidx.compose.ui.layout.HorizontalRuler$Companion$maxOf$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Float.valueOf(RulerKt.access$mergeRulerValues((Placeable.PlacementScope) obj, true, horizontalRulerArr, ((Number) obj2).floatValue()));
            }
        });
        int length3 = rectRulersArr.length;
        final VerticalRuler[] verticalRulerArr2 = new VerticalRuler[length3];
        for (int i3 = 0; i3 < length3; i3++) {
            verticalRulerArr2[i3] = rectRulersArr[i3].getRight();
        }
        innerRectRulers.right = new VerticalRuler(new Function2() { // from class: androidx.compose.ui.layout.VerticalRuler$Companion$minOf$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Float.valueOf(RulerKt.access$mergeRulerValues((Placeable.PlacementScope) obj, false, verticalRulerArr2, ((Number) obj2).floatValue()));
            }
        });
        int length4 = rectRulersArr.length;
        final HorizontalRuler[] horizontalRulerArr2 = new HorizontalRuler[length4];
        for (int i4 = 0; i4 < length4; i4++) {
            horizontalRulerArr2[i4] = rectRulersArr[i4].getBottom();
        }
        innerRectRulers.bottom = new HorizontalRuler(new Function2() { // from class: androidx.compose.ui.layout.HorizontalRuler$Companion$minOf$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Float.valueOf(RulerKt.access$mergeRulerValues((Placeable.PlacementScope) obj, false, horizontalRulerArr2, ((Number) obj2).floatValue()));
            }
        });
        VarHandle.storeStoreFence();
        return innerRectRulers;
    }
}
