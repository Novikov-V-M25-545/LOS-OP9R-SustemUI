package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.Internal;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ListFieldSchemaLite {
    public static Internal.ProtobufList mutableListAt(long j, Object obj) {
        Internal.ProtobufList protobufList = (Internal.ProtobufList) UnsafeUtil.getObject(j, obj);
        if (((ProtobufArrayList) protobufList).isMutable) {
            return protobufList;
        }
        ProtobufArrayList protobufArrayList = (ProtobufArrayList) protobufList;
        int i = protobufArrayList.size;
        ProtobufArrayList protobufArrayListMutableCopyWithCapacity = protobufArrayList.mutableCopyWithCapacity(i == 0 ? 10 : i * 2);
        UnsafeUtil.putObject(j, obj, protobufArrayListMutableCopyWithCapacity);
        return protobufArrayListMutableCopyWithCapacity;
    }
}
