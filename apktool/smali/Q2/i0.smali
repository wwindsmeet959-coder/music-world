.class public final LQ2/i0;
.super Lu2/a;
.source "SourceFile"

# interfaces
.implements LQ2/X;


# static fields
.field public static final e:LQ2/i0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LQ2/i0;

    sget-object v1, LQ2/t;->e:LQ2/t;

    invoke-direct {v0, v1}, Lu2/a;-><init>(Lu2/h;)V

    sput-object v0, LQ2/i0;->e:LQ2/i0;

    return-void
.end method


# virtual methods
.method public final B(Lw2/c;)Ljava/lang/Object;
    .locals 1

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "This job is always active"

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final C()Ljava/util/concurrent/CancellationException;
    .locals 2

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "This job is always active"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final b(Ljava/util/concurrent/CancellationException;)V
    .locals 0

    return-void
.end method

.method public final i(LD2/c;)LQ2/G;
    .locals 0

    sget-object p1, LQ2/j0;->d:LQ2/j0;

    return-object p1
.end method

.method public final isActive()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final j(LQ2/f0;)LQ2/k;
    .locals 0

    sget-object p1, LQ2/j0;->d:LQ2/j0;

    return-object p1
.end method

.method public final start()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "NonCancellable"

    return-object v0
.end method

.method public final u(ZZLQ2/a0;)LQ2/G;
    .locals 0

    sget-object p1, LQ2/j0;->d:LQ2/j0;

    return-object p1
.end method
