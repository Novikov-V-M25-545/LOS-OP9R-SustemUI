package androidx.compose.foundation.text;

import androidx.compose.ui.input.key.KeyEvent;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeyMappingKt {
    public static final KeyMappingKt$commonKeyMapping$1 defaultKeyMapping;

    static {
        KeyMappingKt$defaultKeyMapping$1 keyMappingKt$defaultKeyMapping$1 = new PropertyReference1Impl() { // from class: androidx.compose.foundation.text.KeyMappingKt$defaultKeyMapping$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return Boolean.valueOf(((KeyEvent) obj).nativeKeyEvent.isCtrlPressed());
            }
        };
        KeyMappingKt$commonKeyMapping$1 keyMappingKt$commonKeyMapping$1 = new KeyMappingKt$commonKeyMapping$1(0);
        keyMappingKt$commonKeyMapping$1.$shortcutModifier = keyMappingKt$defaultKeyMapping$1;
        VarHandle.storeStoreFence();
        KeyMappingKt$commonKeyMapping$1 keyMappingKt$commonKeyMapping$12 = new KeyMappingKt$commonKeyMapping$1(1);
        keyMappingKt$commonKeyMapping$12.$shortcutModifier = keyMappingKt$commonKeyMapping$1;
        VarHandle.storeStoreFence();
        defaultKeyMapping = keyMappingKt$commonKeyMapping$12;
    }
}
