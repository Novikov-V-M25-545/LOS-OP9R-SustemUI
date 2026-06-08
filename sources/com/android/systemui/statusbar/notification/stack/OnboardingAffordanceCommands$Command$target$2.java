package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.commandline.ValueParser;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OnboardingAffordanceCommands$Command$target$2 implements ValueParser {
    public static final OnboardingAffordanceCommands$Command$target$2 INSTANCE = new OnboardingAffordanceCommands$Command$target$2();

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        if (r2.equals("summaries") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
    
        if (r2.equals("bundles") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0031, code lost:
    
        if (r2.equals("s") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0036, code lost:
    
        return com.android.systemui.statusbar.notification.stack.OnboardingAffordanceCommands.Target.Summarization;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003d, code lost:
    
        if (r2.equals("b") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0052, code lost:
    
        return com.android.systemui.statusbar.notification.stack.OnboardingAffordanceCommands.Target.Bundle;
     */
    @Override // com.android.systemui.statusbar.commandline.ValueParser
    /* JADX INFO: renamed from: parseValue-IoAF18A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo2284parseValueIoAF18A(java.lang.String r2) {
        /*
            r1 = this;
            int r1 = r2.hashCode()
            r0 = 98
            if (r1 == r0) goto L37
            r0 = 115(0x73, float:1.61E-43)
            if (r1 == r0) goto L2a
            r0 = 235331633(0xe06e031, float:1.662472E-30)
            if (r1 == r0) goto L21
            r0 = 1513825988(0x5a3b26c4, float:1.3169611E16)
            if (r1 == r0) goto L17
            goto L3f
        L17:
            java.lang.String r1 = "summaries"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L34
            goto L3f
        L21:
            java.lang.String r1 = "bundles"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L50
            goto L3f
        L2a:
            java.lang.String r1 = "s"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L34
            goto L3f
        L34:
            com.android.systemui.statusbar.notification.stack.OnboardingAffordanceCommands$Target r1 = com.android.systemui.statusbar.notification.stack.OnboardingAffordanceCommands.Target.Summarization
            return r1
        L37:
            java.lang.String r1 = "b"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L50
        L3f:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "unknown target: "
            java.lang.String r2 = r0.concat(r2)
            r1.<init>(r2)
            kotlin.Result$Failure r1 = kotlin.ResultKt.createFailure(r1)
            return r1
        L50:
            com.android.systemui.statusbar.notification.stack.OnboardingAffordanceCommands$Target r1 = com.android.systemui.statusbar.notification.stack.OnboardingAffordanceCommands.Target.Bundle
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.OnboardingAffordanceCommands$Command$target$2.mo2284parseValueIoAF18A(java.lang.String):java.lang.Object");
    }
}
