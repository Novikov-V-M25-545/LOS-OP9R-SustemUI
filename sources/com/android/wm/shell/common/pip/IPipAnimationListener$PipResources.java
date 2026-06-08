package com.android.wm.shell.common.pip;

import android.gui.BorderSettings;
import android.gui.BoxShadowSettings;
import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IPipAnimationListener$PipResources implements Parcelable {
    public static final Parcelable.Creator CREATOR = new AnonymousClass1();
    public BorderSettings borderSettings;
    public BoxShadowSettings boxShadowSettings;
    public int cornerRadius = 0;
    public int shadowRadius = 0;

    /* JADX INFO: renamed from: com.android.wm.shell.common.pip.IPipAnimationListener$PipResources$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            IPipAnimationListener$PipResources iPipAnimationListener$PipResources = new IPipAnimationListener$PipResources();
            int iDataPosition = parcel.dataPosition();
            int i = parcel.readInt();
            try {
                if (i < 4) {
                    throw new BadParcelableException("Parcelable too small");
                }
                if (parcel.dataPosition() - iDataPosition < i) {
                    iPipAnimationListener$PipResources.boxShadowSettings = (BoxShadowSettings) parcel.readTypedObject(BoxShadowSettings.CREATOR);
                    if (parcel.dataPosition() - iDataPosition < i) {
                        iPipAnimationListener$PipResources.cornerRadius = parcel.readInt();
                        if (parcel.dataPosition() - iDataPosition < i) {
                            iPipAnimationListener$PipResources.shadowRadius = parcel.readInt();
                            if (parcel.dataPosition() - iDataPosition < i) {
                                iPipAnimationListener$PipResources.borderSettings = (BorderSettings) parcel.readTypedObject(BorderSettings.CREATOR);
                                if (iDataPosition > Integer.MAX_VALUE - i) {
                                    throw new BadParcelableException("Overflow in the size of parcelable");
                                }
                            } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                throw new BadParcelableException("Overflow in the size of parcelable");
                            }
                        } else if (iDataPosition > Integer.MAX_VALUE - i) {
                            throw new BadParcelableException("Overflow in the size of parcelable");
                        }
                    } else if (iDataPosition > Integer.MAX_VALUE - i) {
                        throw new BadParcelableException("Overflow in the size of parcelable");
                    }
                } else if (iDataPosition > Integer.MAX_VALUE - i) {
                    throw new BadParcelableException("Overflow in the size of parcelable");
                }
                parcel.setDataPosition(iDataPosition + i);
                return iPipAnimationListener$PipResources;
            } catch (Throwable th) {
                if (iDataPosition > Integer.MAX_VALUE - i) {
                    throw new BadParcelableException("Overflow in the size of parcelable");
                }
                parcel.setDataPosition(iDataPosition + i);
                throw th;
            }
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new IPipAnimationListener$PipResources[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        BoxShadowSettings boxShadowSettings = this.boxShadowSettings;
        if (boxShadowSettings == null) {
            return 0;
        }
        return boxShadowSettings.describeContents();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(0);
        parcel.writeTypedObject(this.boxShadowSettings, i);
        parcel.writeInt(this.cornerRadius);
        parcel.writeInt(this.shadowRadius);
        parcel.writeTypedObject(this.borderSettings, i);
        int iDataPosition2 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition2 - iDataPosition);
        parcel.setDataPosition(iDataPosition2);
    }
}
