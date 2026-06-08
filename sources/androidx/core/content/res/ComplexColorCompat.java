package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.graphics.Shader;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ComplexColorCompat {
    public int mColor;
    public final ColorStateList mColorStateList;
    public final Shader mShader;

    public ComplexColorCompat(Shader shader, ColorStateList colorStateList, int i) {
        this.mShader = shader;
        this.mColorStateList = colorStateList;
        this.mColor = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0221, code lost:
    
        if (r20 == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0223, code lost:
    
        r0 = new androidx.core.content.res.GradientColorInflaterCompat$ColorStops();
        r0.mColors = new int[]{r6, r5, r12};
        r0.mOffsets = new float[]{0.0f, 0.5f, 1.0f};
        java.lang.invoke.VarHandle.storeStoreFence();
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x023a, code lost:
    
        r0 = new androidx.core.content.res.GradientColorInflaterCompat$ColorStops();
        r0.mColors = new int[]{r6, r12};
        r15 = 2;
        r0.mOffsets = new float[]{0.0f, 1.0f};
        java.lang.invoke.VarHandle.storeStoreFence();
        r14 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0251, code lost:
    
        if (r11 == r14) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0253, code lost:
    
        if (r11 == r15) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0255, code lost:
    
        r1 = r0.mColors;
        r0 = r0.mOffsets;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x025b, code lost:
    
        if (r10 == r14) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x025d, code lost:
    
        if (r10 == r15) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x025f, code lost:
    
        r2 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0270, code lost:
    
        r2 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0273, code lost:
    
        r2 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0276, code lost:
    
        r11 = new android.graphics.LinearGradient(r21, r22, r26, r27, r1, r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x027a, code lost:
    
        r11 = new android.graphics.SweepGradient(r8, r9, r0.mColors, r0.mOffsets);
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0288, code lost:
    
        if (r25 <= 0.0f) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x028a, code lost:
    
        r1 = r0.mColors;
        r0 = r0.mOffsets;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0291, code lost:
    
        if (r10 == 1) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0294, code lost:
    
        if (r10 == 2) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0296, code lost:
    
        r2 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02a5, code lost:
    
        r2 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02a8, code lost:
    
        r2 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x02ab, code lost:
    
        r11 = new android.graphics.RadialGradient(r8, r9, r25, r1, r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02b7, code lost:
    
        return new androidx.core.content.res.ComplexColorCompat(r11, null, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x02bf, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01e2, code lost:
    
        if (r13.size() <= 0) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01e4, code lost:
    
        r0 = new androidx.core.content.res.GradientColorInflaterCompat$ColorStops();
        r1 = r13.size();
        r0.mColors = new int[r1];
        r0.mOffsets = new float[r1];
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01f6, code lost:
    
        if (r2 >= r1) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01f8, code lost:
    
        r0.mColors[r2] = ((java.lang.Integer) r13.get(r2)).intValue();
        r0.mOffsets[r2] = ((java.lang.Float) r7.get(r2)).floatValue();
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0217, code lost:
    
        java.lang.invoke.VarHandle.storeStoreFence();
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x021b, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x021c, code lost:
    
        if (r0 == null) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x021e, code lost:
    
        r14 = 1;
        r15 = 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.core.content.res.ComplexColorCompat createFromXml(int r30, android.content.res.Resources.Theme r31, android.content.res.Resources r32) {
        /*
            Method dump skipped, instruction units count: 762
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.ComplexColorCompat.createFromXml(int, android.content.res.Resources$Theme, android.content.res.Resources):androidx.core.content.res.ComplexColorCompat");
    }

    public final boolean isStateful() {
        ColorStateList colorStateList;
        return this.mShader == null && (colorStateList = this.mColorStateList) != null && colorStateList.isStateful();
    }
}
