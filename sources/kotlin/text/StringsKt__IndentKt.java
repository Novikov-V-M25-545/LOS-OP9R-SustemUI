package kotlin.text;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.TransformingSequence;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StringsKt__IndentKt extends StringsKt__AppendableKt {
    public static String prependIndent(String str, String str2) {
        StringsKt__StringsKt$lineSequence$$inlined$Sequence$1 stringsKt__StringsKt$lineSequence$$inlined$Sequence$1 = new StringsKt__StringsKt$lineSequence$$inlined$Sequence$1();
        stringsKt__StringsKt$lineSequence$$inlined$Sequence$1.$this_lineSequence$inlined = str;
        VarHandle.storeStoreFence();
        StringsKt__IndentKt$$ExternalSyntheticLambda0 stringsKt__IndentKt$$ExternalSyntheticLambda0 = new StringsKt__IndentKt$$ExternalSyntheticLambda0();
        stringsKt__IndentKt$$ExternalSyntheticLambda0.f$0 = str2;
        VarHandle.storeStoreFence();
        return SequencesKt.joinToString$default(new TransformingSequence(stringsKt__StringsKt$lineSequence$$inlined$Sequence$1, stringsKt__IndentKt$$ExternalSyntheticLambda0), "\n", null, 62);
    }

    public static String trimIndent(String str) throws IOException {
        List listSingletonList;
        LinesIterator linesIterator = new LinesIterator();
        linesIterator.string = str;
        VarHandle.storeStoreFence();
        if (linesIterator.hasNext()) {
            Object next = linesIterator.next();
            if (linesIterator.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (linesIterator.hasNext()) {
                    arrayList.add(linesIterator.next());
                }
                listSingletonList = arrayList;
            } else {
                listSingletonList = Collections.singletonList(next);
            }
        } else {
            listSingletonList = EmptyList.INSTANCE;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listSingletonList) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            String str2 = (String) obj2;
            int length = str2.length();
            int length2 = 0;
            while (true) {
                if (length2 >= length) {
                    length2 = -1;
                    break;
                }
                if (!CharsKt.isWhitespace(str2.charAt(length2))) {
                    break;
                }
                length2++;
            }
            if (length2 == -1) {
                length2 = str2.length();
            }
            arrayList3.add(Integer.valueOf(length2));
        }
        Integer num = (Integer) CollectionsKt.minOrNull(arrayList3);
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listSingletonList.size();
        int size2 = listSingletonList.size() - 1;
        ArrayList arrayList4 = new ArrayList();
        Iterator it = listSingletonList.iterator();
        while (true) {
            String strSubstring = null;
            if (!it.hasNext()) {
                StringBuilder sb = new StringBuilder(length3);
                CollectionsKt.joinTo$default(arrayList4, sb, "\n", null, 124);
                return sb.toString();
            }
            Object next2 = it.next();
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            String str3 = (String) next2;
            if ((i != 0 && i != size2) || !StringsKt.isBlank(str3)) {
                if (iIntValue < 0) {
                    throw new IllegalArgumentException(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(iIntValue, "Requested character count ", " is less than zero.").toString());
                }
                int length4 = str3.length();
                if (iIntValue <= length4) {
                    length4 = iIntValue;
                }
                strSubstring = str3.substring(length4);
            }
            if (strSubstring != null) {
                arrayList4.add(strSubstring);
            }
            i = i3;
        }
    }

    public static String trimMargin$default(String str) throws IOException {
        List listSingletonList;
        if (StringsKt.isBlank("|")) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        LinesIterator linesIterator = new LinesIterator();
        linesIterator.string = str;
        VarHandle.storeStoreFence();
        if (linesIterator.hasNext()) {
            Object next = linesIterator.next();
            if (linesIterator.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (linesIterator.hasNext()) {
                    arrayList.add(linesIterator.next());
                }
                listSingletonList = arrayList;
            } else {
                listSingletonList = Collections.singletonList(next);
            }
        } else {
            listSingletonList = EmptyList.INSTANCE;
        }
        int length = str.length();
        listSingletonList.size();
        int size = listSingletonList.size() - 1;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listSingletonList.iterator();
        int i = 0;
        while (true) {
            String strSubstring = null;
            if (!it.hasNext()) {
                StringBuilder sb = new StringBuilder(length);
                CollectionsKt.joinTo$default(arrayList2, sb, "\n", null, 124);
                return sb.toString();
            }
            Object next2 = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            String str2 = (String) next2;
            if ((i != 0 && i != size) || !StringsKt.isBlank(str2)) {
                int length2 = str2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!CharsKt.isWhitespace(str2.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                if (i3 != -1 && str2.startsWith("|", i3)) {
                    strSubstring = str2.substring("|".length() + i3);
                }
                if (strSubstring == null) {
                    strSubstring = str2;
                }
            }
            if (strSubstring != null) {
                arrayList2.add(strSubstring);
            }
            i = i2;
        }
    }
}
