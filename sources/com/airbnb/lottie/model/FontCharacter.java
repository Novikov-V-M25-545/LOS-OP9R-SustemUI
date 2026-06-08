package com.airbnb.lottie.model;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FontCharacter {
    public char character;
    public String fontFamily;
    public List shapes;
    public String style;
    public double width;

    public static int hashFor(char c, String str, String str2) {
        return str2.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(c * 31, str, 31);
    }

    public final int hashCode() {
        return hashFor(this.character, this.fontFamily, this.style);
    }
}
