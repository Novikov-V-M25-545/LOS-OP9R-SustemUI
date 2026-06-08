package androidx.window.embedding;

import android.os.Bundle;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.window.embedding.EmbeddingBounds;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ActivityEmbeddingOptionsImpl {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static EmbeddingBounds.Dimension getDimension(Bundle bundle, String str) {
        Bundle bundle2 = bundle.getBundle(str);
        bundle2.getClass();
        String string = bundle2.getString("androidx.window.embedding.EmbeddingBounds.dimension_type");
        if (string != null) {
            switch (string.hashCode()) {
                case -1939100487:
                    if (string.equals("expanded")) {
                        return EmbeddingBounds.Dimension.DIMENSION_EXPANDED;
                    }
                    break;
                case 99283243:
                    if (string.equals("hinge")) {
                        return EmbeddingBounds.Dimension.DIMENSION_HINGE;
                    }
                    break;
                case 106680966:
                    if (string.equals("pixel")) {
                        EmbeddingBounds.Dimension.Ratio ratio = EmbeddingBounds.Dimension.DIMENSION_EXPANDED;
                        int i = bundle2.getInt("androidx.window.embedding.EmbeddingBounds.dimension_value");
                        EmbeddingBounds.Dimension.Pixel pixel = new EmbeddingBounds.Dimension.Pixel(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "dimension in pixel:"));
                        pixel.value = i;
                        if (i < 1) {
                            throw new IllegalArgumentException("Pixel value must be a positive integer.");
                        }
                        VarHandle.storeStoreFence();
                        return pixel;
                    }
                    break;
                case 108285963:
                    if (string.equals("ratio")) {
                        EmbeddingBounds.Dimension.Ratio ratio2 = EmbeddingBounds.Dimension.DIMENSION_EXPANDED;
                        return new EmbeddingBounds.Dimension.Ratio(bundle2.getFloat("androidx.window.embedding.EmbeddingBounds.dimension_value"));
                    }
                    break;
            }
        }
        throw new IllegalArgumentException(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Illegal type ", string));
    }

    public static OverlayAttributes getOverlayAttributes$window_release(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("androidx.window.embedding.EmbeddingBounds");
        EmbeddingBounds embeddingBounds = bundle2 == null ? null : new EmbeddingBounds(new EmbeddingBounds.Alignment(bundle2.getInt("androidx.window.embedding.EmbeddingBounds.alignment")), getDimension(bundle2, "androidx.window.embedding.EmbeddingBounds.width"), getDimension(bundle2, "androidx.window.embedding.EmbeddingBounds.height"));
        if (embeddingBounds == null) {
            return null;
        }
        OverlayAttributes overlayAttributes = new OverlayAttributes();
        overlayAttributes.bounds = embeddingBounds;
        VarHandle.storeStoreFence();
        return overlayAttributes;
    }
}
