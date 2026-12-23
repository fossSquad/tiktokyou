package c;

import Z.SneakyThrow;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class g extends InputStream {

    /* renamed from: a, reason: collision with root package name */
    public final BufferedInputStream f38a;

    /* renamed from: b, reason: collision with root package name */
    public final long f39b = 134217728;

    /* renamed from: c, reason: collision with root package name */
    public long f40c;

    public g(InputStream inputStream) {
        this.f38a = new BufferedInputStream(inputStream);
    }

    @Override
    public final int read() {
        try {
            if (this.f40c < this.f39b) {
                int read = this.f38a.read();
                if (read >= 0) {
                    this.f40c++;
                }
                return read;
            }
            throw new IOException("Entry exceeds size limit");
        } catch (IOException sneaky) {
            throw SneakyThrow.sneakyThrow(sneaky);
        }
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        try {
            long j = this.f40c;
            long j2 = this.f39b;
            if (j < j2) {
                int read = this.f38a.read(bArr, i, (int) Math.min(i2, j2 - j));
                if (read > 0) {
                    this.f40c += read;
                }
                return read;
            }
            throw new IOException("Entry exceeds size limit");
        } catch (IOException sneaky) {
            throw SneakyThrow.sneakyThrow(sneaky);
        }
    }
}
