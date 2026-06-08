package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.vector.PathParser;
import androidx.compose.ui.graphics.vector.PathParserKt;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PathSvgKt {
    public static final void addSvg(AndroidPath androidPath, String str) {
        PathParser pathParser = new PathParser();
        ArrayList arrayList = pathParser.nodes;
        if (arrayList == null) {
            arrayList = new ArrayList();
            pathParser.nodes = arrayList;
        } else {
            arrayList.clear();
        }
        pathParser.pathStringToNodes(str, arrayList);
        ArrayList arrayList2 = pathParser.nodes;
        if (arrayList2 != null) {
            PathParserKt.toPath(arrayList2, androidPath);
        } else {
            AndroidPath_androidKt.Path();
        }
    }
}
