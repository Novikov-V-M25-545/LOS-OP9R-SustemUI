package com.android.systemui.controls.controller;

import android.app.backup.BackupManager;
import android.content.ComponentName;
import android.util.AtomicFile;
import android.util.Log;
import android.util.Xml;
import com.android.systemui.backup.BackupHelper;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import libcore.io.IoUtils;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsFavoritePersistenceWrapper {
    public BackupManager backupManager;
    public final Executor executor;
    public File file;

    /* JADX INFO: renamed from: com.android.systemui.controls.controller.ControlsFavoritePersistenceWrapper$storeFavorites$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ List $structures;
        public /* synthetic */ ControlsFavoritePersistenceWrapper this$0;

        @Override // java.lang.Runnable
        public final void run() {
            boolean z;
            BackupManager backupManager;
            Log.d("ControlsFavoritePersistenceWrapper", "Saving data to file: " + this.this$0.file);
            AtomicFile atomicFile = new AtomicFile(this.this$0.file);
            Object obj = BackupHelper.controlsDataLock;
            Object obj2 = BackupHelper.controlsDataLock;
            List<StructureInfo> list = this.$structures;
            synchronized (obj2) {
                try {
                    FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
                    try {
                        try {
                            XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                            xmlSerializerNewSerializer.setOutput(fileOutputStreamStartWrite, "utf-8");
                            z = true;
                            xmlSerializerNewSerializer.setFeature("http://xmlpull.org/v1/doc/features.html#indent-output", true);
                            xmlSerializerNewSerializer.startDocument(null, Boolean.TRUE);
                            xmlSerializerNewSerializer.startTag(null, "version");
                            xmlSerializerNewSerializer.text("1");
                            xmlSerializerNewSerializer.endTag(null, "version");
                            xmlSerializerNewSerializer.startTag(null, "structures");
                            for (StructureInfo structureInfo : list) {
                                xmlSerializerNewSerializer.startTag(null, "structure");
                                xmlSerializerNewSerializer.attribute(null, "component", structureInfo.componentName.flattenToString());
                                xmlSerializerNewSerializer.attribute(null, "structure", structureInfo.structure.toString());
                                xmlSerializerNewSerializer.startTag(null, "controls");
                                for (ControlInfo controlInfo : structureInfo.controls) {
                                    xmlSerializerNewSerializer.startTag(null, "control");
                                    xmlSerializerNewSerializer.attribute(null, "id", controlInfo.controlId);
                                    xmlSerializerNewSerializer.attribute(null, "title", controlInfo.controlTitle.toString());
                                    xmlSerializerNewSerializer.attribute(null, "subtitle", controlInfo.controlSubtitle.toString());
                                    xmlSerializerNewSerializer.attribute(null, "type", String.valueOf(controlInfo.deviceType));
                                    xmlSerializerNewSerializer.endTag(null, "control");
                                }
                                xmlSerializerNewSerializer.endTag(null, "controls");
                                xmlSerializerNewSerializer.endTag(null, "structure");
                            }
                            xmlSerializerNewSerializer.endTag(null, "structures");
                            xmlSerializerNewSerializer.endDocument();
                            atomicFile.finishWrite(fileOutputStreamStartWrite);
                        } finally {
                            IoUtils.closeQuietly(fileOutputStreamStartWrite);
                        }
                    } catch (Throwable unused) {
                        Log.e("ControlsFavoritePersistenceWrapper", "Failed to write file, reverting to previous version");
                        atomicFile.failWrite(fileOutputStreamStartWrite);
                        z = false;
                    }
                } catch (IOException e) {
                    Log.e("ControlsFavoritePersistenceWrapper", "Failed to start write file", e);
                    return;
                }
            }
            if (!z || (backupManager = this.this$0.backupManager) == null) {
                return;
            }
            backupManager.dataChanged();
        }
    }

    public ControlsFavoritePersistenceWrapper(File file, Executor executor, BackupManager backupManager) {
        this.file = file;
        this.executor = executor;
        this.backupManager = backupManager;
    }

    public static List parseXml(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ComponentName componentNameUnflattenFromString = null;
        String attributeValue = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return arrayList;
            }
            String name = xmlPullParser.getName();
            if (name == null) {
                name = "";
            }
            if (next == 2 && name.equals("structure")) {
                componentNameUnflattenFromString = ComponentName.unflattenFromString(xmlPullParser.getAttributeValue(null, "component"));
                attributeValue = xmlPullParser.getAttributeValue(null, "structure");
                if (attributeValue == null) {
                    attributeValue = "";
                }
            } else if (next == 2 && name.equals("control")) {
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "id");
                String attributeValue3 = xmlPullParser.getAttributeValue(null, "title");
                String attributeValue4 = xmlPullParser.getAttributeValue(null, "subtitle");
                String str = attributeValue4 != null ? attributeValue4 : "";
                String attributeValue5 = xmlPullParser.getAttributeValue(null, "type");
                Integer numValueOf = attributeValue5 != null ? Integer.valueOf(Integer.parseInt(attributeValue5)) : null;
                if (attributeValue2 != null && attributeValue3 != null && numValueOf != null) {
                    arrayList2.add(new ControlInfo(attributeValue2, attributeValue3, str, numValueOf.intValue()));
                }
            } else if (next == 3 && name.equals("structure")) {
                componentNameUnflattenFromString.getClass();
                attributeValue.getClass();
                arrayList.add(new StructureInfo(componentNameUnflattenFromString, attributeValue, CollectionsKt.toList(arrayList2)));
                arrayList2.clear();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.BufferedInputStream, java.io.InputStream, java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r4v5, types: [org.xmlpull.v1.XmlPullParser] */
    public final List readFavorites() {
        List xml;
        ?? Exists = this.file.exists();
        if (Exists == 0) {
            Log.d("ControlsFavoritePersistenceWrapper", "No favorites, returning empty list");
            return EmptyList.INSTANCE;
        }
        try {
            try {
                Exists = new BufferedInputStream(new FileInputStream(this.file));
                try {
                    Log.d("ControlsFavoritePersistenceWrapper", "Reading data from file: " + this.file);
                    synchronized (BackupHelper.controlsDataLock) {
                        ?? NewPullParser = Xml.newPullParser();
                        NewPullParser.setInput(Exists, null);
                        xml = parseXml(NewPullParser);
                    }
                    return xml;
                } catch (IOException e) {
                    throw new IllegalStateException("Failed parsing favorites file: " + this.file, e);
                } catch (XmlPullParserException e2) {
                    throw new IllegalStateException("Failed parsing favorites file: " + this.file, e2);
                }
            } finally {
                IoUtils.closeQuietly((AutoCloseable) Exists);
            }
        } catch (FileNotFoundException unused) {
            Log.i("ControlsFavoritePersistenceWrapper", "No file found");
            return EmptyList.INSTANCE;
        }
    }

    public final void storeFavorites(List list) {
        if (!list.isEmpty() || this.file.exists()) {
            Executor executor = this.executor;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.$structures = list;
            VarHandle.storeStoreFence();
            executor.execute(anonymousClass1);
        }
    }
}
