package com.android.systemui.statusbar.commandline;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ValueParserKt$parseInt$1 implements ValueParser {
    public final /* synthetic */ int $r8$classId;
    public static final ValueParserKt$parseInt$1 INSTANCE$1 = new ValueParserKt$parseInt$1(1);
    public static final ValueParserKt$parseInt$1 INSTANCE$2 = new ValueParserKt$parseInt$1(2);
    public static final ValueParserKt$parseInt$1 INSTANCE = new ValueParserKt$parseInt$1(0);
    public static final ValueParserKt$parseInt$1 INSTANCE$3 = new ValueParserKt$parseInt$1(3);

    public /* synthetic */ ValueParserKt$parseInt$1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.systemui.statusbar.commandline.ValueParser
    /* JADX INFO: renamed from: parseValue-IoAF18A */
    public final Object mo2284parseValueIoAF18A(String str) {
        switch (this.$r8$classId) {
            case 0:
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
                return intOrNull != null ? Integer.valueOf(intOrNull.intValue()) : ResultKt.createFailure(new ArgParseError(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Failed to parse ", str, " as an int")));
            case 1:
                Boolean bool = Intrinsics.areEqual(str, "true") ? Boolean.TRUE : Intrinsics.areEqual(str, "false") ? Boolean.FALSE : null;
                return bool != null ? bool : ResultKt.createFailure(new ArgParseError(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Failed to parse ", str, " as a boolean")));
            case 2:
                Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str);
                return floatOrNull != null ? Float.valueOf(floatOrNull.floatValue()) : ResultKt.createFailure(new ArgParseError(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Failed to parse ", str, " as a float")));
            default:
                return str;
        }
    }
}
