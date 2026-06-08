package androidx.compose.runtime.tooling;

import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.ReversedListReadOnly;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DiagnosticComposeException extends RuntimeException {
    private final List trace;

    public DiagnosticComposeException(List list) {
        this.trace = list;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        String strValueOf;
        StringBuilder sb = new StringBuilder("Composition stack when thrown:\n");
        List list = this.trace;
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        ReversedListReadOnly reversedListReadOnly = new ReversedListReadOnly();
        reversedListReadOnly.delegate = list;
        VarHandle.storeStoreFence();
        int size = reversedListReadOnly.getSize();
        String str = null;
        String str2 = null;
        for (int i = 0; i < size; i++) {
            ComposeStackTraceFrame composeStackTraceFrame = (ComposeStackTraceFrame) reversedListReadOnly.get(i);
            SourceInformation sourceInformation = composeStackTraceFrame.sourceInfo;
            Integer num = composeStackTraceFrame.groupOffset;
            String str3 = sourceInformation.functionName;
            if (str3 != null) {
                str = str3;
            } else if (str == null) {
                str = "<unknown function>";
            }
            String str4 = sourceInformation.sourceFile;
            if (str4 != null) {
                str2 = str4;
            } else if (str2 == null) {
                str2 = "<unknown file>";
            }
            List list2 = sourceInformation.locations;
            if (num == null || num.intValue() >= list2.size()) {
                strValueOf = "<unknown line>";
            } else {
                ((LocationSourceInformation) list2.get(num.intValue())).getClass();
                strValueOf = String.valueOf(0);
            }
            String str5 = str + '(' + str2 + ':' + strValueOf + ')';
            if (!Intrinsics.areEqual(sourceInformation.functionName, "rememberCompositionContext") || !Intrinsics.areEqual(sourceInformation.packageHash, "9igjgp")) {
                listBuilderCreateListBuilder.add(str5);
            }
        }
        ListBuilder listBuilderBuild = listBuilderCreateListBuilder.build();
        ReversedListReadOnly reversedListReadOnly2 = new ReversedListReadOnly();
        reversedListReadOnly2.delegate = listBuilderBuild;
        VarHandle.storeStoreFence();
        int size2 = reversedListReadOnly2.getSize();
        for (int i2 = 0; i2 < size2; i2++) {
            sb.append("\tat " + ((String) reversedListReadOnly2.get(i2)));
            sb.append('\n');
        }
        return sb.toString();
    }
}
