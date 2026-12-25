.class public final LX2/d;
.super LQ2/N;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Executor;


# static fields
.field public static final f:LX2/d;

.field public static final g:LQ2/s;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LX2/d;

    invoke-direct {v0}, LQ2/s;-><init>()V

    sput-object v0, LX2/d;->f:LX2/d;

    sget-object v0, LX2/l;->f:LX2/l;

    sget v1, LV2/v;->a:I

    const/16 v2, 0x40

    if-ge v2, v1, :cond_0

    goto :goto_0

    :cond_0
    move v1, v2

    :goto_0
    const/16 v2, 0xc

    const-string v3, "kotlinx.coroutines.io.parallelism"

    const/4 v4, 0x0

    invoke-static {v3, v1, v4, v4, v2}, LV2/a;->l(Ljava/lang/String;IIII)I

    move-result v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, LX2/l;->U(ILjava/lang/String;)LQ2/s;

    move-result-object v0

    sput-object v0, LX2/d;->g:LQ2/s;

    return-void
.end method


# virtual methods
.method public final R(Lu2/i;Ljava/lang/Runnable;)V
    .locals 1

    sget-object v0, LX2/d;->g:LQ2/s;

    invoke-virtual {v0, p1, p2}, LQ2/s;->R(Lu2/i;Ljava/lang/Runnable;)V

    return-void
.end method

.method public final S(Lu2/i;Ljava/lang/Runnable;)V
    .locals 1

    sget-object v0, LX2/d;->g:LQ2/s;

    invoke-virtual {v0, p1, p2}, LQ2/s;->S(Lu2/i;Ljava/lang/Runnable;)V

    return-void
.end method

.method public final U(ILjava/lang/String;)LQ2/s;
    .locals 1

    const/4 p1, 0x1

    sget-object v0, LX2/l;->f:LX2/l;

    invoke-virtual {v0, p1, p2}, LX2/l;->U(ILjava/lang/String;)LQ2/s;

    move-result-object p1

    return-object p1
.end method

.method public final close()V
    .locals 2

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Cannot be invoked on Dispatchers.IO"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final execute(Ljava/lang/Runnable;)V
    .locals 1

    sget-object v0, Lu2/j;->d:Lu2/j;

    invoke-virtual {p0, v0, p1}, LX2/d;->R(Lu2/i;Ljava/lang/Runnable;)V

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "Dispatchers.IO"

    return-object v0
.end method
