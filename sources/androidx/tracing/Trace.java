package androidx.tracing;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Trace {
    public static final void beginSection(String str) {
        String strSubstring = str.length() <= 127 ? str : null;
        if (strSubstring == null) {
            strSubstring = str.substring(0, 127);
        }
        android.os.Trace.beginSection(strSubstring);
    }
}
