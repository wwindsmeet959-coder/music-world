.class public abstract LQ2/N;
.super LQ2/s;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;
.implements Ljava/lang/AutoCloseable;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "baseKey"

    sget-object v1, LQ2/s;->e:LQ2/r;

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method
