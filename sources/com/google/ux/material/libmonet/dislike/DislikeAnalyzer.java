package com.google.ux.material.libmonet.dislike;

import com.google.ux.material.libmonet.hct.Hct;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DislikeAnalyzer {
    public static Hct fixIfDisliked(Hct hct) {
        return (((((double) Math.round(hct.hue)) > 90.0d ? 1 : (((double) Math.round(hct.hue)) == 90.0d ? 0 : -1)) >= 0 && (((double) Math.round(hct.hue)) > 111.0d ? 1 : (((double) Math.round(hct.hue)) == 111.0d ? 0 : -1)) <= 0) && ((((double) Math.round(hct.chroma)) > 16.0d ? 1 : (((double) Math.round(hct.chroma)) == 16.0d ? 0 : -1)) > 0) && (((double) Math.round(hct.tone)) < 65.0d)) ? Hct.from(hct.hue, hct.chroma, 70.0d) : hct;
    }
}
