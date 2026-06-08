package androidx.core.text;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TextDirectionHeuristicsCompat {
    public static final TextDirectionHeuristicInternal FIRSTSTRONG_LTR;
    public static final TextDirectionHeuristicInternal FIRSTSTRONG_RTL;
    public static final TextDirectionHeuristicInternal LTR = new TextDirectionHeuristicInternal(null, false);
    public static final TextDirectionHeuristicInternal RTL = new TextDirectionHeuristicInternal(null, true);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FirstStrong {
        public static final FirstStrong INSTANCE = new FirstStrong();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TextDirectionHeuristicInternal {
        public final FirstStrong mAlgorithm;
        public final boolean mDefaultIsRtl;

        public TextDirectionHeuristicInternal(FirstStrong firstStrong, boolean z) {
            this.mAlgorithm = firstStrong;
            this.mDefaultIsRtl = z;
        }

        public final boolean defaultIsRtl() {
            return this.mDefaultIsRtl;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean isRtl(int r7, java.lang.CharSequence r8) {
            /*
                r6 = this;
                if (r8 == 0) goto L46
                if (r7 < 0) goto L46
                int r0 = r8.length()
                int r0 = r0 - r7
                if (r0 < 0) goto L46
                androidx.core.text.TextDirectionHeuristicsCompat$FirstStrong r0 = r6.mAlgorithm
                if (r0 != 0) goto L14
                boolean r6 = r6.defaultIsRtl()
                return r6
            L14:
                r0.getClass()
                r0 = 0
                r1 = 2
                r2 = r0
                r3 = r1
            L1b:
                r4 = 1
                if (r2 >= r7) goto L3b
                if (r3 != r1) goto L3b
                char r3 = r8.charAt(r2)
                byte r3 = java.lang.Character.getDirectionality(r3)
                androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal r5 = androidx.core.text.TextDirectionHeuristicsCompat.LTR
                if (r3 == 0) goto L37
                if (r3 == r4) goto L35
                if (r3 == r1) goto L35
                switch(r3) {
                    case 14: goto L37;
                    case 15: goto L37;
                    case 16: goto L35;
                    case 17: goto L35;
                    default: goto L33;
                }
            L33:
                r3 = r1
                goto L38
            L35:
                r3 = r0
                goto L38
            L37:
                r3 = r4
            L38:
                int r2 = r2 + 1
                goto L1b
            L3b:
                if (r3 == 0) goto L45
                if (r3 == r4) goto L44
                boolean r6 = r6.defaultIsRtl()
                return r6
            L44:
                return r0
            L45:
                return r4
            L46:
                java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
                r6.<init>()
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.TextDirectionHeuristicsCompat.TextDirectionHeuristicInternal.isRtl(int, java.lang.CharSequence):boolean");
        }
    }

    static {
        FirstStrong firstStrong = FirstStrong.INSTANCE;
        FIRSTSTRONG_LTR = new TextDirectionHeuristicInternal(firstStrong, false);
        FIRSTSTRONG_RTL = new TextDirectionHeuristicInternal(firstStrong, true);
    }
}
