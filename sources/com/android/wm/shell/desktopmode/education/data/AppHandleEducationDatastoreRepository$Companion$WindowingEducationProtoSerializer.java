package com.android.wm.shell.desktopmode.education.data;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.Serializer;
import androidx.datastore.core.UncloseableOutputStream;
import com.android.framework.protobuf.InvalidProtocolBufferException;
import java.io.InputStream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppHandleEducationDatastoreRepository$Companion$WindowingEducationProtoSerializer implements Serializer {
    public static final AppHandleEducationDatastoreRepository$Companion$WindowingEducationProtoSerializer INSTANCE = new AppHandleEducationDatastoreRepository$Companion$WindowingEducationProtoSerializer();
    public static final WindowingEducationProto defaultValue = WindowingEducationProto.getDefaultInstance();

    @Override // androidx.datastore.core.Serializer
    public final Object getDefaultValue() {
        return defaultValue;
    }

    @Override // androidx.datastore.core.Serializer
    public final Object readFrom(InputStream inputStream) throws CorruptionException {
        try {
            return WindowingEducationProto.parseFrom(inputStream);
        } catch (InvalidProtocolBufferException e) {
            throw new CorruptionException("Cannot read proto.", e);
        }
    }

    @Override // androidx.datastore.core.Serializer
    public final void writeTo(Object obj, UncloseableOutputStream uncloseableOutputStream) {
        ((WindowingEducationProto) obj).writeTo(uncloseableOutputStream);
    }
}
