package okio.internal;

import kotlin.text.Charsets;

/* JADX INFO: renamed from: okio.internal.-Buffer, reason: invalid class name */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Buffer {
    static {
        "0123456789abcdef".getBytes(Charsets.UTF_8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0057, code lost:
    
        if (r18 == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0059, code lost:
    
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0079, code lost:
    
        return r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int selectPrefix(okio.Buffer r16, okio.Options r17, boolean r18) {
        /*
            r0 = r16
            okio.Segment r0 = r0.head
            r1 = -1
            if (r0 != 0) goto Lb
            if (r18 == 0) goto La
            goto L59
        La:
            return r1
        Lb:
            byte[] r2 = r0.data
            int r3 = r0.pos
            int r4 = r0.limit
            r5 = r17
            int[] r5 = r5.trie
            r6 = 0
            r8 = r0
            r9 = r1
            r7 = r6
        L19:
            int r10 = r7 + 1
            r11 = r5[r7]
            int r7 = r7 + 2
            r10 = r5[r10]
            if (r10 == r1) goto L24
            r9 = r10
        L24:
            if (r8 != 0) goto L27
            goto L57
        L27:
            r10 = 0
            if (r11 >= 0) goto L6f
            int r11 = r11 * (-1)
            int r12 = r11 + r7
        L2e:
            int r11 = r3 + 1
            r3 = r2[r3]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r13 = r7 + 1
            r7 = r5[r7]
            if (r3 == r7) goto L3b
            goto L79
        L3b:
            if (r13 != r12) goto L3f
            r3 = 1
            goto L40
        L3f:
            r3 = r6
        L40:
            if (r11 != r4) goto L5f
            r8.getClass()
            okio.Segment r2 = r8.next
            r2.getClass()
            int r4 = r2.pos
            byte[] r7 = r2.data
            int r8 = r2.limit
            if (r2 != r0) goto L5b
            if (r3 == 0) goto L57
            r2 = r7
            r7 = r10
            goto L62
        L57:
            if (r18 == 0) goto L79
        L59:
            r0 = -2
            return r0
        L5b:
            r15 = r7
            r7 = r2
            r2 = r15
            goto L62
        L5f:
            r7 = r8
            r8 = r4
            r4 = r11
        L62:
            if (r3 == 0) goto L6a
            r3 = r5[r13]
            r15 = r8
            r8 = r7
            r7 = r15
            goto L9b
        L6a:
            r3 = r4
            r4 = r8
            r8 = r7
            r7 = r13
            goto L2e
        L6f:
            int r12 = r3 + 1
            r3 = r2[r3]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r13 = r7 + r11
        L77:
            if (r7 != r13) goto L7a
        L79:
            return r9
        L7a:
            r14 = r5[r7]
            if (r3 != r14) goto La5
            int r7 = r7 + r11
            r3 = r5[r7]
            if (r12 != r4) goto L99
            okio.Segment r8 = r8.next
            r8.getClass()
            int r2 = r8.pos
            byte[] r4 = r8.data
            int r7 = r8.limit
            if (r8 != r0) goto L95
            r8 = r4
            r4 = r2
            r2 = r8
            r8 = r10
            goto L9b
        L95:
            r15 = r4
            r4 = r2
            r2 = r15
            goto L9b
        L99:
            r7 = r4
            r4 = r12
        L9b:
            if (r3 < 0) goto L9e
            return r3
        L9e:
            int r3 = -r3
            r15 = r7
            r7 = r3
            r3 = r4
            r4 = r15
            goto L19
        La5:
            int r7 = r7 + 1
            goto L77
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.Buffer.selectPrefix(okio.Buffer, okio.Options, boolean):int");
    }
}
