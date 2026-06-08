package androidx.compose.animation.graphics.res;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.compose.animation.graphics.vector.AnimatedImageVector;
import androidx.compose.animation.graphics.vector.compat.AndroidVectorResources;
import androidx.compose.animation.graphics.vector.compat.XmlAnimatedVectorParser_androidKt;
import androidx.compose.animation.graphics.vector.compat.XmlPullParserUtils_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.vector.compat.XmlVectorParser_androidKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.VectorResources_androidKt;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AnimatedVectorResources_androidKt {
    public static final AnimatedImageVector animatedVectorResource(int i, Composer composer, int i2) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.animation.graphics.res.animatedVectorResource (AnimatedVectorResources.android.kt:40)");
        }
        Context context = (Context) composer.consume(AndroidCompositionLocals_androidKt.LocalContext);
        Resources resources = (Resources) composer.consume(AndroidCompositionLocals_androidKt.LocalResources);
        Resources.Theme theme = context.getTheme();
        boolean z = (((i2 & 112) ^ 48) > 32 && composer.changed(i)) || (i2 & 48) == 32;
        Object objRememberedValue = composer.rememberedValue();
        if (z || objRememberedValue == Composer.Companion.getEmpty()) {
            XmlResourceParser xml = resources.getXml(i);
            XmlPullParserUtils_androidKt.seekToStartTag(xml);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            int[] iArr = AndroidVectorResources.STYLEABLE_ANIMATED_VECTOR_DRAWABLE;
            if (theme == null || (typedArrayObtainAttributes = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr, 0, 0)) == null) {
                typedArrayObtainAttributes = resources.obtainAttributes(attributeSetAsAttributeSet, iArr);
            }
            try {
                int resourceId = typedArrayObtainAttributes.getResourceId(0, 0);
                ArrayList arrayList = new ArrayList();
                xml.next();
                while (!XmlPullParserUtils_androidKt.isAtEnd(xml) && (xml.getEventType() != 3 || !Intrinsics.areEqual(xml.getName(), "animated-vector"))) {
                    if (xml.getEventType() == 2 && Intrinsics.areEqual(xml.getName(), "target")) {
                        arrayList.add(XmlAnimatedVectorParser_androidKt.parseAnimatedVectorTarget(resources, theme, attributeSetAsAttributeSet));
                    }
                    xml.next();
                }
                TypedValue typedValue = new TypedValue();
                resources.getValue(resourceId, typedValue, true);
                XmlResourceParser xml2 = resources.getXml(resourceId);
                XmlVectorParser_androidKt.seekToStartTag(xml2);
                AnimatedImageVector animatedImageVector = new AnimatedImageVector(VectorResources_androidKt.loadVectorResourceInner(theme, resources, xml2, typedValue.changingConfigurations).imageVector, arrayList);
                typedArrayObtainAttributes.recycle();
                composer.updateRememberedValue(animatedImageVector);
                objRememberedValue = animatedImageVector;
            } catch (Throwable th) {
                typedArrayObtainAttributes.recycle();
                throw th;
            }
        }
        AnimatedImageVector animatedImageVector2 = (AnimatedImageVector) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return animatedImageVector2;
    }
}
