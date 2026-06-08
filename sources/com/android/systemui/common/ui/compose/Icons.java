package com.android.systemui.common.ui.compose;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.unit.Dp;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Icons {
    public static ImageVector _ChevronRight;

    public static ImageVector getChevronRight() {
        ImageVector imageVector = _ChevronRight;
        if (imageVector != null) {
            return imageVector;
        }
        float f = 24;
        ImageVector.Builder builder = new ImageVector.Builder("ChevronRight", Dp.m739constructorimpl(f), Dp.m739constructorimpl(f), 960.0f, 960.0f, 0L, 0, true, 96);
        SolidColor solidColor = new SolidColor(Color.Black);
        EmptyList emptyList = VectorKt.EmptyPath;
        PathBuilder pathBuilder = new PathBuilder();
        pathBuilder.moveTo(472.0f, 480.0f);
        pathBuilder.lineTo(332.0f, 340.0f);
        pathBuilder.quadToRelative(-18.0f, -18.0f, -18.0f, -44.0f);
        pathBuilder.reflectiveQuadToRelative(18.0f, -44.0f);
        pathBuilder.quadToRelative(18.0f, -18.0f, 44.0f, -18.0f);
        pathBuilder.reflectiveQuadToRelative(44.0f, 18.0f);
        pathBuilder.lineToRelative(183.0f, 183.0f);
        pathBuilder.quadToRelative(9.0f, 9.0f, 14.0f, 21.0f);
        pathBuilder.reflectiveQuadToRelative(5.0f, 24.0f);
        pathBuilder.quadToRelative(0.0f, 12.0f, -5.0f, 24.0f);
        pathBuilder.reflectiveQuadToRelative(-14.0f, 21.0f);
        pathBuilder.lineTo(420.0f, 708.0f);
        pathBuilder.quadToRelative(-18.0f, 18.0f, -44.0f, 18.0f);
        pathBuilder.reflectiveQuadToRelative(-44.0f, -18.0f);
        pathBuilder.quadToRelative(-18.0f, -18.0f, -18.0f, -44.0f);
        pathBuilder.reflectiveQuadToRelative(18.0f, -44.0f);
        pathBuilder.lineToRelative(140.0f, -140.0f);
        pathBuilder.close();
        builder.m514addPathoIyEayM(pathBuilder._nodes, 0, "", solidColor, 1.0f, null, 1.0f, 0.0f, 0, 0, 4.0f, 0.0f, 1.0f, 0.0f);
        ImageVector imageVectorBuild = builder.build();
        _ChevronRight = imageVectorBuild;
        return imageVectorBuild;
    }
}
