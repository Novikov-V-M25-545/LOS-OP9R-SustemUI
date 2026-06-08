package com.airbnb.lottie.compose;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.unit.LayoutDirection;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieFeatureFlag;
import com.airbnb.lottie.RenderMode;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.layer.CompositionLayer;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.Iterator;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LottieAnimationKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Rect f$0;
    public /* synthetic */ ContentScale f$1;
    public /* synthetic */ LottieDynamicProperties f$11;
    public /* synthetic */ Context f$17;
    public /* synthetic */ Function0 f$18;
    public /* synthetic */ MutableState f$19;
    public /* synthetic */ Matrix f$3;
    public /* synthetic */ LottieDrawable f$4;
    public /* synthetic */ LottieComposition f$9;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Rect rect = this.f$0;
        ContentScale contentScale = this.f$1;
        Matrix matrix = this.f$3;
        LottieDrawable lottieDrawable = this.f$4;
        LottieComposition lottieComposition = this.f$9;
        LottieDynamicProperties lottieDynamicProperties = this.f$11;
        Context context = this.f$17;
        Function0 function0 = this.f$18;
        MutableState mutableState = this.f$19;
        DrawScope drawScope = (DrawScope) obj;
        Canvas canvas = drawScope.getDrawContext().getCanvas();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(rect.height())) & 4294967295L) | (((long) Float.floatToRawIntBits(rect.width())) << 32);
        long jRoundToInt = (((long) MathKt.roundToInt(Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() >> 32)))) << 32) | (((long) MathKt.roundToInt(Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() & 4294967295L)))) & 4294967295L);
        long jMo547computeScaleFactorH7hwNQA = contentScale.mo547computeScaleFactorH7hwNQA(jFloatToRawIntBits, drawScope.mo504getSizeNHjbRc());
        int i = (int) (jMo547computeScaleFactorH7hwNQA >> 32);
        int i2 = (int) (jMo547computeScaleFactorH7hwNQA & 4294967295L);
        long jIntBitsToFloat = (((long) ((int) (Float.intBitsToFloat(i2) * Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L))))) & 4294967295L) | (((long) ((int) (Float.intBitsToFloat(i) * Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32))))) << 32);
        float f = 1;
        long jRound = (((long) Math.round((f + 0.0f) * ((((int) (jRoundToInt & 4294967295L)) - ((int) (jIntBitsToFloat & 4294967295L))) / 2.0f))) & 4294967295L) | (((long) Math.round(((drawScope.getLayoutDirection() == LayoutDirection.Ltr ? 0.0f : (-1) * 0.0f) + f) * ((((int) (jRoundToInt >> 32)) - ((int) (jIntBitsToFloat >> 32))) / 2.0f))) << 32);
        matrix.reset();
        matrix.preTranslate((int) (jRound >> 32), (int) (jRound & 4294967295L));
        matrix.preScale(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        lottieDrawable.enableFeatureFlag(LottieFeatureFlag.MergePathsApi19, false);
        lottieDrawable.safeMode = false;
        lottieDrawable.renderMode = RenderMode.AUTOMATIC;
        lottieDrawable.computeRenderMode();
        AsyncUpdates asyncUpdates = AsyncUpdates.AUTOMATIC;
        lottieDrawable.asyncUpdates = asyncUpdates;
        lottieDrawable.setComposition(lottieComposition);
        Marker marker = null;
        if (lottieDrawable.fontMap != null) {
            lottieDrawable.fontMap = null;
            lottieDrawable.invalidateSelf();
        }
        if (lottieDynamicProperties != ((LottieDynamicProperties) mutableState.getValue())) {
            LottieDynamicProperties lottieDynamicProperties2 = (LottieDynamicProperties) mutableState.getValue();
            if (lottieDynamicProperties2 != null) {
                for (LottieDynamicProperty lottieDynamicProperty : lottieDynamicProperties2.intProperties) {
                    lottieDrawable.addValueCallback(lottieDynamicProperty.keyPath, lottieDynamicProperty.property, null);
                }
                for (LottieDynamicProperty lottieDynamicProperty2 : lottieDynamicProperties2.pointFProperties) {
                    lottieDrawable.addValueCallback(lottieDynamicProperty2.keyPath, lottieDynamicProperty2.property, null);
                }
                for (LottieDynamicProperty lottieDynamicProperty3 : lottieDynamicProperties2.floatProperties) {
                    lottieDrawable.addValueCallback(lottieDynamicProperty3.keyPath, lottieDynamicProperty3.property, null);
                }
                for (LottieDynamicProperty lottieDynamicProperty4 : lottieDynamicProperties2.scaleProperties) {
                    lottieDrawable.addValueCallback(lottieDynamicProperty4.keyPath, lottieDynamicProperty4.property, null);
                }
                for (LottieDynamicProperty lottieDynamicProperty5 : lottieDynamicProperties2.colorFilterProperties) {
                    lottieDrawable.addValueCallback(lottieDynamicProperty5.keyPath, lottieDynamicProperty5.property, null);
                }
                for (LottieDynamicProperty lottieDynamicProperty6 : lottieDynamicProperties2.intArrayProperties) {
                    lottieDrawable.addValueCallback(lottieDynamicProperty6.keyPath, lottieDynamicProperty6.property, null);
                }
                for (LottieDynamicProperty lottieDynamicProperty7 : lottieDynamicProperties2.typefaceProperties) {
                    lottieDrawable.addValueCallback(lottieDynamicProperty7.keyPath, lottieDynamicProperty7.property, null);
                }
                for (LottieDynamicProperty lottieDynamicProperty8 : lottieDynamicProperties2.bitmapProperties) {
                    lottieDrawable.addValueCallback(lottieDynamicProperty8.keyPath, lottieDynamicProperty8.property, null);
                }
                for (LottieDynamicProperty lottieDynamicProperty9 : lottieDynamicProperties2.charSequenceProperties) {
                    lottieDrawable.addValueCallback(lottieDynamicProperty9.keyPath, lottieDynamicProperty9.property, null);
                }
                for (LottieDynamicProperty lottieDynamicProperty10 : lottieDynamicProperties2.pathProperties) {
                    lottieDrawable.addValueCallback(lottieDynamicProperty10.keyPath, lottieDynamicProperty10.property, null);
                }
            }
            if (lottieDynamicProperties != null) {
                for (LottieDynamicProperty lottieDynamicProperty11 : lottieDynamicProperties.intProperties) {
                    KeyPath keyPath = lottieDynamicProperty11.keyPath;
                    Object obj2 = lottieDynamicProperty11.property;
                    final LottieDynamicProperty$$ExternalSyntheticLambda0 lottieDynamicProperty$$ExternalSyntheticLambda0 = lottieDynamicProperty11.callback;
                    lottieDrawable.addValueCallback(keyPath, obj2, new LottieValueCallback() { // from class: com.airbnb.lottie.compose.LottieDynamicPropertiesKt$toValueCallback$1
                        @Override // com.airbnb.lottie.value.LottieValueCallback
                        public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                            return lottieDynamicProperty$$ExternalSyntheticLambda0.f$0;
                        }
                    });
                }
                for (LottieDynamicProperty lottieDynamicProperty12 : lottieDynamicProperties.pointFProperties) {
                    KeyPath keyPath2 = lottieDynamicProperty12.keyPath;
                    Object obj3 = lottieDynamicProperty12.property;
                    final LottieDynamicProperty$$ExternalSyntheticLambda0 lottieDynamicProperty$$ExternalSyntheticLambda02 = lottieDynamicProperty12.callback;
                    lottieDrawable.addValueCallback(keyPath2, obj3, new LottieValueCallback() { // from class: com.airbnb.lottie.compose.LottieDynamicPropertiesKt$toValueCallback$1
                        @Override // com.airbnb.lottie.value.LottieValueCallback
                        public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                            return lottieDynamicProperty$$ExternalSyntheticLambda02.f$0;
                        }
                    });
                }
                for (LottieDynamicProperty lottieDynamicProperty13 : lottieDynamicProperties.floatProperties) {
                    KeyPath keyPath3 = lottieDynamicProperty13.keyPath;
                    Object obj4 = lottieDynamicProperty13.property;
                    final LottieDynamicProperty$$ExternalSyntheticLambda0 lottieDynamicProperty$$ExternalSyntheticLambda03 = lottieDynamicProperty13.callback;
                    lottieDrawable.addValueCallback(keyPath3, obj4, new LottieValueCallback() { // from class: com.airbnb.lottie.compose.LottieDynamicPropertiesKt$toValueCallback$1
                        @Override // com.airbnb.lottie.value.LottieValueCallback
                        public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                            return lottieDynamicProperty$$ExternalSyntheticLambda03.f$0;
                        }
                    });
                }
                for (LottieDynamicProperty lottieDynamicProperty14 : lottieDynamicProperties.scaleProperties) {
                    KeyPath keyPath4 = lottieDynamicProperty14.keyPath;
                    Object obj5 = lottieDynamicProperty14.property;
                    final LottieDynamicProperty$$ExternalSyntheticLambda0 lottieDynamicProperty$$ExternalSyntheticLambda04 = lottieDynamicProperty14.callback;
                    lottieDrawable.addValueCallback(keyPath4, obj5, new LottieValueCallback() { // from class: com.airbnb.lottie.compose.LottieDynamicPropertiesKt$toValueCallback$1
                        @Override // com.airbnb.lottie.value.LottieValueCallback
                        public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                            return lottieDynamicProperty$$ExternalSyntheticLambda04.f$0;
                        }
                    });
                }
                for (LottieDynamicProperty lottieDynamicProperty15 : lottieDynamicProperties.colorFilterProperties) {
                    KeyPath keyPath5 = lottieDynamicProperty15.keyPath;
                    Object obj6 = lottieDynamicProperty15.property;
                    final LottieDynamicProperty$$ExternalSyntheticLambda0 lottieDynamicProperty$$ExternalSyntheticLambda05 = lottieDynamicProperty15.callback;
                    lottieDrawable.addValueCallback(keyPath5, obj6, new LottieValueCallback() { // from class: com.airbnb.lottie.compose.LottieDynamicPropertiesKt$toValueCallback$1
                        @Override // com.airbnb.lottie.value.LottieValueCallback
                        public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                            return lottieDynamicProperty$$ExternalSyntheticLambda05.f$0;
                        }
                    });
                }
                for (LottieDynamicProperty lottieDynamicProperty16 : lottieDynamicProperties.intArrayProperties) {
                    KeyPath keyPath6 = lottieDynamicProperty16.keyPath;
                    Object obj7 = lottieDynamicProperty16.property;
                    final LottieDynamicProperty$$ExternalSyntheticLambda0 lottieDynamicProperty$$ExternalSyntheticLambda06 = lottieDynamicProperty16.callback;
                    lottieDrawable.addValueCallback(keyPath6, obj7, new LottieValueCallback() { // from class: com.airbnb.lottie.compose.LottieDynamicPropertiesKt$toValueCallback$1
                        @Override // com.airbnb.lottie.value.LottieValueCallback
                        public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                            return lottieDynamicProperty$$ExternalSyntheticLambda06.f$0;
                        }
                    });
                }
                for (LottieDynamicProperty lottieDynamicProperty17 : lottieDynamicProperties.typefaceProperties) {
                    KeyPath keyPath7 = lottieDynamicProperty17.keyPath;
                    Object obj8 = lottieDynamicProperty17.property;
                    final LottieDynamicProperty$$ExternalSyntheticLambda0 lottieDynamicProperty$$ExternalSyntheticLambda07 = lottieDynamicProperty17.callback;
                    lottieDrawable.addValueCallback(keyPath7, obj8, new LottieValueCallback() { // from class: com.airbnb.lottie.compose.LottieDynamicPropertiesKt$toValueCallback$1
                        @Override // com.airbnb.lottie.value.LottieValueCallback
                        public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                            return lottieDynamicProperty$$ExternalSyntheticLambda07.f$0;
                        }
                    });
                }
                for (LottieDynamicProperty lottieDynamicProperty18 : lottieDynamicProperties.bitmapProperties) {
                    KeyPath keyPath8 = lottieDynamicProperty18.keyPath;
                    Object obj9 = lottieDynamicProperty18.property;
                    final LottieDynamicProperty$$ExternalSyntheticLambda0 lottieDynamicProperty$$ExternalSyntheticLambda08 = lottieDynamicProperty18.callback;
                    lottieDrawable.addValueCallback(keyPath8, obj9, new LottieValueCallback() { // from class: com.airbnb.lottie.compose.LottieDynamicPropertiesKt$toValueCallback$1
                        @Override // com.airbnb.lottie.value.LottieValueCallback
                        public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                            return lottieDynamicProperty$$ExternalSyntheticLambda08.f$0;
                        }
                    });
                }
                for (LottieDynamicProperty lottieDynamicProperty19 : lottieDynamicProperties.charSequenceProperties) {
                    KeyPath keyPath9 = lottieDynamicProperty19.keyPath;
                    Object obj10 = lottieDynamicProperty19.property;
                    final LottieDynamicProperty$$ExternalSyntheticLambda0 lottieDynamicProperty$$ExternalSyntheticLambda09 = lottieDynamicProperty19.callback;
                    lottieDrawable.addValueCallback(keyPath9, obj10, new LottieValueCallback() { // from class: com.airbnb.lottie.compose.LottieDynamicPropertiesKt$toValueCallback$1
                        @Override // com.airbnb.lottie.value.LottieValueCallback
                        public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                            return lottieDynamicProperty$$ExternalSyntheticLambda09.f$0;
                        }
                    });
                }
                for (LottieDynamicProperty lottieDynamicProperty20 : lottieDynamicProperties.pathProperties) {
                    KeyPath keyPath10 = lottieDynamicProperty20.keyPath;
                    Object obj11 = lottieDynamicProperty20.property;
                    final LottieDynamicProperty$$ExternalSyntheticLambda0 lottieDynamicProperty$$ExternalSyntheticLambda010 = lottieDynamicProperty20.callback;
                    lottieDrawable.addValueCallback(keyPath10, obj11, new LottieValueCallback() { // from class: com.airbnb.lottie.compose.LottieDynamicPropertiesKt$toValueCallback$1
                        @Override // com.airbnb.lottie.value.LottieValueCallback
                        public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                            return lottieDynamicProperty$$ExternalSyntheticLambda010.f$0;
                        }
                    });
                }
            }
            mutableState.setValue(lottieDynamicProperties);
        }
        if (lottieDrawable.outlineMasksAndMattes) {
            lottieDrawable.outlineMasksAndMattes = false;
            CompositionLayer compositionLayer = lottieDrawable.compositionLayer;
            if (compositionLayer != null) {
                compositionLayer.setOutlineMasksAndMattes(false);
            }
        }
        lottieDrawable.isApplyingOpacityToLayersEnabled = false;
        lottieDrawable.maintainOriginalImageBounds = false;
        if (true != lottieDrawable.clipToCompositionBounds) {
            lottieDrawable.clipToCompositionBounds = true;
            CompositionLayer compositionLayer2 = lottieDrawable.compositionLayer;
            if (compositionLayer2 != null) {
                compositionLayer2.clipToCompositionBounds = true;
            }
            lottieDrawable.invalidateSelf();
        }
        if (lottieDrawable.clipTextToBoundingBox) {
            lottieDrawable.clipTextToBoundingBox = false;
            lottieDrawable.invalidateSelf();
        }
        Iterator it = LottieDrawable.ALLOWED_REDUCED_MOTION_MARKERS.iterator();
        while (it.hasNext()) {
            marker = lottieDrawable.composition.getMarker((String) it.next());
            if (marker != null) {
                break;
            }
        }
        if (lottieDrawable.animationsEnabled(context) || marker == null) {
            lottieDrawable.setProgress(((Number) function0.invoke()).floatValue());
        } else {
            lottieDrawable.setProgress(marker.startFrame);
        }
        lottieDrawable.setBounds(0, 0, rect.width(), rect.height());
        android.graphics.Canvas canvas2 = AndroidCanvas_androidKt.EmptyCanvas;
        android.graphics.Canvas canvas3 = ((AndroidCanvas) canvas).internalCanvas;
        CompositionLayer compositionLayer3 = lottieDrawable.compositionLayer;
        LottieComposition lottieComposition2 = lottieDrawable.composition;
        if (compositionLayer3 != null && lottieComposition2 != null) {
            AsyncUpdates asyncUpdates2 = lottieDrawable.asyncUpdates;
            if (asyncUpdates2 != null) {
                asyncUpdates = asyncUpdates2;
            }
            boolean z = asyncUpdates == AsyncUpdates.ENABLED;
            if (z) {
                try {
                    lottieDrawable.setProgressDrawLock.acquire();
                    if (lottieDrawable.shouldSetProgressBeforeDrawing()) {
                        lottieDrawable.setProgress(lottieDrawable.animator.getAnimatedValueAbsolute());
                    }
                } catch (InterruptedException unused) {
                    if (z) {
                        lottieDrawable.setProgressDrawLock.release();
                        if (compositionLayer3.progress != lottieDrawable.animator.getAnimatedValueAbsolute()) {
                        }
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    if (z) {
                        lottieDrawable.setProgressDrawLock.release();
                        if (compositionLayer3.progress != lottieDrawable.animator.getAnimatedValueAbsolute()) {
                            ((ThreadPoolExecutor) LottieDrawable.setProgressExecutor).execute(lottieDrawable.updateProgressRunnable);
                        }
                    }
                    throw th;
                }
            }
            if (lottieDrawable.useSoftwareRendering) {
                canvas3.save();
                canvas3.concat(matrix);
                lottieDrawable.renderAndDrawAsBitmap(canvas3, compositionLayer3);
                canvas3.restore();
            } else {
                compositionLayer3.draw(canvas3, matrix, lottieDrawable.alpha);
            }
            lottieDrawable.isDirty = false;
            if (z) {
                lottieDrawable.setProgressDrawLock.release();
                if (compositionLayer3.progress != lottieDrawable.animator.getAnimatedValueAbsolute()) {
                    ((ThreadPoolExecutor) LottieDrawable.setProgressExecutor).execute(lottieDrawable.updateProgressRunnable);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
