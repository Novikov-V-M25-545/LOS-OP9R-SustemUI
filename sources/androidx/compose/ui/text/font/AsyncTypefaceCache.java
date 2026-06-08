package androidx.compose.ui.text.font;

import androidx.collection.LruCache;
import androidx.collection.MutableScatterMap;
import androidx.compose.ui.text.platform.SynchronizedObject;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AsyncTypefaceCache {
    public SynchronizedObject cacheLock;
    public MutableScatterMap permanentCache;
    public LruCache resultCache;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AsyncTypefaceResult {
        public Object result;

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ AsyncTypefaceResult m686boximpl(Object obj) {
            AsyncTypefaceResult asyncTypefaceResult = new AsyncTypefaceResult();
            asyncTypefaceResult.result = obj;
            VarHandle.storeStoreFence();
            return asyncTypefaceResult;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof AsyncTypefaceResult) && Intrinsics.areEqual(this.result, ((AsyncTypefaceResult) obj).result);
        }

        public final int hashCode() {
            Object obj = this.result;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public final String toString() {
            return "AsyncTypefaceResult(result=" + this.result + ')';
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Key {
        public final DeviceFontFamilyNameFont font;

        public Key(DeviceFontFamilyNameFont deviceFontFamilyNameFont) {
            this.font = deviceFontFamilyNameFont;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Key) && Intrinsics.areEqual(this.font, ((Key) obj).font);
        }

        public final int hashCode() {
            return this.font.hashCode() * 31;
        }

        public final String toString() {
            return "Key(font=" + this.font + ", loaderKey=null)";
        }
    }
}
