package androidx.compose.material3;

import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.graphics.AndroidBlendMode_androidKt;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import com.android.systemui.common.ui.compose.IconKt$sam$androidx_compose_ui_graphics_ColorProducer$0;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class IconKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ IconKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
                SemanticsPropertiesKt.setContentDescription(semanticsConfiguration, (String) obj2);
                SemanticsPropertiesKt.m647setRolekuIjeqM(semanticsConfiguration, 5);
                return unit;
            case 1:
                CacheDrawScope cacheDrawScope = (CacheDrawScope) obj;
                GraphicsLayer graphicsLayerObtainGraphicsLayer = cacheDrawScope.obtainGraphicsLayer();
                CacheDrawScope.m348recordTdoYBX4$default(cacheDrawScope, graphicsLayerObtainGraphicsLayer, new IconKt$$ExternalSyntheticLambda6());
                long jMo260invoke0d7_KjU = ((IconKt$sam$androidx_compose_ui_graphics_ColorProducer$0) obj2).mo260invoke0d7_KjU();
                BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(new android.graphics.BlendModeColorFilter(ColorKt.m445toArgb8_81llA(jMo260invoke0d7_KjU), AndroidBlendMode_androidKt.m406toAndroidBlendModes9anfk8(5)));
                blendModeColorFilter.color = jMo260invoke0d7_KjU;
                blendModeColorFilter.blendMode = 5;
                VarHandle.storeStoreFence();
                graphicsLayerObtainGraphicsLayer.setColorFilter(blendModeColorFilter);
                IconKt$$ExternalSyntheticLambda1 iconKt$$ExternalSyntheticLambda1 = new IconKt$$ExternalSyntheticLambda1(2);
                iconKt$$ExternalSyntheticLambda1.f$0 = graphicsLayerObtainGraphicsLayer;
                VarHandle.storeStoreFence();
                return cacheDrawScope.onDrawWithContent(iconKt$$ExternalSyntheticLambda1);
            default:
                GraphicsLayerKt.drawLayer((ContentDrawScope) obj, (GraphicsLayer) obj2);
                return unit;
        }
    }
}
