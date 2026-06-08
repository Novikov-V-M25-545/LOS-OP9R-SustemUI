package androidx.compose.material3;

import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.DpCornerSize;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import com.android.app.viewcapture.data.ViewNode;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ShapesKt {
    public static final StaticProvidableCompositionLocal LocalShapes = new StaticProvidableCompositionLocal(new ShapesKt$$ExternalSyntheticLambda0());

    public static final Shape getValue(ShapeKeyTokens shapeKeyTokens, Composer composer) {
        Shape shapeCopy$default;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.<get-value> (Shapes.kt:387)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-shapes> (MaterialTheme.kt:138)");
        }
        Shapes shapes = (Shapes) composer.consume(LocalShapes);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        switch (shapeKeyTokens.ordinal()) {
            case 0:
                shapeCopy$default = shapes.extraExtraLarge;
                break;
            case 1:
                shapeCopy$default = shapes.extraLarge;
                break;
            case 2:
                shapeCopy$default = shapes.extraLargeIncreased;
                break;
            case 3:
                shapeCopy$default = top$default(shapes.extraLarge);
                break;
            case 4:
                shapeCopy$default = shapes.extraSmall;
                break;
            case 5:
                shapeCopy$default = top$default(shapes.extraSmall);
                break;
            case 6:
                shapeCopy$default = RoundedCornerShapeKt.CircleShape;
                break;
            case 7:
                shapeCopy$default = shapes.large;
                break;
            case 8:
                CornerBasedShape cornerBasedShape = shapes.large;
                DpCornerSize dpCornerSize = ShapeDefaults.CornerNone;
                shapeCopy$default = CornerBasedShape.copy$default(cornerBasedShape, dpCornerSize, null, null, dpCornerSize, 6);
                break;
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                shapeCopy$default = shapes.largeIncreased;
                break;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                CornerBasedShape cornerBasedShape2 = shapes.large;
                DpCornerSize dpCornerSize2 = ShapeDefaults.CornerNone;
                shapeCopy$default = CornerBasedShape.copy$default(cornerBasedShape2, null, dpCornerSize2, dpCornerSize2, null, 9);
                break;
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                shapeCopy$default = top$default(shapes.large);
                break;
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                shapeCopy$default = shapes.medium;
                break;
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                shapeCopy$default = RectangleShapeKt.RectangleShape;
                break;
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                shapeCopy$default = shapes.small;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return shapeCopy$default;
    }

    public static RoundedCornerShape top$default(CornerBasedShape cornerBasedShape) {
        DpCornerSize dpCornerSize = ShapeDefaults.CornerNone;
        return CornerBasedShape.copy$default(cornerBasedShape, null, null, dpCornerSize, dpCornerSize, 3);
    }
}
