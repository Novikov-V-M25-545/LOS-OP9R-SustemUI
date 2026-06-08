package androidx.compose.material.icons.filled;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathNode;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.unit.Dp;
import java.util.ArrayList;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ExpandMoreKt {
    public static ImageVector _expandMore;

    public static final ImageVector getExpandMore() {
        ImageVector imageVector = _expandMore;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Filled.ExpandMore", Dp.m739constructorimpl(24.0f), Dp.m739constructorimpl(24.0f), 24.0f, 24.0f, 0L, 0, false, 96);
        EmptyList emptyList = VectorKt.EmptyPath;
        SolidColor solidColor = new SolidColor(Color.Black);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new PathNode.MoveTo(16.59f, 8.59f));
        arrayList.add(new PathNode.LineTo(12.0f, 13.17f));
        arrayList.add(new PathNode.LineTo(7.41f, 8.59f));
        arrayList.add(new PathNode.LineTo(6.0f, 10.0f));
        arrayList.add(new PathNode.RelativeLineTo(6.0f, 6.0f));
        arrayList.add(new PathNode.RelativeLineTo(6.0f, -6.0f));
        arrayList.add(PathNode.Close.INSTANCE);
        builder.m514addPathoIyEayM(arrayList, 0, "", solidColor, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
        ImageVector imageVectorBuild = builder.build();
        _expandMore = imageVectorBuild;
        return imageVectorBuild;
    }
}
