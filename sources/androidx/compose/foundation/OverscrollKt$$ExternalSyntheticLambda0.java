package androidx.compose.foundation;

import android.content.Context;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.runtime.CompositionLocalMapKt;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class OverscrollKt$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PersistentCompositionLocalHashMap persistentCompositionLocalHashMap = (PersistentCompositionLocalHashMap) obj;
        int i = AndroidOverscroll_androidKt.$r8$clinit;
        StaticProvidableCompositionLocal staticProvidableCompositionLocal = AndroidCompositionLocals_androidKt.LocalContext;
        persistentCompositionLocalHashMap.getClass();
        Context context = (Context) CompositionLocalMapKt.read(persistentCompositionLocalHashMap, staticProvidableCompositionLocal);
        Density density = (Density) CompositionLocalMapKt.read(persistentCompositionLocalHashMap, CompositionLocalsKt.getLocalDensity());
        OverscrollConfiguration overscrollConfiguration = (OverscrollConfiguration) CompositionLocalMapKt.read(persistentCompositionLocalHashMap, OverscrollConfiguration_androidKt.LocalOverscrollConfiguration);
        if (overscrollConfiguration == null) {
            return null;
        }
        long j = overscrollConfiguration.glowColor;
        PaddingValuesImpl paddingValuesImpl = overscrollConfiguration.drawPadding;
        AndroidEdgeEffectOverscrollFactory androidEdgeEffectOverscrollFactory = new AndroidEdgeEffectOverscrollFactory();
        androidEdgeEffectOverscrollFactory.context = context;
        androidEdgeEffectOverscrollFactory.density = density;
        androidEdgeEffectOverscrollFactory.glowColor = j;
        androidEdgeEffectOverscrollFactory.glowDrawPadding = paddingValuesImpl;
        VarHandle.storeStoreFence();
        return androidEdgeEffectOverscrollFactory;
    }
}
