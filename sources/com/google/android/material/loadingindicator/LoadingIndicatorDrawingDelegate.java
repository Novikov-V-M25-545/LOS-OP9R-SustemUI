package com.google.android.material.loadingindicator;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.graphics.shapes.Morph;
import androidx.graphics.shapes.RoundedPolygon;
import com.google.android.material.shape.MaterialShapes;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LoadingIndicatorDrawingDelegate {
    public Path indicatorPath;
    public Matrix indicatorPathTransform;
    public LoadingIndicatorSpec specs;
    public static final RoundedPolygon[] INDETERMINATE_SHAPES = {MaterialShapes.normalize(MaterialShapes.SOFT_BURST, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), MaterialShapes.normalize(MaterialShapes.COOKIE_9, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), MaterialShapes.normalize(MaterialShapes.PENTAGON, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), MaterialShapes.normalize(MaterialShapes.PILL, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), MaterialShapes.normalize(MaterialShapes.SUNNY, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), MaterialShapes.normalize(MaterialShapes.COOKIE_4, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), MaterialShapes.normalize(MaterialShapes.OVAL, new RectF(-1.0f, -1.0f, 1.0f, 1.0f))};
    public static final Morph[] INDETERMINATE_MORPH_SEQUENCE = new Morph[7];

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IndicatorState {
        public int color;
        public float morphFraction;
        public float rotationDegree;
    }

    /* JADX WARN: Code restructure failed: missing block: B:150:0x04f5, code lost:
    
        throw new java.lang.IllegalArgumentException("Cutting point is expected to be between 0 and 1");
     */
    static {
        /*
            Method dump skipped, instruction units count: 1271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.loadingindicator.LoadingIndicatorDrawingDelegate.<clinit>():void");
    }
}
