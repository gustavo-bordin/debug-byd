package okio;

import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class Options extends AbstractList<ByteString> implements RandomAccess {
    final ByteString[] byteStrings;
    final int[] trie;

    private Options(ByteString[] byteStringArr, int[] iArr) {
        this.byteStrings = byteStringArr;
        this.trie = iArr;
    }

    private static void buildTrieRecursive(long j, Buffer buffer, int i, List<ByteString> list, int i2, int i3, List<Integer> list2) {
        int i4;
        int i5;
        int i6 = i2;
        if (i6 >= i3) {
            throw new AssertionError();
        }
        for (int i7 = i6; i7 < i3; i7++) {
            if (list.get(i7).size() < i) {
                throw new AssertionError();
            }
        }
        ByteString byteString = list.get(i2);
        ByteString byteString2 = list.get(i3 - 1);
        int iIntValue = -1;
        if (i == byteString.size()) {
            iIntValue = list2.get(i6).intValue();
            i6++;
            byteString = list.get(i6);
        }
        int i8 = i6;
        if (byteString.getByte(i) == byteString2.getByte(i)) {
            int iMin = Math.min(byteString.size(), byteString2.size());
            int i9 = 0;
            for (int i10 = i; i10 < iMin && byteString.getByte(i10) == byteString2.getByte(i10); i10++) {
                i9++;
            }
            long jIntCount = j + intCount(buffer) + 2 + i9 + 1;
            buffer.writeInt(-i9);
            buffer.writeInt(iIntValue);
            int i11 = i;
            while (true) {
                i4 = i + i9;
                if (i11 >= i4) {
                    break;
                }
                buffer.writeInt(byteString.getByte(i11) & 255);
                i11++;
            }
            if (i8 + 1 == i3) {
                if (i4 != list.get(i8).size()) {
                    throw new AssertionError();
                }
                buffer.writeInt(list2.get(i8).intValue());
                return;
            } else {
                Buffer buffer2 = new Buffer();
                buffer.writeInt((int) ((intCount(buffer2) + jIntCount) * (-1)));
                buildTrieRecursive(jIntCount, buffer2, i4, list, i8, i3, list2);
                buffer.write(buffer2, buffer2.size());
                return;
            }
        }
        int i12 = 1;
        for (int i13 = i8 + 1; i13 < i3; i13++) {
            if (list.get(i13 - 1).getByte(i) != list.get(i13).getByte(i)) {
                i12++;
            }
        }
        long jIntCount2 = j + intCount(buffer) + 2 + (i12 * 2);
        buffer.writeInt(i12);
        buffer.writeInt(iIntValue);
        for (int i14 = i8; i14 < i3; i14++) {
            byte b = list.get(i14).getByte(i);
            if (i14 == i8 || b != list.get(i14 - 1).getByte(i)) {
                buffer.writeInt(b & 255);
            }
        }
        Buffer buffer3 = new Buffer();
        int i15 = i8;
        while (i15 < i3) {
            byte b2 = list.get(i15).getByte(i);
            int i16 = i15 + 1;
            int i17 = i16;
            while (true) {
                if (i17 >= i3) {
                    i5 = i3;
                    break;
                } else {
                    if (b2 != list.get(i17).getByte(i)) {
                        i5 = i17;
                        break;
                    }
                    i17++;
                }
            }
            if (i16 == i5 && i + 1 == list.get(i15).size()) {
                buffer.writeInt(list2.get(i15).intValue());
            } else {
                buffer.writeInt((int) ((intCount(buffer3) + jIntCount2) * (-1)));
                buildTrieRecursive(jIntCount2, buffer3, i + 1, list, i15, i5, list2);
            }
            i15 = i5;
        }
        buffer.write(buffer3, buffer3.size());
    }

    private static int intCount(Buffer buffer) {
        return (int) (buffer.size() / 4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c4, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static okio.Options of(okio.ByteString... r10) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Options.of(okio.ByteString[]):okio.Options");
    }

    @Override // java.util.AbstractList, java.util.List
    public ByteString get(int i) {
        return this.byteStrings[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.byteStrings.length;
    }
}
