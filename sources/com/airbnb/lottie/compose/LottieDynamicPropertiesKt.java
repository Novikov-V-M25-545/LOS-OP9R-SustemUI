package com.airbnb.lottie.compose;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LottieDynamicPropertiesKt {
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.airbnb.lottie.compose.LottieDynamicProperties rememberLottieDynamicProperties(com.airbnb.lottie.compose.LottieDynamicProperty[] r13, androidx.compose.runtime.Composer r14) {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.compose.LottieDynamicPropertiesKt.rememberLottieDynamicProperties(com.airbnb.lottie.compose.LottieDynamicProperty[], androidx.compose.runtime.Composer):com.airbnb.lottie.compose.LottieDynamicProperties");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.airbnb.lottie.compose.LottieDynamicProperty rememberLottieDynamicProperty(java.lang.Object r2, java.lang.Object r3, java.lang.String[] r4, androidx.compose.runtime.Composer r5) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lb
            java.lang.String r0 = "com.airbnb.lottie.compose.rememberLottieDynamicProperty (LottieDynamicProperties.kt:46)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0)
        Lb:
            boolean r0 = r5.changed(r4)
            java.lang.Object r1 = r5.rememberedValue()
            if (r0 != 0) goto L1d
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L2c
        L1d:
            com.airbnb.lottie.model.KeyPath r1 = new com.airbnb.lottie.model.KeyPath
            int r0 = r4.length
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r0)
            java.lang.String[] r4 = (java.lang.String[]) r4
            r1.<init>(r4)
            r5.updateRememberedValue(r1)
        L2c:
            com.airbnb.lottie.model.KeyPath r1 = (com.airbnb.lottie.model.KeyPath) r1
            boolean r4 = r5.changed(r1)
            boolean r0 = r5.changed(r3)
            r4 = r4 | r0
            java.lang.Object r0 = r5.rememberedValue()
            if (r4 != 0) goto L45
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r0 != r4) goto L60
        L45:
            com.airbnb.lottie.compose.LottieDynamicProperty r0 = new com.airbnb.lottie.compose.LottieDynamicProperty
            com.airbnb.lottie.compose.LottieDynamicProperty$$ExternalSyntheticLambda0 r4 = new com.airbnb.lottie.compose.LottieDynamicProperty$$ExternalSyntheticLambda0
            r4.<init>()
            r4.f$0 = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.<init>()
            r0.property = r2
            r0.keyPath = r1
            r0.callback = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r0)
        L60:
            com.airbnb.lottie.compose.LottieDynamicProperty r0 = (com.airbnb.lottie.compose.LottieDynamicProperty) r0
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L6b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L6b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.compose.LottieDynamicPropertiesKt.rememberLottieDynamicProperty(java.lang.Object, java.lang.Object, java.lang.String[], androidx.compose.runtime.Composer):com.airbnb.lottie.compose.LottieDynamicProperty");
    }
}
