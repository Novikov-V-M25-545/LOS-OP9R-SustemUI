package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.content.ContentGroup;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ColorKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.DropShadowKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.IntegerKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TextKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.model.animatable.AnimatableTextRangeSelector;
import com.airbnb.lottie.model.animatable.AnimatableTextStyle;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.model.content.TextRangeUnits;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.model.layer.TextLayer;
import com.airbnb.lottie.parser.DropShadowEffect;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CompositionLayer extends BaseLayer {
    public boolean clipToCompositionBounds;
    public Boolean hasMasks;
    public Boolean hasMatte;
    public final Paint layerPaint;
    public final List layers;
    public final RectF newClipRect;
    public float progress;
    public final RectF rect;
    public BaseKeyframeAnimation timeRemapping;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2, types: [androidx.collection.LongSparseArray] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.airbnb.lottie.model.layer.BaseLayer] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v3, types: [com.airbnb.lottie.model.layer.BaseLayer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v8, types: [com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$AnimationListener, com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.model.layer.TextLayer] */
    /* JADX WARN: Type inference failed for: r9v17, types: [com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation, com.airbnb.lottie.animation.keyframe.TextKeyframeAnimation] */
    /* JADX WARN: Type inference failed for: r9v20, types: [com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation] */
    /* JADX WARN: Type inference failed for: r9v23, types: [com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation] */
    /* JADX WARN: Type inference failed for: r9v26, types: [com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation] */
    /* JADX WARN: Type inference failed for: r9v29, types: [com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation] */
    /* JADX WARN: Type inference failed for: r9v32, types: [com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation, com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation] */
    /* JADX WARN: Type inference failed for: r9v35, types: [com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation, com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation] */
    /* JADX WARN: Type inference failed for: r9v38, types: [com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation] */
    /* JADX WARN: Type inference failed for: r9v41, types: [com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation] */
    public CompositionLayer(LottieDrawable lottieDrawable, Layer layer, List list, LottieComposition lottieComposition) {
        int i;
        BaseLayer baseLayer;
        ?? compositionLayer;
        AnimatableTextRangeSelector animatableTextRangeSelector;
        AnimatableTextRangeSelector animatableTextRangeSelector2;
        AnimatableIntegerValue animatableIntegerValue;
        AnimatableTextRangeSelector animatableTextRangeSelector3;
        AnimatableIntegerValue animatableIntegerValue2;
        AnimatableTextRangeSelector animatableTextRangeSelector4;
        AnimatableIntegerValue animatableIntegerValue3;
        AnimatableTextStyle animatableTextStyle;
        AnimatableIntegerValue animatableIntegerValue4;
        AnimatableTextStyle animatableTextStyle2;
        AnimatableFloatValue animatableFloatValue;
        AnimatableTextStyle animatableTextStyle3;
        AnimatableFloatValue animatableFloatValue2;
        AnimatableTextStyle animatableTextStyle4;
        AnimatableColorValue animatableColorValue;
        AnimatableTextStyle animatableTextStyle5;
        AnimatableColorValue animatableColorValue2;
        super(lottieDrawable, layer);
        this.layers = new ArrayList();
        this.rect = new RectF();
        this.newClipRect = new RectF();
        this.layerPaint = new Paint();
        this.clipToCompositionBounds = true;
        AnimatableFloatValue animatableFloatValue3 = layer.timeRemapping;
        if (animatableFloatValue3 != null) {
            FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation = animatableFloatValue3.createAnimation();
            this.timeRemapping = floatKeyframeAnimationCreateAnimation;
            addAnimation(floatKeyframeAnimationCreateAnimation);
            this.timeRemapping.addUpdateListener(this);
        } else {
            this.timeRemapping = null;
        }
        ?? longSparseArray = new LongSparseArray(((ArrayList) lottieComposition.layers).size());
        int size = list.size() - 1;
        ?? r3 = 0;
        while (true) {
            if (size < 0) {
                break;
            }
            Layer layer2 = (Layer) list.get(size);
            Layer.LayerType layerType = layer2.layerType;
            String str = layer2.refId;
            int iOrdinal = layerType.ordinal();
            if (iOrdinal == 0) {
                compositionLayer = new CompositionLayer(lottieDrawable, layer2, (List) lottieComposition.precomps.get(str), lottieComposition);
            } else if (iOrdinal == 1) {
                SolidLayer solidLayer = new SolidLayer(lottieDrawable, layer2);
                solidLayer.rect = new RectF();
                LPaint lPaint = new LPaint();
                solidLayer.paint = lPaint;
                solidLayer.points = new float[8];
                solidLayer.path = new Path();
                solidLayer.layerModel = layer2;
                lPaint.setAlpha(0);
                lPaint.setStyle(Paint.Style.FILL);
                lPaint.setColor(layer2.solidColor);
                VarHandle.storeStoreFence();
                compositionLayer = solidLayer;
            } else if (iOrdinal == 2) {
                ImageLayer imageLayer = new ImageLayer(lottieDrawable, layer2);
                imageLayer.paint = new LPaint(3);
                imageLayer.src = new Rect();
                imageLayer.dst = new Rect();
                LottieComposition lottieComposition2 = lottieDrawable.composition;
                imageLayer.lottieImageAsset = lottieComposition2 == null ? null : (LottieImageAsset) lottieComposition2.getImages().get(str);
                DropShadowEffect dropShadowEffect = imageLayer.layerModel.dropShadowEffect;
                if (dropShadowEffect != null) {
                    imageLayer.dropShadowAnimation = new DropShadowKeyframeAnimation(imageLayer, imageLayer, dropShadowEffect);
                }
                VarHandle.storeStoreFence();
                compositionLayer = imageLayer;
            } else if (iOrdinal == 3) {
                compositionLayer = new NullLayer(lottieDrawable, layer2);
            } else if (iOrdinal == 4) {
                ShapeLayer shapeLayer = new ShapeLayer(lottieDrawable, layer2);
                shapeLayer.compositionLayer = this;
                ContentGroup contentGroup = new ContentGroup(lottieDrawable, shapeLayer, new ShapeGroup("__container", layer2.shapes, false), lottieComposition);
                shapeLayer.contentGroup = contentGroup;
                List list2 = Collections.EMPTY_LIST;
                contentGroup.setContents(list2, list2);
                VarHandle.storeStoreFence();
                compositionLayer = shapeLayer;
            } else if (iOrdinal != 5) {
                Logger.warning("Unknown layer type " + layer2.layerType);
                compositionLayer = 0;
            } else {
                ?? textLayer = new TextLayer(lottieDrawable, layer2);
                textLayer.stringBuilder = new StringBuilder(2);
                textLayer.rectF = new RectF();
                textLayer.matrix = new Matrix();
                TextLayer.AnonymousClass1 anonymousClass1 = new TextLayer.AnonymousClass1(1);
                anonymousClass1.setStyle(Paint.Style.FILL);
                textLayer.fillPaint = anonymousClass1;
                TextLayer.AnonymousClass1 anonymousClass12 = new TextLayer.AnonymousClass1(1);
                anonymousClass12.setStyle(Paint.Style.STROKE);
                textLayer.strokePaint = anonymousClass12;
                textLayer.contentsForCharacter = new HashMap();
                textLayer.codePointCache = new LongSparseArray((Object) null);
                textLayer.textSubLines = new ArrayList();
                textLayer.textRangeUnits = TextRangeUnits.INDEX;
                textLayer.lottieDrawable = lottieDrawable;
                textLayer.composition = layer2.composition;
                ?? textKeyframeAnimation = new TextKeyframeAnimation(layer2.text.keyframes);
                textLayer.textAnimation = textKeyframeAnimation;
                textKeyframeAnimation.addUpdateListener(textLayer);
                textLayer.addAnimation(textKeyframeAnimation);
                AnimatableTextProperties animatableTextProperties = layer2.textProperties;
                if (animatableTextProperties != null && (animatableTextStyle5 = animatableTextProperties.textStyle) != null && (animatableColorValue2 = animatableTextStyle5.color) != null) {
                    ?? CreateAnimation = animatableColorValue2.createAnimation();
                    textLayer.colorAnimation = (ColorKeyframeAnimation) CreateAnimation;
                    CreateAnimation.addUpdateListener(textLayer);
                    textLayer.addAnimation(CreateAnimation);
                }
                if (animatableTextProperties != null && (animatableTextStyle4 = animatableTextProperties.textStyle) != null && (animatableColorValue = animatableTextStyle4.stroke) != null) {
                    ?? CreateAnimation2 = animatableColorValue.createAnimation();
                    textLayer.strokeColorAnimation = (ColorKeyframeAnimation) CreateAnimation2;
                    CreateAnimation2.addUpdateListener(textLayer);
                    textLayer.addAnimation(CreateAnimation2);
                }
                if (animatableTextProperties != null && (animatableTextStyle3 = animatableTextProperties.textStyle) != null && (animatableFloatValue2 = animatableTextStyle3.strokeWidth) != null) {
                    ?? CreateAnimation3 = animatableFloatValue2.createAnimation();
                    textLayer.strokeWidthAnimation = CreateAnimation3;
                    CreateAnimation3.addUpdateListener(textLayer);
                    textLayer.addAnimation(CreateAnimation3);
                }
                if (animatableTextProperties != null && (animatableTextStyle2 = animatableTextProperties.textStyle) != null && (animatableFloatValue = animatableTextStyle2.tracking) != null) {
                    ?? CreateAnimation4 = animatableFloatValue.createAnimation();
                    textLayer.trackingAnimation = CreateAnimation4;
                    CreateAnimation4.addUpdateListener(textLayer);
                    textLayer.addAnimation(CreateAnimation4);
                }
                if (animatableTextProperties != null && (animatableTextStyle = animatableTextProperties.textStyle) != null && (animatableIntegerValue4 = animatableTextStyle.opacity) != null) {
                    ?? CreateAnimation5 = animatableIntegerValue4.createAnimation();
                    textLayer.opacityAnimation = (IntegerKeyframeAnimation) CreateAnimation5;
                    CreateAnimation5.addUpdateListener(textLayer);
                    textLayer.addAnimation(CreateAnimation5);
                }
                if (animatableTextProperties != null && (animatableTextRangeSelector4 = animatableTextProperties.rangeSelector) != null && (animatableIntegerValue3 = animatableTextRangeSelector4.start) != null) {
                    ?? CreateAnimation6 = animatableIntegerValue3.createAnimation();
                    textLayer.textRangeStartAnimation = (IntegerKeyframeAnimation) CreateAnimation6;
                    CreateAnimation6.addUpdateListener(textLayer);
                    textLayer.addAnimation(CreateAnimation6);
                }
                if (animatableTextProperties != null && (animatableTextRangeSelector3 = animatableTextProperties.rangeSelector) != null && (animatableIntegerValue2 = animatableTextRangeSelector3.end) != null) {
                    ?? CreateAnimation7 = animatableIntegerValue2.createAnimation();
                    textLayer.textRangeEndAnimation = (IntegerKeyframeAnimation) CreateAnimation7;
                    CreateAnimation7.addUpdateListener(textLayer);
                    textLayer.addAnimation(CreateAnimation7);
                }
                if (animatableTextProperties != null && (animatableTextRangeSelector2 = animatableTextProperties.rangeSelector) != null && (animatableIntegerValue = animatableTextRangeSelector2.offset) != null) {
                    ?? CreateAnimation8 = animatableIntegerValue.createAnimation();
                    textLayer.textRangeOffsetAnimation = (IntegerKeyframeAnimation) CreateAnimation8;
                    CreateAnimation8.addUpdateListener(textLayer);
                    textLayer.addAnimation(CreateAnimation8);
                }
                if (animatableTextProperties != null && (animatableTextRangeSelector = animatableTextProperties.rangeSelector) != null) {
                    textLayer.textRangeUnits = animatableTextRangeSelector.units;
                }
                VarHandle.storeStoreFence();
                compositionLayer = textLayer;
            }
            if (compositionLayer != 0) {
                longSparseArray.put(compositionLayer.layerModel.layerId, compositionLayer);
                if (r3 != 0) {
                    r3.matteLayer = compositionLayer;
                    r3 = 0;
                } else {
                    this.layers.add(0, compositionLayer);
                    int iOrdinal2 = layer2.matteType.ordinal();
                    if (iOrdinal2 == 1 || iOrdinal2 == 2) {
                        r3 = compositionLayer;
                    }
                }
            }
            size--;
            r3 = r3;
        }
        for (i = 0; i < longSparseArray.size(); i++) {
            BaseLayer baseLayer2 = (BaseLayer) longSparseArray.get(longSparseArray.keyAt(i));
            if (baseLayer2 != null && (baseLayer = (BaseLayer) longSparseArray.get(baseLayer2.layerModel.parentId)) != null) {
                baseLayer2.parentLayer = baseLayer;
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.model.KeyPathElement
    public final void addValueCallback(LottieValueCallback lottieValueCallback, Object obj) {
        super.addValueCallback(lottieValueCallback, obj);
        if (obj == LottieProperty.TIME_REMAP) {
            if (lottieValueCallback == null) {
                BaseKeyframeAnimation baseKeyframeAnimation = this.timeRemapping;
                if (baseKeyframeAnimation != null) {
                    baseKeyframeAnimation.setValueCallback(null);
                    return;
                }
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback, null);
            this.timeRemapping = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.addUpdateListener(this);
            addAnimation(this.timeRemapping);
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    public final void drawLayer(Canvas canvas, Matrix matrix, int i) {
        if (L.traceEnabled) {
            L.beginSection("CompositionLayer#draw");
        }
        RectF rectF = this.newClipRect;
        Layer layer = this.layerModel;
        rectF.set(0.0f, 0.0f, layer.preCompWidth, layer.preCompHeight);
        matrix.mapRect(this.newClipRect);
        boolean z = this.lottieDrawable.isApplyingOpacityToLayersEnabled && ((ArrayList) this.layers).size() > 1 && i != 255;
        if (z) {
            this.layerPaint.setAlpha(i);
            Utils.saveLayerCompat$1(canvas, this.newClipRect, this.layerPaint);
        } else {
            canvas.save();
        }
        if (z) {
            i = 255;
        }
        for (int size = ((ArrayList) this.layers).size() - 1; size >= 0; size--) {
            if (((this.clipToCompositionBounds || !"__container".equals(layer.layerName)) && !this.newClipRect.isEmpty()) ? canvas.clipRect(this.newClipRect) : true) {
                ((BaseLayer) ((ArrayList) this.layers).get(size)).draw(canvas, matrix, i);
            }
        }
        canvas.restore();
        if (L.traceEnabled) {
            L.endSection("CompositionLayer#draw");
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.animation.content.DrawingContent
    public final void getBounds(RectF rectF, Matrix matrix, boolean z) {
        super.getBounds(rectF, matrix, z);
        for (int size = ((ArrayList) this.layers).size() - 1; size >= 0; size--) {
            this.rect.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((BaseLayer) ((ArrayList) this.layers).get(size)).getBounds(this.rect, this.boundsMatrix, true);
            rectF.union(this.rect);
        }
    }

    public final boolean hasMasks() {
        if (this.hasMasks == null) {
            for (int size = ((ArrayList) this.layers).size() - 1; size >= 0; size--) {
                BaseLayer baseLayer = (BaseLayer) ((ArrayList) this.layers).get(size);
                if (baseLayer instanceof ShapeLayer) {
                    if (baseLayer.hasMasksOnThisLayer()) {
                        this.hasMasks = Boolean.TRUE;
                        return true;
                    }
                } else if ((baseLayer instanceof CompositionLayer) && ((CompositionLayer) baseLayer).hasMasks()) {
                    this.hasMasks = Boolean.TRUE;
                    return true;
                }
            }
            this.hasMasks = Boolean.FALSE;
        }
        return this.hasMasks.booleanValue();
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    public final void resolveChildKeyPath(KeyPath keyPath, int i, List list, KeyPath keyPath2) {
        for (int i2 = 0; i2 < ((ArrayList) this.layers).size(); i2++) {
            ((BaseLayer) ((ArrayList) this.layers).get(i2)).resolveKeyPath(keyPath, i, list, keyPath2);
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    public final void setOutlineMasksAndMattes(boolean z) {
        super.setOutlineMasksAndMattes(z);
        Iterator it = this.layers.iterator();
        while (it.hasNext()) {
            ((BaseLayer) it.next()).setOutlineMasksAndMattes(z);
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    public final void setProgress(float f) {
        if (L.traceEnabled) {
            L.beginSection("CompositionLayer#setProgress");
        }
        this.progress = f;
        super.setProgress(f);
        BaseKeyframeAnimation baseKeyframeAnimation = this.timeRemapping;
        Layer layer = this.layerModel;
        if (baseKeyframeAnimation != null) {
            LottieComposition lottieComposition = this.lottieDrawable.composition;
            f = ((((Float) baseKeyframeAnimation.getValue()).floatValue() * layer.composition.frameRate) - layer.composition.startFrame) / ((lottieComposition.endFrame - lottieComposition.startFrame) + 0.01f);
        }
        if (this.timeRemapping == null) {
            float f2 = layer.startFrame;
            LottieComposition lottieComposition2 = layer.composition;
            f -= f2 / (lottieComposition2.endFrame - lottieComposition2.startFrame);
        }
        if (layer.timeStretch != 0.0f && !"__container".equals(layer.layerName)) {
            f /= layer.timeStretch;
        }
        for (int size = ((ArrayList) this.layers).size() - 1; size >= 0; size--) {
            ((BaseLayer) ((ArrayList) this.layers).get(size)).setProgress(f);
        }
        if (L.traceEnabled) {
            L.endSection("CompositionLayer#setProgress");
        }
    }
}
