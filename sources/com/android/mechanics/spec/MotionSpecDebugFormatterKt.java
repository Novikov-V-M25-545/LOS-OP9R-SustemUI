package com.android.mechanics.spec;

import com.android.mechanics.haptics.SegmentHaptics$None;
import com.android.mechanics.spring.SpringParameters;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class MotionSpecDebugFormatterKt {
    public static final void appendBreakpointKey(StringBuilder sb, BreakpointKey breakpointKey) {
        String str = breakpointKey.debugLabel;
        if (str != null) {
            sb.append(str);
            sb.append("|");
        }
        sb.append("id:0x");
        int iIdentityHashCode = System.identityHashCode(breakpointKey.identity);
        CharsKt.checkRadix(16);
        sb.append(StringsKt.padStart(8, Integer.toString(iIdentityHashCode, 16)));
    }

    public static void appendBreakpointLine$default(StringBuilder sb, Breakpoint breakpoint) {
        appendIndent(sb, 0);
        sb.append("@");
        sb.append(breakpoint.position);
        sb.append(" [");
        appendBreakpointKey(sb, breakpoint.key);
        sb.append("]");
        if (!Intrinsics.areEqual(breakpoint.guarantee, Guarantee$None.INSTANCE)) {
            sb.append(" guarantee=");
            sb.append(breakpoint.key.debugLabel);
        }
        long j = breakpoint.spring;
        if (SpringParameters.m897getStiffnessimpl(j) < 100000.0f || Float.intBitsToFloat((int) (j & 4294967295L)) != 1.0f) {
            sb.append(" spring=");
            sb.append(SpringParameters.m897getStiffnessimpl(breakpoint.spring));
            sb.append("/");
            sb.append(Float.intBitsToFloat((int) (breakpoint.spring & 4294967295L)));
        }
        sb.append(" [");
        sb.append("breakpointHaptics=");
        sb.append(breakpoint.breakpointHaptics.toString());
        sb.append("]");
        sb.append('\n');
    }

    public static final void appendIndent(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(' ');
        }
    }

    public static final String toDebugString(DirectionalMotionSpec directionalMotionSpec) {
        StringBuilder sb = new StringBuilder();
        appendBreakpointLine$default(sb, (Breakpoint) CollectionsKt.first(directionalMotionSpec.breakpoints));
        int size = directionalMotionSpec.mappings.size();
        int i = 0;
        while (i < size) {
            Mapping mapping = (Mapping) directionalMotionSpec.mappings.get(i);
            appendIndent(sb, 2);
            sb.append(mapping.toString());
            sb.append('\n');
            SegmentHaptics$None segmentHaptics$None = (SegmentHaptics$None) directionalMotionSpec.haptics.get(i);
            appendIndent(sb, 2);
            sb.append("segment haptics: " + segmentHaptics$None);
            sb.append('\n');
            for (SegmentSemanticValues segmentSemanticValues : directionalMotionSpec.semantics) {
                SemanticKey semanticKey = segmentSemanticValues.key;
                Object obj = segmentSemanticValues.values.get(i);
                appendIndent(sb, 4);
                sb.append(semanticKey.debugLabel);
                sb.append("[id:0x");
                int iIdentityHashCode = System.identityHashCode(semanticKey.identity);
                CharsKt.checkRadix(16);
                sb.append(StringsKt.padStart(8, Integer.toString(iIdentityHashCode, 16)));
                sb.append("]");
                sb.append("=");
                sb.append(obj);
                sb.append('\n');
            }
            i++;
            appendBreakpointLine$default(sb, (Breakpoint) directionalMotionSpec.breakpoints.get(i));
        }
        return StringsKt.trim(sb.toString()).toString();
    }
}
