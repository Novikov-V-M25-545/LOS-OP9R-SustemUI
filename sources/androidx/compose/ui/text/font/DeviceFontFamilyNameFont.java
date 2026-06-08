package androidx.compose.ui.text.font;

import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceFontFamilyNameFont {
    public String familyName;
    public FontVariation$Settings variationSettings;
    public FontWeight weight;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceFontFamilyNameFont)) {
            return false;
        }
        DeviceFontFamilyNameFont deviceFontFamilyNameFont = (DeviceFontFamilyNameFont) obj;
        return Intrinsics.areEqual(this.familyName, deviceFontFamilyNameFont.familyName) && Intrinsics.areEqual(this.weight, deviceFontFamilyNameFont.weight) && this.variationSettings.equals(deviceFontFamilyNameFont.variationSettings);
    }

    public final int hashCode() {
        return this.variationSettings.settings.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(0, ((this.familyName.hashCode() * 31) + this.weight.weight) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Font(familyName=\"");
        sb.append((Object) ("DeviceFontFamilyName(name=" + this.familyName + ')'));
        sb.append("\", weight=");
        sb.append(this.weight);
        sb.append(", style=");
        sb.append((Object) "Normal");
        sb.append(')');
        return sb.toString();
    }
}
