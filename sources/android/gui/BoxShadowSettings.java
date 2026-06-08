package android.gui;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BoxShadowSettings implements Parcelable {
    public static final Parcelable.Creator CREATOR = new AnonymousClass1(0);
    public BoxShadowParams[] boxShadows = new BoxShadowParams[0];

    /* JADX INFO: renamed from: android.gui.BoxShadowSettings$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Parcelable.Creator {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            switch (this.$r8$classId) {
                case 0:
                    BoxShadowSettings boxShadowSettings = new BoxShadowSettings();
                    int iDataPosition = parcel.dataPosition();
                    int i = parcel.readInt();
                    try {
                        if (i < 4) {
                            throw new BadParcelableException("Parcelable too small");
                        }
                        if (parcel.dataPosition() - iDataPosition < i) {
                            boxShadowSettings.boxShadows = (BoxShadowParams[]) parcel.createTypedArray(BoxShadowParams.CREATOR);
                            if (iDataPosition > Integer.MAX_VALUE - i) {
                                throw new BadParcelableException("Overflow in the size of parcelable");
                            }
                        } else if (iDataPosition > Integer.MAX_VALUE - i) {
                            throw new BadParcelableException("Overflow in the size of parcelable");
                        }
                        parcel.setDataPosition(iDataPosition + i);
                        return boxShadowSettings;
                    } catch (Throwable th) {
                        if (iDataPosition > Integer.MAX_VALUE - i) {
                            throw new BadParcelableException("Overflow in the size of parcelable");
                        }
                        parcel.setDataPosition(iDataPosition + i);
                        throw th;
                    }
                default:
                    BoxShadowParams boxShadowParams = new BoxShadowParams();
                    int iDataPosition2 = parcel.dataPosition();
                    int i2 = parcel.readInt();
                    try {
                        if (i2 < 4) {
                            throw new BadParcelableException("Parcelable too small");
                        }
                        if (parcel.dataPosition() - iDataPosition2 < i2) {
                            boxShadowParams.blurRadius = parcel.readFloat();
                            if (parcel.dataPosition() - iDataPosition2 < i2) {
                                boxShadowParams.spreadRadius = parcel.readFloat();
                                if (parcel.dataPosition() - iDataPosition2 < i2) {
                                    boxShadowParams.color = parcel.readInt();
                                    if (parcel.dataPosition() - iDataPosition2 < i2) {
                                        boxShadowParams.offsetX = parcel.readFloat();
                                        if (parcel.dataPosition() - iDataPosition2 < i2) {
                                            boxShadowParams.offsetY = parcel.readFloat();
                                            if (iDataPosition2 > Integer.MAX_VALUE - i2) {
                                                throw new BadParcelableException("Overflow in the size of parcelable");
                                            }
                                        } else if (iDataPosition2 > Integer.MAX_VALUE - i2) {
                                            throw new BadParcelableException("Overflow in the size of parcelable");
                                        }
                                    } else if (iDataPosition2 > Integer.MAX_VALUE - i2) {
                                        throw new BadParcelableException("Overflow in the size of parcelable");
                                    }
                                } else if (iDataPosition2 > Integer.MAX_VALUE - i2) {
                                    throw new BadParcelableException("Overflow in the size of parcelable");
                                }
                            } else if (iDataPosition2 > Integer.MAX_VALUE - i2) {
                                throw new BadParcelableException("Overflow in the size of parcelable");
                            }
                        } else if (iDataPosition2 > Integer.MAX_VALUE - i2) {
                            throw new BadParcelableException("Overflow in the size of parcelable");
                        }
                        parcel.setDataPosition(iDataPosition2 + i2);
                        return boxShadowParams;
                    } catch (Throwable th2) {
                        if (iDataPosition2 > Integer.MAX_VALUE - i2) {
                            throw new BadParcelableException("Overflow in the size of parcelable");
                        }
                        parcel.setDataPosition(iDataPosition2 + i2);
                        throw th2;
                    }
            }
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            switch (this.$r8$classId) {
                case 0:
                    return new BoxShadowSettings[i];
                default:
                    return new BoxShadowParams[i];
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BoxShadowParams implements Parcelable {
        public static final Parcelable.Creator CREATOR = new AnonymousClass1(1);
        public float blurRadius = 0.0f;
        public float spreadRadius = 0.0f;
        public int color = 0;
        public float offsetX = 0.0f;
        public float offsetY = 0.0f;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int iDataPosition = parcel.dataPosition();
            parcel.writeInt(0);
            parcel.writeFloat(this.blurRadius);
            parcel.writeFloat(this.spreadRadius);
            parcel.writeInt(this.color);
            parcel.writeFloat(this.offsetX);
            parcel.writeFloat(this.offsetY);
            int iDataPosition2 = parcel.dataPosition();
            parcel.setDataPosition(iDataPosition);
            parcel.writeInt(iDataPosition2 - iDataPosition);
            parcel.setDataPosition(iDataPosition2);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return describeContents(this.boxShadows);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(0);
        parcel.writeTypedArray(this.boxShadows, i);
        int iDataPosition2 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition2 - iDataPosition);
        parcel.setDataPosition(iDataPosition2);
    }

    public static int describeContents(Object obj) {
        if (obj != null) {
            if (obj instanceof Object[]) {
                int iDescribeContents = 0;
                for (Object obj2 : (Object[]) obj) {
                    iDescribeContents |= describeContents(obj2);
                }
                return iDescribeContents;
            }
            if (obj instanceof Parcelable) {
                return ((Parcelable) obj).describeContents();
            }
        }
        return 0;
    }
}
