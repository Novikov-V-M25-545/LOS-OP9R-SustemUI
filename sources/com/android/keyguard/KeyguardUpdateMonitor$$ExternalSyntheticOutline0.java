package com.android.keyguard;

import java.io.PrintWriter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class KeyguardUpdateMonitor$$ExternalSyntheticOutline0 {
    public static StringBuilder m(PrintWriter printWriter, String str, String str2) {
        printWriter.println(str);
        return new StringBuilder(str2);
    }

    public static StringBuilder m(StringBuilder sb, int i, PrintWriter printWriter, String str) {
        sb.append(i);
        printWriter.println(sb.toString());
        return new StringBuilder(str);
    }

    public static StringBuilder m(StringBuilder sb, boolean z, PrintWriter printWriter, String str) {
        sb.append(z);
        printWriter.println(sb.toString());
        return new StringBuilder(str);
    }

    public static void m(StringBuilder sb, boolean z, PrintWriter printWriter) {
        sb.append(z);
        printWriter.println(sb.toString());
    }
}
