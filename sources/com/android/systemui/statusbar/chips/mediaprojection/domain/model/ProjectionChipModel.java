package com.android.systemui.statusbar.chips.mediaprojection.domain.model;

import com.android.systemui.mediaprojection.data.model.MediaProjectionState;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ProjectionChipModel {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ContentType {
        public static final /* synthetic */ ContentType[] $VALUES;
        public static final ContentType Audio;
        public static final ContentType Screen;

        static {
            ContentType contentType = new ContentType("Screen", 0);
            Screen = contentType;
            ContentType contentType2 = new ContentType("Audio", 1);
            Audio = contentType2;
            ContentType[] contentTypeArr = {contentType, contentType2};
            $VALUES = contentTypeArr;
            EnumEntriesKt.enumEntries(contentTypeArr);
        }

        public static ContentType valueOf(String str) {
            return (ContentType) Enum.valueOf(ContentType.class, str);
        }

        public static ContentType[] values() {
            return (ContentType[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NotProjecting extends ProjectionChipModel {
        public static final NotProjecting INSTANCE = new NotProjecting();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NotProjecting);
        }

        public final int hashCode() {
            return 1648514747;
        }

        public final String toString() {
            return "NotProjecting";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Projecting extends ProjectionChipModel {
        public ContentType contentType;
        public MediaProjectionState.Projecting projectionState;
        public Receiver receiver;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Projecting)) {
                return false;
            }
            Projecting projecting = (Projecting) obj;
            return this.receiver == projecting.receiver && this.contentType == projecting.contentType && Intrinsics.areEqual(this.projectionState, projecting.projectionState);
        }

        public final int hashCode() {
            return this.projectionState.hashCode() + ((this.contentType.hashCode() + (this.receiver.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "Projecting(receiver=" + this.receiver + ", contentType=" + this.contentType + ", projectionState=" + this.projectionState + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Receiver {
        public static final /* synthetic */ Receiver[] $VALUES;
        public static final Receiver CastToOtherDevice;
        public static final Receiver ShareToApp;

        static {
            Receiver receiver = new Receiver("ShareToApp", 0);
            ShareToApp = receiver;
            Receiver receiver2 = new Receiver("CastToOtherDevice", 1);
            CastToOtherDevice = receiver2;
            Receiver[] receiverArr = {receiver, receiver2};
            $VALUES = receiverArr;
            EnumEntriesKt.enumEntries(receiverArr);
        }

        public static Receiver valueOf(String str) {
            return (Receiver) Enum.valueOf(Receiver.class, str);
        }

        public static Receiver[] values() {
            return (Receiver[]) $VALUES.clone();
        }
    }
}
